package com.smarttrack.model;

public class Job {
    private int jobId; private String companyName, jobTitle, description, branch, deadline; private double minCgpa;
    public int getJobId(){return jobId;} public void setJobId(int v){jobId=v;}
    public String getCompanyName(){return companyName;} public void setCompanyName(String v){companyName=v;}
    public String getJobTitle(){return jobTitle;} public void setJobTitle(String v){jobTitle=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getBranch(){return branch;} public void setBranch(String v){branch=v;}
    public String getDeadline(){return deadline;} public void setDeadline(String v){deadline=v;}
    public double getMinCgpa(){return minCgpa;} public void setMinCgpa(double v){minCgpa=v;}
}