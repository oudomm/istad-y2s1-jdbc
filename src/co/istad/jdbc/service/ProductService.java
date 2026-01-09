package co.istad.jdbc.service;

import co.istad.jdbc.model.Product;

import java.util.List;

public interface ProductService {

    void save(Product product);

    List<Product> findAll();

    Product findProductById(Integer id);

    Product update(Integer id, Product product);

    void updateByCode(String code, Product product);

    void delete(Integer id);

    void deleteByCode(String code);
}
