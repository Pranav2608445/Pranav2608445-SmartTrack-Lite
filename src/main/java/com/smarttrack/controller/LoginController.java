package com.smarttrack.controller;

import com.smarttrack.dao.UserDAO;
import com.smarttrack.model.User;
import javax.servlet.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {
    private final UserDAO userDAO=new UserDAO();
    @GetMapping({"/","/login"}) public String loginPage(){return "login";}
    @PostMapping("/login") public String login(@RequestParam String email,@RequestParam String password,HttpSession session,Model model){
        try{ User user=userDAO.login(email,password); if(user==null){model.addAttribute("error","Invalid email or password");return "login";}
            session.setAttribute("user",user);
            return "redirect:/"+user.getRole().toLowerCase()+"/dashboard";
        }catch(Exception e){model.addAttribute("error","Unable to connect to database. Check db.properties.");return "login";}
    }
    @GetMapping("/register") public String registerPage(){return "register";}
    @PostMapping("/register") public String register(@RequestParam String name,@RequestParam String email,@RequestParam String password,@RequestParam(defaultValue="STUDENT") String role,Model model){
        try{ if(!role.equals("STUDENT") && !role.equals("RECRUITER")){model.addAttribute("error","Invalid role");return "register";}
            if(password.length()<6){model.addAttribute("error","Password must contain at least 6 characters");return "register";}
            if(userDAO.register(name,email,password,role)){model.addAttribute("message","Registration successful. Please log in.");return "login";}
            model.addAttribute("error","Email is already registered");return "register";
        }catch(Exception e){e.printStackTrace(); model.addAttribute("error","Registration failed. Check the Tomcat console for the exact database error.");return "register";}
    }
    @GetMapping("/logout") public String logout(HttpSession session){session.invalidate();return "redirect:/login";}
}