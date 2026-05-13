package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BookServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        // Temporary database using ArrayList
        ArrayList<Book> books = new ArrayList<>();

        books.add(new Book(1, "Java Programming", "James Gosling"));
        books.add(new Book(2, "Servlet Basics", "Oracle"));
        books.add(new Book(3, "Web Development", "John Smith"));

        out.println("<html>");
        out.println("<head>");
        out.println("<title>Book Retrieval</title>");
        out.println("</head>");

        out.println("<body>");

        out.println("<h1>Book Information</h1>");

        out.println("<table border='1' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Title</th>");
        out.println("<th>Author</th>");
        out.println("</tr>");

        for (Book b : books) {

            out.println("<tr>");

            out.println("<td>" + b.getId() + "</td>");
            out.println("<td>" + b.getTitle() + "</td>");
            out.println("<td>" + b.getAuthor() + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</body>");
        out.println("</html>");
    }
}