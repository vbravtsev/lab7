<%--
    Главная страница приложения для работы с Cookie.
    Содержит форму для ввода имени пользователя, которое будет сохранено в Cookie.
--%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Cookie Example</title>
</head>
<body>
    <h2>Введите имя:</h2>
    <form action="CookieServlet" method="post">
        <input type="text" name="username" required>
        <input type="submit" value="Сохранить">
    </form>
</body>
</html>