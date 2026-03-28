package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/artists")
public class ArtistServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public ArtistServlet() {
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
            writer.println("<title>Художники</title></head><body>");
            writer.println("<h2>🎨 Список художников</h2>");
            writer.println("<p>Здесь будет вывод данных о художниках</p>");
            writer.println("<ul>");
            writer.println("  <li>ФИО, Дата рождения, Страна, Стиль</li>");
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