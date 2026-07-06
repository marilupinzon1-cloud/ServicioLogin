package com.login;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet encargado de validar el inicio de sesión del usuario.
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Configura el tipo de respuesta
        response.setContentType("text/html;charset=UTF-8");

        // Obtiene los datos enviados desde el formulario
        String usuario = request.getParameter("usuario");
        String clave = request.getParameter("clave");

        PrintWriter out = response.getWriter();

        // Valida el usuario y la contraseña
        if ("admin".equals(usuario) && "1234".equals(clave)) {

            out.println("<html><body>");
            out.println("<h2>Autenticación satisfactoria</h2>");
            out.println("<p>Bienvenido " + usuario + "</p>");
            out.println("<a href='index.jsp'>Volver</a>");
            out.println("</body></html>");

        } else {

            out.println("<html><body>");
            out.println("<h2>Error en la autenticación</h2>");
            out.println("<a href='index.jsp'>Intentar nuevamente</a>");
            out.println("</body></html>");

        }
    }
}