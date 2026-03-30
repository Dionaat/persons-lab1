package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import exception.DAOException;
import dao.ArtistDbDAO;

@WebServlet("/deleteartist")
public class DeleteArtistServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    public DeleteArtistServlet() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Получаем ID художника из параметра
        String strId = request.getParameter("id");
        Long id = (strId != null) ? Long.parseLong(strId) : null;
        
        if (id != null) {
            ArtistDbDAO dao = new ArtistDbDAO();
            try {
                dao.delete(id);
                System.out.println("✅ Художник удалён, ID: " + id);
            } catch (DAOException e) {
                System.err.println("❌ Ошибка удаления: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        // Перенаправляем на список
        response.sendRedirect(request.getContextPath() + "/artists");
    }
}