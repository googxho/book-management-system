import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookService service = new BookService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("====== 图书管理系统 ======");
            System.out.println("1. 添加图书");
            System.out.println("2. 删除图书");
            System.out.println("3. 修改图书");
            System.out.println("4. 查询图书 (按ID)");
            System.out.println("5. 显示全部图书");
            System.out.println("6. 退出");
            System.out.print("请选择操作: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("请输入有效数字!");
                continue;
            }

            switch (choice) {
                case 1 -> addBook(service, scanner);
                case 2 -> deleteBook(service, scanner);
                case 3 -> updateBook(service, scanner);
                case 4 -> searchBook(service, scanner);
                case 5 -> listAllBooks(service);
                case 6 -> {
                    System.out.println("再见!");
                    scanner.close();
                    return;
                }
                default -> System.out.println("无效选项，请重新选择!");
            }
        }
    }

    private static void addBook(BookService service, Scanner scanner) {
        System.out.print("请输入书名: ");
        String title = scanner.nextLine();
        System.out.print("请输入作者: ");
        String author = scanner.nextLine();
        System.out.print("请输入价格: ");
        double price;
        try {
            price = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("价格格式无效，添加失败!");
            return;
        }
        Book book = new Book(0, title, author, price);
        service.addBook(book);
        System.out.println("添加成功!");
    }

    private static void deleteBook(BookService service, Scanner scanner) {
        System.out.print("请输入要删除的图书ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID格式无效!");
            return;
        }
        if (service.deleteBook(id)) {
            System.out.println("删除成功!");
        } else {
            System.out.println("未找到该图书!");
        }
    }

    private static void updateBook(BookService service, Scanner scanner) {
        System.out.print("请输入要修改的图书ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID格式无效!");
            return;
        }
        Book existing = service.getBookById(id);
        if (existing == null) {
            System.out.println("未找到该图书!");
            return;
        }
        System.out.println("当前信息: " + existing);
        System.out.print("请输入新书名 (回车跳过): ");
        String title = scanner.nextLine();
        System.out.print("请输入新作者 (回车跳过): ");
        String author = scanner.nextLine();
        System.out.print("请输入新价格 (回车跳过): ");
        String priceStr = scanner.nextLine();

        if (title.isEmpty()) {
            title = existing.getTitle();
        }
        if (author.isEmpty()) {
            author = existing.getAuthor();
        }
        double price = existing.getPrice();
        if (!priceStr.isEmpty()) {
            try {
                price = Double.parseDouble(priceStr);
            } catch (NumberFormatException e) {
                System.out.println("价格格式无效，保留原价格!");
            }
        }

        Book newBook = new Book(0, title, author, price);
        service.updateBook(id, newBook);
        System.out.println("修改成功!");
    }

    private static void searchBook(BookService service, Scanner scanner) {
        System.out.print("请输入图书ID: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("ID格式无效!");
            return;
        }
        Book book = service.getBookById(id);
        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("未找到该图书!");
        }
    }

    private static void listAllBooks(BookService service) {
        List<Book> books = service.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("暂无图书!");
            return;
        }
        System.out.println("共 " + books.size() + " 本图书:");
        for (Book book : books) {
            System.out.println(book);
        }
    }
}
