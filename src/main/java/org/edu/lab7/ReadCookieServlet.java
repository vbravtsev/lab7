package org.edu.lab7;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/**
 * Сервлет для чтения Cookie.
 * Извлекает имя пользователя из Cookie и отображает приветственное сообщение.
 */
@WebServlet("/ReadCookieServlet")
public class ReadCookieServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        Cookie[] cookies = request.getCookies();
        String name = "неизвестно";

        if (cookies != null) {
            for (Cookie c : cookies) {
                if (c.getName().equals("username")) {
                    name = URLDecoder.decode(c.getValue(), StandardCharsets.UTF_8);
                    break;
                }
            }
        }

        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>");
        out.println("<h2>Привет, " + name + "!</h2>");
        out.println("</body></html>");
    }
}