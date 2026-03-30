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

@WebServlet("/editpainting")
public class EditPaintingServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    public EditPaintingServlet() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Получаем ID картины из параметра
        String strId = request.getParameter("id");
        Long id = (strId != null) ? Long.parseLong(strId) : null;
        
        // Загружаем картину из БД
        PaintingDbDAO paintingDao = new PaintingDbDAO();
        ArtistDbDAO artistDao = new ArtistDbDAO();
        
        Painting editPainting = null;
        List<Artist> artists = null;
        
        try {
            if (id != null) {
                editPainting = paintingDao.findById(id);
            }
            // Загружаем список всех художников для select
            artists = artistDao.findAll();
        } catch (DAOException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ошибка загрузки: " + e.getMessage());
        }
        
        // Передаём данные в JSP
        request.setAttribute("paintingEdit", editPainting);
        request.setAttribute("artists", artists);
        request.getRequestDispatcher("/views/editpainting.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html; charset=UTF-8");
        
        // Получаем данные из формы
        String strId = request.getParameter("id");
        Long id = (strId != null) ? Long.parseLong(strId) : null;
        
        String title = request.getParameter("title");
        String yearStr = request.getParameter("year");
        String technique = request.getParameter("technique");
        String genre = request.getParameter("genre");
        String size = request.getParameter("size");
        String artistIdStr = request.getParameter("artistId");
        
        // Конвертируем числовые поля
        Integer year = (yearStr != null && !yearStr.isEmpty()) ? Integer.parseInt(yearStr) : null;
        Long artistId = (artistIdStr != null && !artistIdStr.isEmpty()) ? Long.parseLong(artistIdStr) : null;
        
        // Создаём объект с обновлёнными данными
        Painting updatedPainting = new Painting(id, title, year, technique, genre, size, artistId, null);
        
        // Обновляем в БД
        PaintingDbDAO dao = new PaintingDbDAO();
        try {
            dao.update(updatedPainting);
            System.out.println("✅ Картина обновлена: " + title);
        } catch (DAOException e) {
            System.err.println("❌ Ошибка обновления: " + e.getMessage());
            e.printStackTrace();
        }
        
        // Перенаправляем на список картин
        response.sendRedirect(request.getContextPath() + "/paintings");
    }
}