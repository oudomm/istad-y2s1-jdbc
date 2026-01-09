package co.istad.jdbc.service;

import co.istad.jdbc.dao.ProductDao;
import co.istad.jdbc.dao.ProductDaoImpl;
import co.istad.jdbc.model.Product;

import java.sql.SQLException;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final ProductDao productDao;

    public ProductServiceImpl() {
        productDao = new ProductDaoImpl();
    }

    @Override
    public void save(Product product) {
        try {
            int affectedRow = productDao.save(product);
            if (affectedRow < 1) {
                throw new RuntimeException("Insert new record failed");
            }
        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Product> findAll() {
        try {
            return productDao.findAll();
        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Product findProductById(Integer id) {
        try {
            return productDao.findByProductId(id);
        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }

    }

    @Override
    public Product update(Integer id, Product product) {
        try {
            return productDao.update(id, product);
        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void updateByCode(String code, Product product) {
        try {
            // Validate product code
            Product foundProduct = productDao.findByCode(code)
                    .orElseThrow(() -> new RuntimeException("Product code doesn't exist...!"));

            // Partially update: name, price, qty
            if (!product.getName().isBlank()) {
                foundProduct.setName(product.getName());
            }

            if (product.getPrice() != null) {
                foundProduct.setPrice(product.getPrice());
            }

            if (product.getQty() != null) {
                foundProduct.setQty(product.getQty());
            }

            int affectRow = productDao.updateByCode(code, foundProduct);
            if (affectRow < 1) {
                throw new RuntimeException("Update operation failed...!");
            }

        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void delete(Integer id) {
        try {
            productDao.delete(id);
        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void deleteByCode(String code) {
        try {
            // Validate product code
            if (!productDao.existsByCode(code))
                throw new RuntimeException("Product code doesn't exist...!");

            int affectRow = productDao.deleteByCode(code);
            if (affectRow < 1)
                throw new RuntimeException("Delete operation failed...!");
        } catch (SQLException e) {
            System.out.println("SQL errored: " + e.getMessage());
            throw new RuntimeException(e.getMessage());
        }
    }
}
