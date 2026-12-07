
package com.mycompany.testapp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ReviewDAO {

    public static void saveReview(ModerationResult r) throws SQLException {

        String sql = "INSERT INTO reviews "
                + "(line_no, review_text, classification, confidence, reason) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, r.lineNo());
            ps.setString(2, r.review());
            ps.setString(3, r.label().name());
            ps.setDouble(4, r.confidence());
            ps.setString(5, r.reason());

            ps.executeUpdate();
        }
    }
}
