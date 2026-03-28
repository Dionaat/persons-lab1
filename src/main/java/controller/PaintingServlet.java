package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/paintings")
public class PaintingServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public PaintingServlet() {
        super();
    }

    protected void doGet(HttpServletRequest request, 
                        HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter writer = response.getWriter();
        try {
            writer.println("<!DOCTYPE html>");
            writer.println("<html lang='ru'><head><meta charset='UTF-8'>");
            writer.println("<title>Картины</title></head><body>");
            writer.println("<h2>🖼️ Список картин</h2>");
            writer.println("<p>Здесь будет вывод данных о картинах</p>");
            writer.println("<ul>");
            writer.println("  <li>Название, Год, Техника, Жанр, Размер</li>");
            writer.println("</ul>");
            writer.println("<a href='/artists/'>← На главную</a>");
            writer.println("</body></html>");
        } finally {
            writer.close();
        }
    }

    protected void doPost(HttpServletRequest request, 
                         HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}