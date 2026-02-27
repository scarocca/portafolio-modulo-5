<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sistema de Gestión - Mi Tienda</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .hero-section {
            background: linear-gradient(135deg, #1e3c72 0%, #2a5298 100%);
            color: white;
            padding: 100px 0;
        }
    </style>
</head>
<body>

    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
        <div class="container">
            <a class="navbar-brand" href="#">Tienda Modulo 5</a>
        </div>
    </nav>

    <header class="hero-section text-center">
        <div class="container">
            <h1 class="display-3 fw-bold">Bienvenido al Panel de Control</h1>
            <p class="lead">Gestión de inventario y productos de forma eficiente.</p>
            <hr class="my-4 border-light">
            <div class="d-grid gap-2 d-sm-flex justify-content-sm-center">
                <a href="${pageContext.request.contextPath}/admin/products" class="btn btn-warning btn-lg px-4 gap-3">
                    Gestionar Productos
                </a>
            </div>
        </div>
    </header>

    <main class="container my-5">
        <div class="row g-4 py-5 row-cols-1 row-cols-lg-3">
            <div class="feature col text-center">
                <div class="feature-icon d-inline-flex align-items-center justify-content-center fs-2 mb-3">
                    📦
                </div>
                <h3 class="fs-2 text-body-emphasis">Productos</h3>
                <p>Visualiza, edita y elimina productos de la base de datos PostgreSQL.</p>
            </div>
            <div class="feature col text-center">
                <div class="feature-icon d-inline-flex align-items-center justify-content-center fs-2 mb-3">
                    📊
                </div>
                <h3 class="fs-2 text-body-emphasis">Inventario</h3>
                <p>Control de stock en tiempo real integrado con tu lógica de negocio.</p>
            </div>
            <div class="feature col text-center">
                <div class="feature-icon d-inline-flex align-items-center justify-content-center fs-2 mb-3">
                    🛡️
                </div>
                <h3 class="fs-2 text-body-emphasis">Seguridad</h3>
                <p>Arquitectura modular siguiendo las mejores prácticas de Jakarta EE.</p>
            </div>
        </div>
    </main>

    <footer class="py-3 my-4 border-top text-center text-muted">
        &copy; 2026 Sistema de Gestión Tienda - Proyecto Educativo
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>