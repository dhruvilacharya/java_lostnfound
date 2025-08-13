package com.lostandfound.model;

import java.util.Date;

public class FoundItem {
    private int id;
    private String description;
    private String location;
    private Date foundDate;
    private int finderId;
    private String status;
    private Integer claimedById;
    private Date claimedDate;

    // For UI display
    private String finderName;
    private String claimerName;

    public FoundItem(int id, String description, String location, Date foundDate, int finderId, String status,
                     Integer claimedById, Date claimedDate) {
        this.id = id;
        this.description = description;
        this.location = location;
        this.foundDate = foundDate;
        this.finderId = finderId;
        this.status = status;
        this.claimedById = claimedById;
        this.claimedDate = claimedDate;
    }

    // Fixed constructor - was previously incomplete
    public FoundItem(int id, String description, String location, java.sql.Date foundDate, int finderId, String status) {
        this.id = id;
        this.description = description;
        this.location = location;
        this.foundDate = foundDate;
        this.finderId = finderId;
        this.status = status;
        this.claimedById = null;
        this.claimedDate = null;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Date getFoundDate() { return foundDate; }
    public void setFoundDate(Date foundDate) { this.foundDate = foundDate; }

    public int getFinderId() { return finderId; }
    public void setFinderId(int finderId) { this.finderId = finderId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getClaimedById() { return claimedById; }
    public void setClaimedById(Integer claimedById) { this.claimedById = claimedById; }

    public Date getClaimedDate() { return claimedDate; }
    public void setClaimedDate(Date claimedDate) { this.claimedDate = claimedDate; }

    public String getFinderName() { return finderName; }
    public void setFinderName(String finderName) { this.finderName = finderName; }

    public String getClaimerName() { return claimerName; }
    public void setClaimerName(String claimerName) { this.claimerName = claimerName; }


}