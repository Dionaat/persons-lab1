<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="domain.Artist" %>
<%@ page import="domain.Painting" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>

<%
    // Создаём тестовые данные: художники
    Artist a1 = new Artist(1L, "Винсент ван Гог", "1853-03-30", "Нидерланды", "Постимпрессионизм");
    Artist a2 = new Artist(2L, "Пабло Пикассо", "1881-10-25", "Испания", "Кубизм");
    Artist a3 = new Artist(3L, "Клод Моне", "1840-11-14", "Франция", "Импрессионизм");
    
    // Создаём тестовые данные: картины
    List<Painting> paintings = new ArrayList<>();
    paintings.add(new Painting(1L, "Звёздная ночь", 1889, "Масло, холст", "Пейзаж", "73.7 × 92.1 см", a1.getId(), a1));
    paintings.add(new Painting(2L, "Герника", 1937, "Масло, холст", "Исторический", "349 × 776 см", a2.getId(), a2));
    paintings.add(new Painting(3L, "Кувшинки", 1916, "Масло, холст", "Пейзаж", "200 × 200 см", a3.getId(), a3));
    paintings.add(new Painting(4L, "Постоянство памяти", 1931, "Масло, холст", "Сюрреализм", "24 × 33 см", null, null));
    
    List<Artist> artists = new ArrayList<>();
    artists.add(a1);
    artists.add(a2);
    artists.add(a3);
    
    pageContext.setAttribute("paintings", paintings);
    pageContext.setAttribute("artists", artists);
%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <title>Картины</title>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="/views/header.jsp" />
    
    <div class="container-fluid">
        <div class="row justify-content-start">
            
            <!-- Таблица картин -->
            <div class="col-8 border bg-light px-4">
                <h3>🖼️ Список картин</h3>
                <table class="table table-striped">
                    <thead class="table-info">
                        <tr>
                            <th scope="col">Код</th>
                            <th scope="col">Название</th>
                            <th scope="col">Год</th>
                            <th scope="col">Техника</th>
                            <th scope="col">Жанр</th>
                            <th scope="col">Размер</th>
                            <th scope="col">Художник</th>
                            <th scope="col">Редактировать</th>
                            <th scope="col">Удалить</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                        for (Painting painting : paintings) {
                        %>
                            <tr>
                                <td><%= painting.getId() %></td>
                                <td><%= painting.getTitle() %></td>
                                <td><%= painting.getYear() %></td>
                                <td><%= painting.getTechnique() %></td>
                                <td><%= painting.getGenre() %></td>
                                <td><%= painting.getSize() %></td>
                                <td><%= painting.getArtistName() %></td>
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
            
            <!-- Форма добавления картины -->
            <div class="col-4 border px-4">
                <form method="POST" action="">
                    <h3>➕ Новая картина</h3>
                    
                    <div class="mb-3">
                        <label for="title" class="form-label">Название</label>
                        <input type="text" name="title" class="form-control" id="title" required />
                    </div>
                    
                    <div class="mb-3">
                        <label for="year" class="form-label">Год создания</label>
                        <input type="number" name="year" class="form-control" id="year" min="1000" max="2025" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="technique" class="form-label">Техника</label>
                        <select name="technique" class="form-select" id="technique">
                            <option value="">Выберите технику</option>
                            <option value="Масло, холст">Масло, холст</option>
                            <option value="Акварель, бумага">Акварель, бумага</option>
                            <option value="Графика, бумага">Графика, бумага</option>
                            <option value="Смешанная техника">Смешанная техника</option>
                            <option value="Цифровая">Цифровая</option>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label for="genre" class="form-label">Жанр</label>
                        <select name="genre" class="form-select" id="genre">
                            <option value="">Выберите жанр</option>
                            <option value="Пейзаж">Пейзаж</option>
                            <option value="Портрет">Портрет</option>
                            <option value="Натюрморт">Натюрморт</option>
                            <option value="Исторический">Исторический</option>
                            <option value="Абстракция">Абстракция</option>
                            <option value="Сюрреализм">Сюрреализм</option>
                        </select>
                    </div>
                    
                    <div class="mb-3">
                        <label for="size" class="form-label">Размер</label>
                        <input type="text" name="size" class="form-control" id="size" placeholder="например: 100x80 см" />
                    </div>
                    
                    <div class="mb-3">
                        <label for="artistId" class="form-label">Художник</label>
                        <select name="artistId" class="form-select" id="artistId">
                            <option value="">Выберите художника</option>
                            <%
                            for (Artist artist : artists) {
                            %>
                                <option value="<%= artist.getId() %>"><%= artist.getFullName() %></option>
                            <%
                            }
                            %>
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