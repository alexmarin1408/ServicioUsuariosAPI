package servlet;

import data.UsuariosDB;
import model.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Servlet que valida login
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        response.setContentType("text/html;charset=UTF-8");

        boolean encontrado = false;

        // Buscar usuario
        for (Usuario u : UsuariosDB.listaUsuarios) {
            if (u.getUsuario().equals(usuario) &&
                u.getPassword().equals(password)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            response.getWriter().println("Autenticación satisfactoria");
        } else {
            response.getWriter().println("Error en autenticación");
        }
    }
}