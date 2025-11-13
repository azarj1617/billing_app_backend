package com.webapp.java.controllers.DAOModel;

import com.webapp.java.controllers.DTOModels.User;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class UserDao {

    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Create user
    public int createUser(User user) {
        String sql = "INSERT INTO users (user_name, user_password, user_status, created_at) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                user.getUserName(),
                user.getUserPassword(),
                user.getUserStatus(),
                user.getCreatedAt());
    }

    public User findByUserNameAndPassword(String userName, String password) {
        String sql = "SELECT * FROM users WHERE user_name = ? AND user_password = SHA2(?, 256)";
        try {
            return jdbcTemplate.queryForObject(sql, new Object[]{userName, password},UserDao::mapRow);
        } catch (EmptyResultDataAccessException e) {
            return null; // no user found
        }
    }
    public List<User> getAllUsers() {
        List<User> userList = jdbcTemplate.query("SELECT * FROM users",UserDao::mapRow);
        return userList;
    }

    // RowMapper for User
//    private static class UserRowMapper implements RowMapper<User> {
//        @Override
        public static User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setUserId(rs.getLong("user_id"));
            user.setUserName(rs.getString("user_name"));
            user.setUserPassword(rs.getString("user_password"));
            user.setUserStatus(rs.getString("user_status"));
            user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            return user;
        }
}
