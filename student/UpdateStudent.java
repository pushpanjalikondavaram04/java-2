
package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateStudent {

    public static void main(String[] args) {

      
        String sql = "UPDATE students SET course=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Spring Boot");
            ps.setInt(2, 1);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
