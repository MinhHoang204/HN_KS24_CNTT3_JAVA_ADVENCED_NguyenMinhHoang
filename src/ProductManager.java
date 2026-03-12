import java.util.*;
import java.util.stream.*;

public class ProductManager {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) throws InvalidProductException {
        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == product.getId());

        if (exists) {
            throw new InvalidProductException("ID sản phẩm đã tồn tại!");
        }

        products.add(product);
    }

    public void displayProducts() {
        if (products.isEmpty()) {
            System.out.println("Danh sách sản phẩm trống.");
            return;
        }

        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Qty", "Category");
        products.forEach(p ->
                System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n",
                        p.getId(),
                        p.getName(),
                        p.getPrice(),
                        p.getQuantity(),
                        p.getCategory()
                )
        );
    }

    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {
        Optional<Product> productOpt = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        Product product = productOpt.orElseThrow(() ->
                new InvalidProductException("Không tìm thấy sản phẩm với ID: " + id));
        product.setQuantity(newQuantity);
    }

    public void deleteOutOfStock() {
        products.removeIf(p -> p.getQuantity() == 0);
        System.out.println("Đã xóa các sản phẩm hết hàng.");
    }
}
