package co.istad.jdbc.dao;

import co.istad.jdbc.config.DatabaseConfig;
import co.istad.jdbc.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductDaoImpl implements ProductDao {

    private final Connection conn;

    public ProductDaoImpl() {
        conn = DatabaseConfig.getConn();
    }

    @Override
    public int save(Product product) throws SQLException {

        String sql = """
                INSERT INTO products (code, name, price, qty, status)
                VALUES (?, ?, ?, ?, ?)
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, product.getCode());
        pstmt.setString(2, product.getName());
        pstmt.setBigDecimal(3, product.getPrice());
        pstmt.setInt(4, product.getQty());
        pstmt.setBoolean(5, product.getStatus());

        return pstmt.executeUpdate();
    }

    @Override
    public List<Product> findAll() throws SQLException {

        Statement stmt = conn.createStatement();

        String sql = """
                SELECT *
                FROM products
                """;

        ResultSet rs = stmt.executeQuery(sql);
        List<Product> products = new ArrayList<>();
        while (rs.next()) {
            Product product = new Product();
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQty(rs.getInt("qty"));
            product.setStatus(rs.getBoolean("status"));
            products.add(product);
        }

        return products;
    }

    @Override
    public Product findByProductId(Integer id) throws SQLException {

        String sql = """
                SELECT * FROM products
                WHERE id = ?
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);
        ResultSet result = pstmt.executeQuery();
        Product product = new Product();
        while (result.next()) {
            product.setId(result.getInt("id"));
            product.setCode(result.getString("code"));
            product.setName(result.getString("name"));
            product.setPrice(result.getBigDecimal("price"));
            product.setQty(result.getInt("qty"));
            product.setStatus(result.getBoolean("status"));
        }

        return product;
    }

    @Override
    public Product update(Integer id, Product productUpdate) throws SQLException {

        Product product = findByProductId(id);

        if (product != null) {
            String sql = """
                    UPDATE products
                    SET name = ?, price = ?, qty = ?, status = ?
                    WHERE id = ?
                    """;

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, productUpdate.getName());
            pstmt.setBigDecimal(2, productUpdate.getPrice());
            pstmt.setInt(3, productUpdate.getQty());
            pstmt.setBoolean(4, productUpdate.getStatus());
            pstmt.setInt(5, id);

            int affectedRow = pstmt.executeUpdate();

            if (affectedRow > 0) {
                return findByProductId(id);
            }
        }

        return null;
    }

    @Override
    public int updateByCode(String code, Product product) throws SQLException {

        String sql = """
                UPDATE products
                SET name = ?, price = ?, qty = ?
                WHERE code = ?
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, product.getName());
        pstmt.setBigDecimal(2, product.getPrice());
        pstmt.setInt(3, product.getQty());
        pstmt.setString(4, product.getCode());

        return pstmt.executeUpdate();
    }

    @Override
    public Optional<Product> findByCode(String code) throws SQLException {

        String sql = """
                SELECT * 
                FROM products
                WHERE code = ?
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, code);

        ResultSet rs = pstmt.executeQuery();
        Product product;

        if (rs.next()) {
            product = new Product();
            product.setId(rs.getInt("id"));
            product.setCode(rs.getString("code"));
            product.setName(rs.getString("name"));
            product.setPrice(rs.getBigDecimal("price"));
            product.setQty(rs.getInt("qty"));
            product.setStatus(rs.getBoolean("status"));
            return Optional.of(product);
        }

        return Optional.empty();
    }

    @Override
    public int delete(Integer id) throws SQLException {

        String sql = """
                DELETE FROM products
                WHERE id = ?
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);

        return pstmt.executeUpdate();
    }

    @Override
    public int deleteByCode(String code) throws SQLException {

        String sql = """
                    DELETE FROM products 
                    WHERE code = ?
                    """;
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, code);

        return pstmt.executeUpdate();
    }

    @Override
    public boolean existsByCode(String code) throws SQLException {

        String sql = """
                SELECT EXISTS(SELECT *
                    FROM products
                    WHERE code = ?);
                """;

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, code);

        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            return rs.getBoolean("exists");
        }

        return false;
    }
}
