<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    
    <title>Error</title>
    <link rel="stylesheet" type="text/css" href="css/estilo.css">
</head>
<body>
    <div class="container">
        <h1>❌ Error</h1>
        <%
            String mensaje = request.getParameter("mensaje");
            if (mensaje != null) {
                out.println("<p>" + mensaje + "</p>");
            } else {
                out.println("<p>Ha ocurrido un error inesperado.</p>");
            }
        %>
        <a href="registroCultivo.jsp">Volver al registro</a>
    </div>
</body>
</html>
