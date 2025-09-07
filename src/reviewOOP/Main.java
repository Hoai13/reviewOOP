package reviewOOP;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Store store = new Store();
        Scanner sc = new Scanner(System.in);

        store.addProduct(new Product("Bánh mì", 10000, "Đồ ăn", 10));
        store.addProduct(new Product("Coca", 10000, "Đồ uống", 20));
        store.addProduct(new Product("Cà phê", 10000, "Đồ uống", 30));

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Cập nhật sản phẩm");
            System.out.println("2. Hiển thị sản phẩm theo danh mục");
            System.out.println("3. Tính tổng giá trị tồn kho theo danh mục");
            System.out.println("4. Giảm giá cho sản phẩm");
            System.out.println("5. Đặt hàng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    //cập nhật sản phẩm
                    System.out.print("Nhập tên sản phẩm cần cập nhật: ");
                    String oldName = sc.nextLine();
                    Product p = store.getProductByName(oldName);

                    if (p != null) {
                        System.out.print("Nhập tên mới: ");
                        String newName = sc.nextLine();

                        System.out.print("Nhập giá mới: ");
                        double newPrice = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Nhập danh mục mới: ");
                        String newCategory = sc.nextLine();

                        p.update(newPrice, newCategory, newName);
                        System.out.println("Đã cập nhật: " + p.name + " - " + p.price + " - " + p.category);
                    } else {
                        System.out.println("Không tìm thấy sản phẩm!");
                    }
                    break;

                case 2:
                	//hiển thị theo giá hoặc danh mục
                    System.out.println("Bạn muốn hiển thị theo:");
                    System.out.println("1. Danh mục");
                    System.out.println("2. Giá (tăng dần)");
                    System.out.print("Chọn: ");
                    int subChoice = sc.nextInt();
                    sc.nextLine();

                    if (subChoice == 1) {
                        System.out.print("Nhập danh mục muốn xem: ");
                        String category = sc.nextLine();
                        store.showByCategory(category);
                    } else if (subChoice == 2) {
                        store.showByPrice();
                    } else {
                        System.out.println("Lựa chọn không hợp lệ!");
                    }
                    break;

                case 3:
                    System.out.print("Nhập danh mục muốn tính tổng giá trị tồn kho: ");
                    String catValue = sc.nextLine();
                    double totalValue = store.totalValueByCategory(catValue);
                    System.out.println("Tổng giá trị tồn kho của " + catValue + " = " + totalValue);
                    break;

                case 4:
                    //giảm giá
                    System.out.print("Nhập tên sản phẩm muốn giảm giá: ");
                    String discountName = sc.nextLine();
                    Product discountProduct = store.getProductByName(discountName);

                    if (discountProduct != null) {
                        System.out.print("Nhập % giảm giá: ");
                        double percent = sc.nextDouble();
                        sc.nextLine();

                        discountProduct.applyDiscount(percent);
                        System.out.println("Giá sau giảm của " + discountProduct.name + " = " + discountProduct.price);
                        System.out.println("Thông tin mới: " + discountProduct.name + " - " 
                                           + discountProduct.price + " - " + discountProduct.category);
                    } else {
                        System.out.println("Không tìm thấy sản phẩm để giảm giá!");
                    }
                    break;

                case 5:
                    //đặt hàng
                    System.out.print("Nhập tên sản phẩm muốn đặt: ");
                    String orderName = sc.nextLine();

                    System.out.print("Nhập số lượng muốn đặt: ");
                    int qty = sc.nextInt();

                    double bill = store.order(orderName, qty);
                    if (bill > 0) {
                        System.out.println("Tổng tiền đơn hàng: " + bill);
                        Product ordered = store.getProductByName(orderName);
                        System.out.println("Số lượng còn lại của " + ordered.name + " = " + ordered.quantity);
                    } else {
                        System.out.println("Đặt hàng thất bại (không đủ số lượng hoặc không có sản phẩm)!");
                    }

                    break;

                case 0:
                    System.out.println("Thoát chương trình.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
