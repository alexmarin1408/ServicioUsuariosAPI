package servlet;

import data.UsuariosDB;
import model.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

// Servlet que permite registrar usuarios
@WebServlet("/registro")
public class RegistroServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");

        response.setContentType("text/html;charset=UTF-8");

        // Validación de campos
        if (usuario == null || usuario.isEmpty() ||
            password == null || password.isEmpty()) {

            response.getWriter().println("Error: Campos obligatorios");
            return;
        }

        // Guardar usuario
        Usuario nuevo = new Usuario(usuario, password);
        UsuariosDB.listaUsuarios.add(nuevo);

        response.getWriter().println("Registro exitoso");
    }
}