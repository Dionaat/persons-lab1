package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import domain.Artist;
import exception.DAOException;
import dao.ArtistDbDAO;

@WebServlet("/artists")
public class ArtistServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    public ArtistServlet() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Создаём DAO для работы с художниками
        ArtistDbDAO artistDao = new ArtistDbDAO();
        List<Artist> artists;
        
        try {
            // ЗАГРУЖАЕМ ДАННЫЕ ИЗ БАЗЫ ДАННЫХ
            artists = artistDao.findAll();
            
            // Передаём список в JSP-страницу
            request.setAttribute("artists", artists);
            
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка загрузки данных: " + e.getMessage());
            artists = new java.util.ArrayList<>();
        }
        
        // Перенаправляем на страницу artist.jsp
        request.getRequestDispatcher("/views/artist.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Получаем данные из формы
        String fullName = request.getParameter("fullName");
        String birthDate = request.getParameter("birthDate");
        String country = request.getParameter("country");
        String style = request.getParameter("style");
        
        // Создаём объект художника
        Artist newArtist = new Artist(fullName, birthDate, country, style);
        
        // Вставляем в базу данных
        ArtistDbDAO dao = new ArtistDbDAO();
        try {
            Long newId = dao.insert(newArtist);
            System.out.println("✅ Добавлен художник с ID: " + newId);
        } catch (DAOException e) {
            System.err.println("❌ Ошибка добавления: " + e.getMessage());
            e.printStackTrace();
            request.setAttribute("error", "Не удалось добавить художника: " + e.getMessage());
        }
        
        // Перенаправляем на GET для обновления списка
        doGet(request, response);
    }
}