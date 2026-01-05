package co.istad.jdbc;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.view.View;

import java.math.BigDecimal;
import java.util.List;

public class JdbcApp {
    public static void main(String[] args) {
        // Initialize connection with database
        DatabaseConfig.init();
        ProductService productService = new ProductServiceImpl();

        while (true) {
            // Print all menu
            View.printMenu();

            int menu = InputUtil.getInteger("Enter menu option: ");
            // Start operations
            switch (menu) {
                case 0 -> System.exit(0);
                case 1 -> {
                    System.out.println("------------ LIST ALL PRODUCT ------------");
                    try {
                        List<Product> productList = productService.findAll();
                        View.printProductList(productList);
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 2 -> {
                    System.out.println("------------ SEARCH PRODUCT ------------");
                    try {
                        Product product = productService.findProductById(InputUtil.getInteger("Enter product ID: "));
                        View.printProduct(product);
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 3 -> {
                    Product product = new Product();
                    System.out.println("------------ CREATE PRODUCT ------------");
                    product.setCode(InputUtil.getText("Enter product code: "));
                    product.setName(InputUtil.getText("Enter product name: "));
                    product.setPrice(InputUtil.getMoney("Enter product price: "));
                    product.setQty(InputUtil.getInteger("Enter product qty: "));
                    product.setStatus(true);

                    try {
                        productService.save(product);
                        View.printHeader("Product saved successfully...!");
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.println("------------ UPDATE PRODUCT ------------");
                    Integer id = InputUtil.getInteger("Enter product ID: ");
                    String name = InputUtil.getText("Enter product name: ");
                    BigDecimal price = InputUtil.getMoney("Enter product price: ");
                    Integer qty = InputUtil.getInteger("Enter product qty: ");
                    Boolean status = InputUtil.getBoolean("Enter product status: ");

                    Product productUpdate = new Product(null, null, name, price, qty, status);

                    try {
                        Product product = productService.update(id, productUpdate);
                        View.printProduct(product);
                    } catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                case 5 -> {
                    try {
                        System.out.println("------------ DELETE PRODUCT ------------");
                        productService.delete(InputUtil.getInteger("Enter product ID: "));
                    }  catch (RuntimeException e) {
                        View.printHeader(e.getMessage());
                    }
                }
                default -> System.out.println("Invalid menu...!");
            }
        }
    }
}
