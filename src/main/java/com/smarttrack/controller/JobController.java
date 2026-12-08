package com.smarttrack.controller;

import com.smarttrack.dao.JobDAO;
import com.smarttrack.model.User;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class JobController {
    private final JobDAO dao=new JobDAO();
    @GetMapping("/jobs") public String jobs(HttpSession session,Model model){
        if(session.getAttribute("user")==null)return "redirect:/login";
        try{model.addAttribute("jobs",dao.getAllJobs());return "jobs";}catch(Exception e){model.addAttribute("error","Could not load jobs");return "jobs";}
    }
    @PostMapping("/recruiter/jobs/add") public String addJob(@ModelAttribute User ignored,@RequestParam String companyName,@RequestParam String jobTitle,@RequestParam String description,@RequestParam(defaultValue="0") double minCgpa,@RequestParam(defaultValue="ALL") String branch,@RequestParam(required=false) String deadline,HttpSession session){
        User user=(User)session.getAttribute("user"); if(user==null || !"RECRUITER".equals(user.getRole()))return "redirect:/login";
        try{dao.addJob(user.getUserId(),companyName,jobTitle,description,minCgpa,branch,deadline);}catch(Exception ignoredError){}
        return "redirect:/recruiter/dashboard";
    }
}