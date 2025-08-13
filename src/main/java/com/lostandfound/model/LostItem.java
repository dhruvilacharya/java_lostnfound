package com.lostandfound.model;

import java.util.Date;

public class LostItem {
    private int id;
    private String description;
    private String location;
    private Date lostDate;
    private int ownerId;  // Changed from userId to match controller usage
    private String status;

    // For UI display
    private String ownerName;  // Changed from reporterName to match controller usage

    public LostItem(int id, String description, String location, Date lostDate, int ownerId, String status) {
        this.id = id;
        this.description = description;
        this.location = location;
        this.lostDate = lostDate;
        this.ownerId = ownerId;
        this.status = status;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public Date getLostDate() { return lostDate; }
    public void setLostDate(Date lostDate) { this.lostDate = lostDate; }

    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }

    // These were originally userId methods - now redirecting to ownerId for compatibility
    public int getUserId() { return ownerId; }
    public void setUserId(int userId) { this.ownerId = userId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    // For backward compatibility with any existing code
    public String getReporterName() { return ownerName; }
    public void setReporterName(String reporterName) { this.ownerName = reporterName; }

    @Override
    public String toString() {
        return "LostItem{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                ", lostDate=" + lostDate +
                ", ownerId=" + ownerId +
                ", status='" + status + '\'' +
                ", ownerName='" + ownerName + '\'' +
                '}';
    }
}
