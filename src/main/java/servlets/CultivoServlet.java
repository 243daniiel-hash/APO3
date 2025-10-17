package servlets;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
import Modelo.Cultivo;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.text.SimpleDateFormat;


@WebServlet(urlPatterns = {"/CultivoServlet"})
public class CultivoServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet CultivoServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CultivoServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    
    // Por ahora, vamos a mostrar una página que no sea traducida y que tenga un mensaje sobre los cultivos.
    response.setContentType("text/html;charset=UTF-8");
    try (PrintWriter out = response.getWriter()) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='es'>"); // Indicamos que el idioma es español para evitar traducciones
        out.println("<head>");
        out.println("<title>Lista de Cultivos</title>");
        out.println("<meta name='google' content='notranslate'>"); // Evita la traducción automática
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>🌿 Cultivos Registrados</h1>");
        out.println("<p>Aquí se mostrarán todos los cultivos registrados.</p>");
        out.println("<p>Por el momento, no hay cultivos para mostrar.</p>");
        out.println("<a href='registroCultivo.jsp'>Registrar un nuevo cultivo</a>");
        out.println("</body>");
        out.println("</html>");
    }
}
        
    

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    // 1. Obtener la 'action' del formulario
    String action = request.getParameter("action");

    if (action == null) {
        response.sendRedirect("error.jsp");
        return;
    }

    switch (action) {
        case "registrar":
            registrarCultivo(request, response);
            break;
        case "editar":
            editarCultivo(request, response);
            break;
        case "eliminar":
            eliminarCultivo(request, response);
            break;
        default:
            response.sendRedirect("error.jsp");
            break;
    }
}

    // Método para registrar cultivo
    private void registrarCultivo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1. Recuperar los datos del formulario
            String fechaStr = request.getParameter("fechaSiembra");
            String nombrePlanta = request.getParameter("nombrePlanta");
            String tipoCultivo = request.getParameter("tipoCultivo");
            String zona = request.getParameter("zona");
            String municipio = request.getParameter("municipio");
            String nombreCliente = request.getParameter("nombreCliente");
            String direccionCliente = request.getParameter("direccionCliente");

            // Manejo de checkbox
            boolean tieneMembresia = request.getParameter("tieneMembresia") != null;

            // 2. Validar datos obligatorios
            if (fechaStr == null || fechaStr.isEmpty()
                    || nombrePlanta == null || nombrePlanta.isEmpty()) {

                response.sendRedirect("error.jsp?mensaje=Datos incompletos");
                return;
            }

            // 3. Conversión de fecha (String to Date)
            Date fechaSiembra = parseFecha(fechaStr);

            // 4. Crear el objeto Cultivo
            Cultivo nuevoCultivo = new Cultivo();
            nuevoCultivo.setFechaSiembra(fechaSiembra);
            nuevoCultivo.setNombrePlanta(nombrePlanta);
            nuevoCultivo.setTipoCultivo(tipoCultivo);
            nuevoCultivo.setZona(zona);
            nuevoCultivo.setMunicipio(municipio);
            nuevoCultivo.setNombreCliente(nombreCliente);
            nuevoCultivo.setDireccionCliente(direccionCliente);
            nuevoCultivo.setTieneMembresia(tieneMembresia);

            // 5. Aquí iría el guardado en BD (por implementar)
            // boolean exito = gestor.registrarCultivo(nuevoCultivo);
            // 6. Redirigir a página de éxito
            response.sendRedirect("registroExitoso.jsp");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp?mensaje=Error en el registro: " + e.getMessage());
        }
    }

    // Método para convertir String a Date
    private Date parseFecha(String fechaStr) {
        try {
            // Formato esperado: "yyyy-MM-dd" (formato HTML date input)
            SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
            return formato.parse(fechaStr);
        } catch (Exception e) {
            // Si falla, retorna fecha actual
            return new Date();
        }
    }

    // Métodos placeholder para editar y eliminar
    private void editarCultivo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lógica de edición aquí
        response.sendRedirect("edicionExitoso.jsp");
    }

    private void eliminarCultivo(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lógica de eliminación aquí
        response.sendRedirect("eliminacionExitoso.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestión de cultivos";
    }
}
