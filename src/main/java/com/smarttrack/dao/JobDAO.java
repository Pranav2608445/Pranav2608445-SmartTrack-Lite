package com.smarttrack.dao;

import com.smarttrack.DBConnection;
import com.smarttrack.model.Job;
import java.sql.*;
import java.util.*;

public class JobDAO {
    public List<Job> getAllJobs() throws Exception {
        List<Job> jobs=new ArrayList<>();
        String sql="SELECT job_id,company_name,job_title,description,min_cgpa,branch,deadline FROM jobs ORDER BY created_at DESC";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()){
            while(rs.next()){ Job j=new Job(); j.setJobId(rs.getInt("job_id")); j.setCompanyName(rs.getString("company_name")); j.setJobTitle(rs.getString("job_title")); j.setDescription(rs.getString("description")); j.setMinCgpa(rs.getDouble("min_cgpa")); j.setBranch(rs.getString("branch")); j.setDeadline(rs.getString("deadline")); jobs.add(j); }
        } return jobs;
    }
    public void addJob(int recruiterId,String company,String title,String description,double cgpa,String branch,String deadline) throws Exception {
        String sql="INSERT INTO jobs(recruiter_id,company_name,job_title,description,min_cgpa,branch,deadline) VALUES(?,?,?,?,?,?,?)";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setInt(1,recruiterId); ps.setString(2,company); ps.setString(3,title); ps.setString(4,description); ps.setDouble(5,cgpa); ps.setString(6,branch);
            if(deadline==null || deadline.isBlank()) ps.setNull(7,Types.DATE); else ps.setDate(7,java.sql.Date.valueOf(deadline));
            ps.executeUpdate();
        }
    }
}