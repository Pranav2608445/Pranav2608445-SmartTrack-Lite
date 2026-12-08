package com.smarttrack.controller;

import com.smarttrack.dao.ApplicationDAO;
import com.smarttrack.model.User;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ApplicationController {
    private final ApplicationDAO dao=new ApplicationDAO();
    @PostMapping("/student/apply") public String apply(@RequestParam int jobId,HttpSession session){
        User user=(User)session.getAttribute("user"); if(user==null || !"STUDENT".equals(user.getRole()))return "redirect:/login";
        try{dao.apply(user.getUserId(),jobId);}catch(Exception ignored){}
        return "redirect:/student/dashboard";
    }
    @GetMapping("/student/dashboard") public String student(HttpSession session,Model model){
        User user=(User)session.getAttribute("user"); if(user==null || !"STUDENT".equals(user.getRole()))return "redirect:/login";
        try{model.addAttribute("applications",dao.forStudent(user.getUserId()));}catch(Exception e){model.addAttribute("error","Could not load applications");}
        return "student";
    }
    @GetMapping("/recruiter/dashboard") public String recruiter(HttpSession session,Model model){
        User user=(User)session.getAttribute("user"); if(user==null || !"RECRUITER".equals(user.getRole()))return "redirect:/login";
        try{model.addAttribute("applications",dao.forRecruiter(user.getUserId()));}catch(Exception e){model.addAttribute("error","Could not load applications");}
        return "recruiter";
    }
    @PostMapping("/recruiter/application/status") public String update(@RequestParam int applicationId,@RequestParam String status,HttpSession session){
        User user=(User)session.getAttribute("user"); if(user==null || !"RECRUITER".equals(user.getRole()))return "redirect:/login";
        if(!java.util.Arrays.asList("SHORTLISTED","REJECTED","SELECTED").contains(status))return "redirect:/recruiter/dashboard";
        try{dao.updateStatus(applicationId,status,user.getUserId());}catch(Exception ignored){}
        return "redirect:/recruiter/dashboard";
    }
}