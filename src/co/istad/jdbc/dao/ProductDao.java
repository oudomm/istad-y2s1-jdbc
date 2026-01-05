package co.istad.jdbc.dao;

import co.istad.jdbc.model.Product;

import java.sql.SQLException;
import java.util.List;

public interface ProductDao {

    // 1. Create a new record
    // 2. Expected return value -> return type

    int save(Product product) throws SQLException;

    // 1. Read all records
    // 2. Expected return value -> return type
    // 3. Parameters
    List<Product> findAll() throws SQLException;

    // Find by Product ID
    Product findByProductId(Integer id) throws SQLException;


    // Update
    Product update(Integer id, Product product) throws SQLException;

    // Delete
    int delete(Integer id) throws SQLException;
}
