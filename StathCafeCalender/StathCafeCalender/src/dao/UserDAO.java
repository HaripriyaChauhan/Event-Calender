package dao;

import model.User;
import java.sql.*;

public class UserDAO{
    public User login( String username, String password) throws SQLException{
        String sql="SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement stmt= DBConnection.getConnection().prepareStatement(sql);
        stmt.setString(1, username);
        stmt.setString(2, password);
        
        ResultSet rs= stmt.executeQuery();
        if(rs.next()){
            return new User(rs.getInt("user_id"), rs.getString("username"), rs.getString("role"));
                    }
        return null;
    }
        
    }


