<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Panel de Administración</title>
    </head>
<body class="container">
    <h1>Gestión de Catálogo</h1>
    
    <form action="products" method="GET" class="mb-3">
        <input type="text" name="txtBuscar" placeholder="Buscar por nombre...">
        <button type="submit">Buscar</button>
    </form>

    <table class="table">
        <thead>
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Precio</th>
                <th>Stock</th>
                <th>Acciones</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach items="${productos}" var="p">
                <tr>
                    <td>${p.id}</td>
                    <td>${p.nombre}</td>
                    <td>$${p.precio}</td>
                    <td>${p.stock}</td>
                    <td>
                        <a href="products/edit?id=${p.id}">Editar</a>
                        <button onclick="confirmarEliminar(${p.id})">Eliminar</button>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>