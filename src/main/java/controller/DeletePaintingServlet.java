package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import exception.DAOException;
import dao.PaintingDbDAO;

@WebServlet("/deletepainting")
public class DeletePaintingServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    public DeletePaintingServlet() {
        super();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Получаем ID картины из параметра
        String strId = request.getParameter("id");
        Long id = (strId != null) ? Long.parseLong(strId) : null;
        
        if (id != null) {
            PaintingDbDAO dao = new PaintingDbDAO();
            try {
                dao.delete(id);
                System.out.println("✅ Картина удалена, ID: " + id);
            } catch (DAOException e) {
                System.err.println("❌ Ошибка удаления: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
        // Перенаправляем на список картин
        response.sendRedirect(request.getContextPath() + "/paintings");
    }
}