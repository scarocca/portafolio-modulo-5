<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Crear Producto - Admin</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<div class="container mt-5">
		<div class="row justify-content-center">
			<div class="col-md-6">
				<div class="card shadow">
					<div class="card-header bg-primary text-white">
						<h4 class="mb-0">Nuevo Producto</h4>
					</div>
					<div class="card-body">

						<%-- Mostrar errores si existen --%>
						<c:if test="${not empty error}">
							<div class="alert alert-danger">${error}</div>
						</c:if>

						<%-- En el action, decidimos la accion segun si existe ID --%>
						<form action="${pageContext.request.contextPath}/admin/products"
							method="POST">

							<%-- Campo oculto para la accion --%>
							<input type="hidden" name="accion"
								value="${not empty producto ? 'actualizar' : 'insertar'}">

							<%-- Si es edicion, mandamos el ID oculto --%>
							<c:if test="${not empty producto}">
								<input type="hidden" name="id" value="${producto.id}">
							</c:if>

							<div class="mb-3">
								<label>Nombre:</label> <input type="text" name="nombre"
									class="form-control" value="${producto.nombre}" required>
							</div>

							<div class="mb-3">
								<label>Precio:</label> <input type="number" step="0.01"
									name="precio" class="form-control" value="${producto.precio}"
									required>
							</div>

							<%-- Repetir el atributo 'value' para el resto de campos --%>

							<button type="submit" class="btn btn-primary">${not empty producto ? 'Actualizar Cambios' : 'Guardar Nuevo'}
							</button>
						</form>

					</div>
				</div>
			</div>
		</div>
	</div>

</body>
</html>