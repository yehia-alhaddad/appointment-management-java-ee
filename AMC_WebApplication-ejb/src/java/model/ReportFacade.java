package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportFacade {
    private Connection connection;

    // Constructor to inject DB connection
    public ReportFacade(Connection connection) {
        this.connection = connection;
    }

    // --- CREATE ---
    public void addReport(Report report) throws SQLException {
        String sql = "INSERT INTO reports (title, description, createdDate, createdBy) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, report.getTitle());
            stmt.setString(2, report.getDescription());
            stmt.setTimestamp(3, new Timestamp(report.getCreatedDate().getTime()));
            stmt.setString(4, report.getCreatedBy());
            stmt.executeUpdate();
        }
    }

    // --- READ ALL ---
    public List<Report> getAllReports() throws SQLException {
        List<Report> reports = new ArrayList<>();
        String sql = "SELECT * FROM reports ORDER BY createdDate DESC";
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                reports.add(mapResultSetToReport(rs));
            }
        }
        return reports;
    }

    // --- READ BY ID ---
    public Report getReportById(int reportId) throws SQLException {
        String sql = "SELECT * FROM reports WHERE reportId = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, reportId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToReport(rs);
                }
            }
        }
        return null;
    }

    // --- UPDATE ---
    public void updateReport(Report report) throws SQLException {
        String sql = "UPDATE reports SET title=?, description=?, createdBy=? WHERE reportId=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, report.getTitle());
            stmt.setString(2, report.getDescription());
            stmt.setString(3, report.getCreatedBy());
            stmt.setInt(4, report.getReportId());
            stmt.executeUpdate();
        }
    }

    // --- DELETE ---
    public void deleteReport(int reportId) throws SQLException {
        String sql = "DELETE FROM reports WHERE reportId=?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, reportId);
            stmt.executeUpdate();
        }
    }

    // --- Helper to map ResultSet → Report object ---
    private Report mapResultSetToReport(ResultSet rs) throws SQLException {
        Report report = new Report();
        report.setReportId(rs.getInt("reportId"));
        report.setTitle(rs.getString("title"));
        report.setDescription(rs.getString("description"));
        report.setCreatedDate(rs.getTimestamp("createdDate"));
        report.setCreatedBy(rs.getString("createdBy"));
        return report;
    }
}
