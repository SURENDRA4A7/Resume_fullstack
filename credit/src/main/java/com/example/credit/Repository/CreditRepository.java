package com.example.credit.Repository;

import com.example.credit.Model.Credit;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CreditRepository {

    private final JdbcTemplate jdbcTemplate;

    public CreditRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Credit credit) {
        String sql = "INSERT INTO credit (customer_name, amount, description) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql,
                credit.getCustomerName(),
                credit.getAmount(),
                credit.getDescription());
    }

    public List<Credit> findAll() {
        String sql = "SELECT * FROM credit";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Credit c = new Credit();
            c.setId(rs.getInt("id"));
            c.setCustomerName(rs.getString("customer_name"));
            c.setAmount(rs.getDouble("amount"));
            c.setDescription(rs.getString("description"));
            return c;
        });
    }

    public int update(Credit credit) {
        String sql = "UPDATE credit SET customer_name=?, amount=?, description=? WHERE id=?";
        return jdbcTemplate.update(sql,
                credit.getCustomerName(),
                credit.getAmount(),
                credit.getDescription(),
                credit.getId());
    }

    public int delete(int id) {
        String sql = "DELETE FROM credit WHERE id=?";
        return jdbcTemplate.update(sql, id);
    }
}
