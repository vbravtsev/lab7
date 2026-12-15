package org.edu.lab7;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * Сервлет для работы с Cookie.
 * Обрабатывает POST-запросы для сохранения имени пользователя в Cookie
 * и GET-запросы для перенаправления на главную страницу.
 */
@WebServlet("/CookieServlet")
public class CookieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.sendRedirect(request.getContextPath() + "/");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String name = request.getParameter("username");
        String encodedName = URLEncoder.encode(name, StandardCharsets.UTF_8);

        Cookie cookie = new Cookie("username", encodedName);
        cookie.setMaxAge(60 * 60); // 1 час
        response.addCookie(cookie);

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>");
        out.println("<h3>Имя сохранено в Cookie!</h3>");
        out.println("<a href='ReadCookieServlet'>Перейти к чтению Cookie</a>");
        out.println("</body></html>");
    }
}