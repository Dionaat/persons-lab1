package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import domain.Painting;
import domain.Artist;
import exception.DAOException;
import dao.PaintingDbDAO;
import dao.ArtistDbDAO;

@WebServlet("/paintings")
public class PaintingServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    public PaintingServlet() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Создаём DAO для работы с картинами и художниками
        PaintingDbDAO paintingDao = new PaintingDbDAO();
        ArtistDbDAO artistDao = new ArtistDbDAO();
        
        List<Painting> paintings;
        List<Artist> artists;
        
        try {
            // ЗАГРУЖАЕМ ДАННЫЕ ИЗ БАЗЫ ДАННЫХ
            paintings = paintingDao.findAll();
            artists = artistDao.findAll();
            
            // Связываем картины с художниками
            for (Painting painting : paintings) {
                if (painting.getArtistId() != null) {
                    // Находим художника по ID и добавляем в картину
                    Artist artist = artistDao.findById(painting.getArtistId());
                    painting.setArtist(artist);
                }
            }
            
            // Передаём данные в JSP-страницу
            request.setAttribute("paintings", paintings);
            request.setAttribute("artists", artists);
            
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка загрузки данных: " + e.getMessage());
            paintings = new java.util.ArrayList<>();
            artists = new java.util.ArrayList<>();
        }
        
        // Перенаправляем на страницу painting.jsp
        request.getRequestDispatcher("/views/painting.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}