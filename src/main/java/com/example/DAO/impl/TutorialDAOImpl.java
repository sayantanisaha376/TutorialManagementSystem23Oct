package com.example.DAO.impl;

import com.example.DAO.TutorialDAO;
import com.example.config.Utility;
import com.example.entity.Tutorial;
import com.example.exception.DatabaseOperationsException;
import com.example.exception.TutorialNotFoundException;

import java.sql.*;
import java.util.ArrayList;

public class TutorialDAOImpl implements TutorialDAO {

    private Tutorial extractTutorialFromResultSet(ResultSet rs) throws SQLException {
        Tutorial tutorial = new Tutorial();
        tutorial.setId(rs.getInt("tutorial_id"));
        tutorial.setTitle(rs.getString("title"));
        tutorial.setAuthor(rs.getString("author"));
        tutorial.setUrl(rs.getString("url"));
        Date sqlDate = rs.getDate("published_date");
        if (sqlDate != null) {
            tutorial.setPublishedDate(sqlDate.toLocalDate());
        }
        return tutorial;
    }

    @Override
    public void addTutorial(Tutorial tutorial) throws DatabaseOperationsException {
        String SQL = "INSERT INTO tutorials (title, author, url, published_date) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = Utility.makeCon();
            pstmt = conn.prepareStatement(SQL, new String[]{"tutorial_id"});
            pstmt.setString(1, tutorial.getTitle());
            pstmt.setString(2, tutorial.getAuthor());
            pstmt.setString(3, tutorial.getUrl());
            pstmt.setDate(4, tutorial.getPublishedDate() != null ? Date.valueOf(tutorial.getPublishedDate()) : null);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new DatabaseOperationsException("Creating tutorial failed, no rows affected.");
            }
            try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    tutorial.setId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating tutorial failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new DatabaseOperationsException("Error adding tutorial: " + e.getMessage(), e);
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException ignored) {}
            Utility.closeConnection(conn);
        }
    }

    @Override
    public Tutorial getTutorialById(int id) throws TutorialNotFoundException, DatabaseOperationsException {
        String SQL = "SELECT * FROM tutorials WHERE tutorial_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            conn = Utility.makeCon();
            pstmt = conn.prepareStatement(SQL);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractTutorialFromResultSet(rs);
            } else {
                throw new TutorialNotFoundException("Tutorial with ID " + id + " not found.");
            }
        } catch (SQLException e) {
            throw new DatabaseOperationsException("Error retrieving tutorial by ID: " + e.getMessage(), e);
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
            if (pstmt != null) try { pstmt.close(); } catch (SQLException ignored) {}
            Utility.closeConnection(conn);
        }
    }

    @Override
    public ArrayList<Tutorial> getAllTutorials() throws DatabaseOperationsException {
        ArrayList<Tutorial> tutorials = new ArrayList<>();
        String SQL = "SELECT * FROM tutorials ORDER BY tutorial_id";
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        try {
            conn = Utility.makeCon();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(SQL);
            while (rs.next()) {
                tutorials.add(extractTutorialFromResultSet(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseOperationsException("Error retrieving all tutorials: " + e.getMessage(), e);
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException ignored) {}
            if (stmt != null) try { stmt.close(); } catch (SQLException ignored) {}
            Utility.closeConnection(conn);
        }
        return tutorials;
    }

    @Override
    public void updateTutorial(Tutorial tutorial) throws TutorialNotFoundException, DatabaseOperationsException {
        String SQL = "UPDATE tutorials SET title = ?, author = ?, url = ?, published_date = ? WHERE tutorial_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = Utility.makeCon();
            pstmt = conn.prepareStatement(SQL);
            pstmt.setString(1, tutorial.getTitle());
            pstmt.setString(2, tutorial.getAuthor());
            pstmt.setString(3, tutorial.getUrl());
            pstmt.setDate(4, tutorial.getPublishedDate() != null ? Date.valueOf(tutorial.getPublishedDate()) : null);
            pstmt.setInt(5, tutorial.getId());
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new TutorialNotFoundException("Tutorial with ID " + tutorial.getId() + " not found for update.");
            }
        } catch (SQLException e) {
            throw new DatabaseOperationsException("Error updating tutorial: " + e.getMessage(), e);
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException ignored) {}
            Utility.closeConnection(conn);
        }
    }

    @Override
    public void deleteTutorial(int id) throws TutorialNotFoundException, DatabaseOperationsException {
        String SQL = "DELETE FROM tutorials WHERE tutorial_id = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = Utility.makeCon();
            pstmt = conn.prepareStatement(SQL);
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            if (affectedRows == 0) {
                throw new TutorialNotFoundException("Tutorial with ID " + id + " not found for deletion.");
            }
        } catch (SQLException e) {
            throw new DatabaseOperationsException("Error deleting tutorial: " + e.getMessage(), e);
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException ignored) {}
            Utility.closeConnection(conn);
        }
    }
}
