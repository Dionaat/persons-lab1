package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import domain.Artist;
import exception.DAOException;
import dao.ArtistDbDAO;

@WebServlet("/editartist")
public class EditArtistServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    public EditArtistServlet() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Получаем ID художника из параметра
        String strId = request.getParameter("id");
        Long id = (strId != null) ? Long.parseLong(strId) : null;
        
        // Загружаем художника из БД
        ArtistDbDAO dao = new ArtistDbDAO();
        Artist editArtist = null;
        
        try {
            if (id != null) {
                editArtist = dao.findById(id);
            }
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка загрузки: " + e.getMessage());
        }
        
        // Передаём данные в JSP
        request.setAttribute("artistEdit", editArtist);
        request.getRequestDispatcher("/views/editartist.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Получаем данные из формы
        String strId = request.getParameter("id");
        Long id = (strId != null) ? Long.parseLong(strId) : null;
        
        String fullName = request.getParameter("fullName");
        String birthDate = request.getParameter("birthDate");
        String country = request.getParameter("country");
        String style = request.getParameter("style");
        
        // Создаём объект с обновлёнными данными
        Artist updatedArtist = new Artist(id, fullName, birthDate, country, style);
        
        // Обновляем в БД
        ArtistDbDAO dao = new ArtistDbDAO();
        try {
            dao.update(updatedArtist);
            System.out.println("✅ Художник обновлён: " + fullName);
        } catch (DAOException e) {
            System.err.println("❌ Ошибка обновления: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Перенаправляем на список
        response.sendRedirect(request.getContextPath() + "/artists");
    }
}