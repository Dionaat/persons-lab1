<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="css/bootstrap.min.css">
    <script src="js/jquery-3.6.4.js"></script>
    <script defer src="js/bootstrap.bundle.min.js"></script>
    <title>Галерея искусств</title>
</head>
<body>
<div class="container-fluid">
    <!-- Подключение шапки -->
    <jsp:include page="/views/header.jsp" />
    
    <div class="container">
        <br><br><br>
        <div class="list-group text-center py-3 px-3">
            <h2>Функции системы</h2>
            <ul class="list-group list-group-flush">
                <li class="list-group-item list-group-item-primary">
                    <a href="#" class="text-decoration-none text-dark">🎨 Художники</a>
                </li>
                <li class="list-group-item list-group-item-info">
                    <a href="#" class="text-decoration-none text-dark">🖼️ Картины</a>
                </li>
            </ul>
        </div>
        <br><br>
    </div>
    
    <!-- Подключение подвала -->
    <jsp:include page="/views/footer.jsp" />
</div>

<!-- Подключение скриптов -->
<script src="js/jquery-3.6.4.js"></script>
<script defer src="js/bootstrap.bundle.min.js"></script>
</body>
</html>