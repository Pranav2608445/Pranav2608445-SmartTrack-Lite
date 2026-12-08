package com.smarttrack.model;

public class Application {
    private int applicationId, studentId, jobId; private String studentName, jobTitle, companyName, status, applicationDate;
    public int getApplicationId(){return applicationId;} public void setApplicationId(int v){applicationId=v;}
    public int getStudentId(){return studentId;} public void setStudentId(int v){studentId=v;}
    public int getJobId(){return jobId;} public void setJobId(int v){jobId=v;}
    public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
    public String getJobTitle(){return jobTitle;} public void setJobTitle(String v){jobTitle=v;}
    public String getCompanyName(){return companyName;} public void setCompanyName(String v){companyName=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public String getApplicationDate(){return applicationDate;} public void setApplicationDate(String v){applicationDate=v;}
}