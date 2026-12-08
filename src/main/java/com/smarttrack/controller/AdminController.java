package com.smarttrack.controller;

import com.smarttrack.DBConnection;
import com.smarttrack.model.User;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.sql.*;

@Controller
public class AdminController {
    @GetMapping("/admin/dashboard") public String dashboard(HttpSession session,Model model){
        User user=(User)session.getAttribute("user"); if(user==null || !"ADMIN".equals(user.getRole()))return "redirect:/login";
        try(Connection c=DBConnection.getConnection(); Statement st=c.createStatement()){
            model.addAttribute("students",count(st,"SELECT COUNT(*) FROM students"));
            model.addAttribute("recruiters",count(st,"SELECT COUNT(*) FROM users WHERE role='RECRUITER'"));
            model.addAttribute("jobs",count(st,"SELECT COUNT(*) FROM jobs"));
            model.addAttribute("applications",count(st,"SELECT COUNT(*) FROM applications"));
        }catch(Exception e){model.addAttribute("error","Could not load dashboard statistics");}
        return "admin";
    }
    private int count(Statement st,String sql)throws Exception{try(ResultSet rs=st.executeQuery(sql)){rs.next();return rs.getInt(1);}}
}