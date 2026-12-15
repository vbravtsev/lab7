package org.edu.lab7;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

/**
 * Сервлет для работы с сессиями.
 * Подсчитывает количество обращений к странице в рамках одной сессии пользователя.
 */
@WebServlet("/SessionServlet")
public class SessionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession();
        Integer counter = (Integer) session.getAttribute("counter");

        if (counter == null) {
            counter = 1;
        } else {
            counter++;
        }

        session.setAttribute("counter", counter);

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html><html><head><meta charset='UTF-8'></head><body>");
        out.println("<h3>Количество обращений к странице: " + counter + "</h3>");
        out.println("</body></html>");
    }
}