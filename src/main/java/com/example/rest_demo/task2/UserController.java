package com.example.rest_demo.task2;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// Code review for this task is provided as inline comments
public class UserController {

    // Hardcoded database credentials; password must be encrypted
    // Better to read from environment variables for flexibility to run the application in different environments
    private static String DB_URL = "jdbc:mysql://localhost:3306/mydb"; // should be final
    private static final String USER = "root";
    private static final String PASS = "password";

    public void doGet(HttpServletRequest request, HttpServletResponse response) {
        String userId = request.getParameter("userId");

        try {
            Class.forName("com.mysql.jdbc.Driver");
            // better to open connection in "try with resource" block,
            // so that connection will be closed if any exception is thrown in this try block
            Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement stmt = conn.createStatement();

            // userId parameter should be validated and checked for SQL injection
            String sql = "SELECT * FROM Users WHERE id = '" + userId + "'";
            ResultSet rs = stmt.executeQuery(sql);

            List<String> users = new ArrayList<>();
            while (rs.next()) {
                users.add(rs.getString("name"));
            }

            response.setContentType("application/json");
            response.setStatus(200);

            // toString() method returns what is not expected - a reference to the instance
            // ArrayList should be represented as JSON.
            response.getWriter().println(users.toString());

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            // error message and stacktrace should be sent to Logger, not printed to console
            // INTERNAL_SERVER_ERROR Http code should be returned to the client
            // here, it's not clear why an exception was thrown
            // there could be several reasons for the exception in the try block
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void doPost(HttpServletRequest req, HttpServletResponse resp) {
        // not a good idea to send credentials as parameters
        // send as an encrypted payload, at least password
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // check for nullability of username
        if (username.length() < 5) {
            try {
                resp.getWriter().write("Username is too short!");
            } catch (Exception ex) {
                // error message and stacktrace should be sent to Logger, not printed to console
                ex.printStackTrace();
                // "Validation Error" should be returned to the client
            }
        }

        // static member reassigned from instance of the Class
        this.DB_URL = "jdbc:mysql://localhost:3306/anotherdb";

        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            resp.setStatus(500); // should return BAD_REQUEST(400), not INTERNAL_SERVER_ERROR (500)
            return;
        }

        // use Logger, not printing to console
        System.out.println("Received user: " + username);

        // the following block of code is redundant
        for (int i = 0; i < 100; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(i + " ");
            }
        }

        // an exception can be thrown,
        // to wrap up with try/catch block,
        // log error message and stacktrace
        resp.getWriter().write("User successfully created!");
    }
}
