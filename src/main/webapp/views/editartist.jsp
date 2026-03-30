<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="domain.Artist" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Редактирование художника</title>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="/views/header.jsp" />
    
    <div class="container mt-4">
        <div class="row">
            <!-- Список художников (только для справки) -->
            <div class="col-6 border bg-light px-4">
                <h4>🎨 Список художников</h4>
                <table class="table table-sm">
                    <thead>
                        <tr><th>ID</th><th>ФИО</th><th>Стиль</th></tr>
                    </thead>
                    <tbody>
                        <%
                        dao.ArtistDbDAO dao = new dao.ArtistDbDAO();
                        try {
                            for (Artist a : dao.findAll()) {
                        %>
                            <tr>
                                <td><%= a.getId() %></td>
                                <td><%= a.getFullName() %></td>
                                <td><%= a.getStyle() %></td>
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
                <h4>✏️ Редактировать художника</h4>
                <form method="POST" action="<%= request.getContextPath() %>/editartist">
                    
                    <input type="hidden" name="id" value="<%= ((Artist)request.getAttribute("artistEdit")).getId() %>" />
                    
                    <div class="mb-3">
                        <label class="form-label">ID (только чтение)</label>
                        <input type="text" class="form-control" readonly 
                               value="<%= ((Artist)request.getAttribute("artistEdit")).getId() %>" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="fullName" class="form-label">ФИО</label>
                        <input type="text" name="fullName" class="form-control" id="fullName" 
                               value="<%= ((Artist)request.getAttribute("artistEdit")).getFullName() %>" required />
                    </div>
                    
                    <div class="mb-3">
                        <label for="birthDate" class="form-label">Дата рождения</label>
                        <input type="date" name="birthDate" class="form-control" id="birthDate"
                               value="<%= ((Artist)request.getAttribute("artistEdit")).getBirthDate() %>" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="country" class="form-label">Страна</label>
                        <input type="text" name="country" class="form-control" id="country"
                               value="<%= ((Artist)request.getAttribute("artistEdit")).getCountry() %>" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="style" class="form-label">Стиль</label>
                        <select name="style" class="form-select" id="style">
                            <option value="">Выберите стиль</option>
                            <option value="Импрессионизм" <%= "Импрессионизм".equals(((Artist)request.getAttribute("artistEdit")).getStyle()) ? "selected" : "" %>>Импрессионизм</option>
                            <option value="Постимпрессионизм" <%= "Постимпрессионизм".equals(((Artist)request.getAttribute("artistEdit")).getStyle()) ? "selected" : "" %>>Постимпрессионизм</option>
                            <option value="Кубизм" <%= "Кубизм".equals(((Artist)request.getAttribute("artistEdit")).getStyle()) ? "selected" : "" %>>Кубизм</option>
                            <option value="Сюрреализм" <%= "Сюрреализм".equals(((Artist)request.getAttribute("artistEdit")).getStyle()) ? "selected" : "" %>>Сюрреализм</option>
                            <option value="Реализм" <%= "Реализм".equals(((Artist)request.getAttribute("artistEdit")).getStyle()) ? "selected" : "" %>>Реализм</option>
                        </select>
                    </div>
                    
                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-primary">💾 Сохранить</button>
                        <a href="<%= request.getContextPath() %>/artists" class="btn btn-secondary">❌ Отмена</a>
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