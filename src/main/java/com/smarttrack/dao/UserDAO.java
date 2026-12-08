package com.smarttrack.dao;

import com.smarttrack.DBConnection;
import com.smarttrack.model.User;
import java.sql.*;

public class UserDAO {
    public User login(String email, String password) throws Exception {
        String sql="SELECT user_id,name,email,password,role FROM users WHERE email=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setString(1,email);
            try(ResultSet rs=ps.executeQuery()){
                if(rs.next() && org.mindrot.jbcrypt.BCrypt.checkpw(password,rs.getString("password")))
                    return new User(rs.getInt("user_id"),rs.getString("name"),rs.getString("email"),rs.getString("role"));
            }
        } return null;
    }
    public boolean register(String name,String email,String password,String role) throws Exception {
        String sql="INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,name); ps.setString(2,email);
            ps.setString(3,org.mindrot.jbcrypt.BCrypt.hashpw(password,org.mindrot.jbcrypt.BCrypt.gensalt()));
            ps.setString(4,role); ps.executeUpdate();
            if("STUDENT".equals(role)){
                try(ResultSet keys=ps.getGeneratedKeys()){
                    if(keys.next()) try(PreparedStatement profile=c.prepareStatement("INSERT INTO students(user_id,branch,cgpa,skills) VALUES(?,?,?,?)")){
                        profile.setInt(1,keys.getInt(1)); profile.setString(2,"Not provided"); profile.setDouble(3,0); profile.setString(4,""); profile.executeUpdate();
                    }
                }
            } return true;
        } catch(SQLException e){ if(e.getErrorCode()==1062)return false; throw e; }
    }
}