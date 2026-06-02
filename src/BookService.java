import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private final List<Book> books = new ArrayList<>();
    private int nextId = 1;
    private static final String FILE_NAME = "books.txt";

    public BookService() {
        loadFromFile();
    }

    public void addBook(Book book) {
        book.setId(nextId++);
        books.add(book);
        saveToFile();
    }

    public boolean deleteBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.remove(i);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public boolean updateBook(int id, Book newBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                newBook.setId(id);
                books.set(i, newBook);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Book book : books) {
                writer.write(book.getId() + "," + book.getTitle() + "," + book.getAuthor() + "," + book.getPrice());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("保存数据失败: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            int maxId = 0;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 4);
                if (parts.length < 4) {
                    continue;
                }
                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                double price = Double.parseDouble(parts[3]);
                books.add(new Book(id, title, author, price));
                if (id > maxId) {
                    maxId = id;
                }
            }
            nextId = maxId + 1;
        } catch (IOException | NumberFormatException e) {
            System.out.println("读取数据失败: " + e.getMessage());
        }
    }
}
