package models;

public class Job {
    private String title, company, location;

    public Job(String t, String c, String l) {
        title = t; 
        company = c; 
        location = l;
    }

    public String getTitle(){ return title; }
    public String getCompany(){ return company; }
    public String getLocation(){ return location; }
}
