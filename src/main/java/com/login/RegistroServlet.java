package com.login;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet encargado del registro de usuarios.
 */
@WebServlet("/RegistroServlet")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtener los datos enviados desde el formulario
        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Mostrar mensaje de registro exitoso
        out.println("<html><body>");
        out.println("<h2>Usuario registrado correctamente</h2>");
        out.println("<p>Usuario: " + usuario + "</p>");
        out.println("<a href='index.jsp'>Ir al inicio de sesión</a>");
        out.println("</body></html>");
    }
}