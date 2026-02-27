package com.tienda.controller;

import com.tienda.dao.ProductoDAO;
import com.tienda.model.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/products")
public class ProductoServlet extends HttpServlet {
    
    // COMENTADO: Evitamos que intente conectar a la DB al iniciar
    // private ProductoDAO productoDAO = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        System.out.println("DEBUG: Entrando al doGet de ProductoServlet");

        // COMENTADO: Lógica de base de datos
        /*
        String busqueda = request.getParameter("txtBuscar");
        if (busqueda == null) busqueda = "";
        String catParam = request.getParameter("idCategoria");
        int idCategoria = (catParam != null) ? Integer.parseInt(catParam) : 0;
        List<Producto> lista = productoDAO.listar(busqueda, idCategoria);
        request.setAttribute("productos", lista);
        */

        // 4. Despachar solo a la vista (Prueba de ruta)
        request.getRequestDispatcher("/admin/lista.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Simplificamos el POST para que no haga nada más que redirigir en la prueba
        response.sendRedirect(request.getContextPath() + "/admin/products");
    }

    private void enviarError(HttpServletRequest request, HttpServletResponse response, String msj) 
            throws ServletException, IOException {
        request.setAttribute("error", msj);
        request.getRequestDispatcher("/admin/formulario.jsp").forward(request, response);
    }
}