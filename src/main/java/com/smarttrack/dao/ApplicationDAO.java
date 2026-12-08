package com.smarttrack.dao;

import com.smarttrack.DBConnection;
import com.smarttrack.model.Application;
import java.sql.*;
import java.util.*;

public class ApplicationDAO {
    public boolean apply(int userId,int jobId) throws Exception {
        String sql="INSERT INTO applications(student_id,job_id) SELECT student_id,? FROM students WHERE user_id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){
            ps.setInt(1,jobId); ps.setInt(2,userId); return ps.executeUpdate()>0;
        } catch(SQLException e){ if(e.getErrorCode()==1062)return false; throw e; }
    }
    public List<Application> forStudent(int userId) throws Exception {
        List<Application> list=new ArrayList<>();
        String sql="SELECT a.application_id,a.job_id,j.job_title,j.company_name,a.status,a.application_date FROM applications a JOIN students s ON a.student_id=s.student_id JOIN jobs j ON a.job_id=j.job_id WHERE s.user_id=? ORDER BY a.application_date DESC";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,userId); try(ResultSet rs=ps.executeQuery()){ while(rs.next()){ Application a=new Application(); a.setApplicationId(rs.getInt(1)); a.setJobId(rs.getInt(2)); a.setJobTitle(rs.getString(3)); a.setCompanyName(rs.getString(4)); a.setStatus(rs.getString(5)); a.setApplicationDate(rs.getString(6)); list.add(a); } } } return list;
    }
    public List<Application> forRecruiter(int recruiterId) throws Exception {
        List<Application> list=new ArrayList<>();
        String sql="SELECT a.application_id,u.name,j.job_title,j.company_name,a.status,a.application_date FROM applications a JOIN students s ON a.student_id=s.student_id JOIN users u ON s.user_id=u.user_id JOIN jobs j ON a.job_id=j.job_id WHERE j.recruiter_id=? ORDER BY a.application_date DESC";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setInt(1,recruiterId); try(ResultSet rs=ps.executeQuery()){ while(rs.next()){ Application a=new Application(); a.setApplicationId(rs.getInt(1)); a.setStudentName(rs.getString(2)); a.setJobTitle(rs.getString(3)); a.setCompanyName(rs.getString(4)); a.setStatus(rs.getString(5)); a.setApplicationDate(rs.getString(6)); list.add(a); } } } return list;
    }
    public void updateStatus(int applicationId,String status,int recruiterId) throws Exception {
        String sql="UPDATE applications a JOIN jobs j ON a.job_id=j.job_id SET a.status=? WHERE a.application_id=? AND j.recruiter_id=?";
        try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql)){ ps.setString(1,status); ps.setInt(2,applicationId); ps.setInt(3,recruiterId); ps.executeUpdate(); }
    }
}