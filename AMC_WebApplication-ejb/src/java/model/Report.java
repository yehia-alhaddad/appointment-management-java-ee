package model;

import java.util.Date;

public class Report {
    private int reportId;
    private String title;
    private String description;
    private Date createdDate;
    private String createdBy; // manager who generated it

    // --- Constructors ---
    public Report() {}

    public Report(int reportId, String title, String description, Date createdDate, String createdBy) {
        this.reportId = reportId;
        this.title = title;
        this.description = description;
        this.createdDate = createdDate;
        this.createdBy = createdBy;
    }

    // --- Getters and Setters ---
    public int getReportId() {
        return reportId;
    }
    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public Date getCreatedDate() {
        return createdDate;
    }
    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

    public String getCreatedBy() {
        return createdBy;
    }
    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }
}
