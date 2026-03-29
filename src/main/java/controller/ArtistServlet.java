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
        doGet(request, response);
    }
}