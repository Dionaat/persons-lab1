<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="domain.Painting" %>
<%@ page import="domain.Artist" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Редактирование картины</title>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="/views/header.jsp" />
    
    <div class="container mt-4">
        <div class="row">
            <!-- Список картин (для справки) -->
            <div class="col-6 border bg-light px-4">
                <h4>🖼️ Список картин</h4>
                <table class="table table-sm">
                    <thead>
                        <tr><th>ID</th><th>Название</th><th>Художник</th></tr>
                    </thead>
                    <tbody>
                        <%
                        dao.PaintingDbDAO pDao = new dao.PaintingDbDAO();
                        try {
                            for (Painting p : pDao.findAll()) {
                        %>
                            <tr>
                                <td><%= p.getId() %></td>
                                <td><%= p.getTitle() %></td>
                                <td><%= p.getArtistName() %></td>
                            </tr>
                        <%
                            }
                        } catch (exception.DAOException e) {
                            e.printStackTrace();
                        }
                        %>
                    </tbody>
                </table>
            </div>
            
            <!-- Форма редактирования -->
            <div class="col-6 border px-4">
                <h4>✏️ Редактировать картину</h4>
                <form method="POST" action="<%= request.getContextPath() %>/editpainting">
                    
                    <% 
                    Painting painting = (Painting)request.getAttribute("paintingEdit");
                    if (painting == null) {
                        out.println("<p class='text-danger'>Ошибка: картина не найдена!</p>");
                        return;
                    }
                    %>
                    
                    <input type="hidden" name="id" value="<%= painting.getId() %>" />
                    
                    <div class="mb-3">
                        <label class="form-label">ID (только чтение)</label>
                        <input type="text" class="form-control" readonly value="<%= painting.getId() %>" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="title" class="form-label">Название</label>
                        <input type="text" name="title" class="form-control" id="title" 
                               value="<%= painting.getTitle() %>" required />
                    </div>
                    
                    <div class="mb-3">
                        <label for="year" class="form-label">Год создания</label>
                        <input type="number" name="year" class="form-control" id="year" 
                               value="<%= painting.getYear() != null ? painting.getYear() : "" %>" 
                               min="1000" max="2025" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="technique" class="form-label">Техника</label>
                        <select name="technique" class="form-select" id="technique">
                            <option value="">Выберите технику</option>
                            <option value="Масло, холст" <%= "Масло, холст".equals(painting.getTechnique()) ? "selected" : "" %>>Масло, холст</option>
                            <option value="Акварель, бумага" <%= "Акварель, бумага".equals(painting.getTechnique()) ? "selected" : "" %>>Акварель, бумага</option>
                            <option value="Графика, бумага" <%= "Графика, бумага".equals(painting.getTechnique()) ? "selected" : "" %>>Графика, бумага</option>
                            <option value="Смешанная техника" <%= "Смешанная техника".equals(painting.getTechnique()) ? "selected" : "" %>>Смешанная техника</option>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label for="genre" class="form-label">Жанр</label>
                        <select name="genre" class="form-select" id="genre">
                            <option value="">Выберите жанр</option>
                            <option value="Пейзаж" <%= "Пейзаж".equals(painting.getGenre()) ? "selected" : "" %>>Пейзаж</option>
                            <option value="Портрет" <%= "Портрет".equals(painting.getGenre()) ? "selected" : "" %>>Портрет</option>
                            <option value="Натюрморт" <%= "Натюрморт".equals(painting.getGenre()) ? "selected" : "" %>>Натюрморт</option>
                            <option value="Исторический" <%= "Исторический".equals(painting.getGenre()) ? "selected" : "" %>>Исторический</option>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label for="size" class="form-label">Размер</label>
                        <input type="text" name="size" class="form-control" id="size" 
                               value="<%= painting.getSize() %>" placeholder="например: 100x80 см" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="artistId" class="form-label">Художник</label>
                        <select name="artistId" class="form-select" id="artistId">
                            <option value="">Выберите художника</option>
                            <%
                            List<Artist> artists = (List<Artist>)request.getAttribute("artists");
                            if (artists != null) {
                                for (Artist artist : artists) {
                                    String selected = artist.getId().equals(painting.getArtistId()) ? "selected" : "";
                            %>
                                <option value="<%= artist.getId() %>" <%= selected %>><%= artist.getFullName() %></option>
                            <%
                                }
                            }
                            %>
                        </select>
                    </div>
                    
                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-primary">💾 Сохранить</button>
                        <a href="<%= request.getContextPath() %>/paintings" class="btn btn-secondary">❌ Отмена</a>
                    </div>
                </form>
            </div>
        </div>
    </div>
    
    <jsp:include page="/views/footer.jsp" />
</div>
<script src="js/jquery-3.6.4.js"></script>
<script defer src="js/bootstrap.bundle.min.js"></script>
</body>
</html>