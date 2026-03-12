import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager manager = new ProductManager();

        while (true) {
            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========");
            System.out.println("1. Thêm sản phẩm mới");
            System.out.println("2. Hiển thị danh sách sản phẩm");
            System.out.println("3. Cập nhật số lượng theo ID");
            System.out.println("4. Xóa sản phẩm đã hết hàng");
            System.out.println("5. Thoát chương trình");
            System.out.println("=============================================");
            System.out.print("Lựa chọn của bạn: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Tên: ");
                        String name = scanner.nextLine();

                        System.out.print("Giá: ");
                        double price = scanner.nextDouble();

                        System.out.print("Số lượng: ");
                        int quantity = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Danh mục: ");
                        String category = scanner.nextLine();

                        Product product = new Product(id, name, price, quantity, category);

                        manager.addProduct(product);

                        System.out.println("Thêm sản phẩm thành công!");
                        break;

                    case 2:
                        manager.displayProducts();
                        break;

                    case 3:
                        System.out.print("Nhập ID sản phẩm: ");
                        int updateId = scanner.nextInt();

                        System.out.print("Số lượng mới: ");
                        int newQty = scanner.nextInt();

                        manager.updateQuantity(updateId, newQty);

                        System.out.println("Cập nhật thành công!");
                        break;

                    case 4:
                        manager.deleteOutOfStock();
                        break;

                    case 5:
                        System.out.println("Thoát chương trình...");
                        return;

                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }

            } catch (InvalidProductException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        }
    }
}