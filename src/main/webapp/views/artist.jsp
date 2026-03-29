<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="domain.Artist" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>

<%
    // Создаём тестовые данные
    List<Artist> artists = new ArrayList<>();
    artists.add(new Artist(1L, "Винсент ван Гог", "1853-03-30", "Нидерланды", "Постимпрессионизм"));
    artists.add(new Artist(2L, "Пабло Пикассо", "1881-10-25", "Испания", "Кубизм"));
    artists.add(new Artist(3L, "Клод Моне", "1840-11-14", "Франция", "Импрессионизм"));
    artists.add(new Artist(4L, "Сальвадор Дали", "1904-05-11", "Испания", "Сюрреализм"));
    
    pageContext.setAttribute("artists", artists);
%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Художники</title>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="/views/header.jsp" />
    
    <div class="container-fluid">
        <div class="row justify-content-start">
            <div class="col-8 border bg-light px-4">
                <h3>🎨 Список художников</h3>
                <table class="table table-striped">
                    <thead class="table-primary">
                        <tr>
                            <th scope="col">Код</th>
                            <th scope="col">ФИО</th>
                            <th scope="col">Дата рождения</th>
                            <th scope="col">Страна</th>
                            <th scope="col">Стиль</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                        for (Artist artist : artists) {
                        %>
                            <tr>
                                <td><%= artist.getId() %></td>
                                <td><%= artist.getFullName() %></td>
                                <td><%= artist.getBirthDate() %></td>
                                <td><%= artist.getCountry() %></td>
                                <td><%= artist.getStyle() %></td>
                                <td width="20">
                                    <a href="#" class="btn btn-outline-primary btn-sm">✏️</a>
                                </td>
                                <td width="20">
                                    <a href="#" class="btn btn-outline-danger btn-sm">🗑️</a>
                                </td>
                            </tr>
                        <%
                        }
                        %>
                    </tbody>
                </table>
            </div>
            
            <!-- Форма -->
            <div class="col-4 border px-4">
                <form method="POST" action="">
                    <h3>➕ Новый художник</h3>
                    <div class="mb-3">
                        <label for="fullName" class="form-label">ФИО</label>
                        <input type="text" name="fullName" class="form-control" id="fullName" required />
                    </div>
                    <div class="mb-3">
                        <label for="birthDate" class="form-label">Дата рождения</label>
                        <input type="date" name="birthDate" class="form-control" id="birthDate" />
                    </div>
                    <div class="mb-3">
                        <label for="country" class="form-label">Страна</label>
                        <input type="text" name="country" class="form-control" id="country" />
                    </div>
                    <div class="mb-3">
                        <label for="style" class="form-label">Стиль</label>
                        <select name="style" class="form-select" id="style">
                            <option value="">Выберите стиль</option>
                            <option value="Импрессионизм">Импрессионизм</option>
                            <option value="Постимпрессионизм">Постимпрессионизм</option>
                            <option value="Кубизм">Кубизм</option>
                            <option value="Сюрреализм">Сюрреализм</option>
                        </select>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Добавить</button>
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