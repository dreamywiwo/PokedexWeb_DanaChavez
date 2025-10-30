/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Pokemon;

/**
 *
 * @author Dana Chavez
 */
@WebServlet(name = "Registro", urlPatterns = {"/list"})
public class Registro extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet Registro</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet Registro at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String numberStr = request.getParameter("number");
        String type = request.getParameter("type");
        String imageUrl = request.getParameter("imageUrl");

        if (name != null) name = name.trim();
        if (numberStr != null) numberStr = numberStr.trim();
        if (type != null) type = type.trim();
        if (imageUrl != null) imageUrl = imageUrl.trim();

        // Validaciones 
        if (name == null || name.isEmpty() || name.length() > 100) {
            request.setAttribute("error", "Nombre inválido. Debe tener entre 1 y 100 caracteres.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        int number;
        try {
            number = Integer.parseInt(numberStr);
            if (number <= 0) {
                request.setAttribute("error", "El número debe ser mayor que 0.");
                request.getRequestDispatcher("/index.jsp").forward(request, response);
                return;
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "El número debe ser un entero válido.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        if (type == null || type.isEmpty() || type.length() > 100) {
            request.setAttribute("error", "Tipo inválido. Debe tener entre 1 y 100 caracteres.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        if (imageUrl != null && !imageUrl.isEmpty()) {
            try {
                java.net.URL u = new java.net.URL(imageUrl);
                String protocol = u.getProtocol();
                if (!("http".equalsIgnoreCase(protocol) || "https".equalsIgnoreCase(protocol))) {
                    request.setAttribute("error", "La URL debe usar http o https.");
                    request.getRequestDispatcher("/index.jsp").forward(request, response);
                    return;
                }
            } catch (Exception e) {
                request.setAttribute("error", "La URL de imagen no es válida.");
                request.getRequestDispatcher("/index.jsp").forward(request, response);
                return;
            }
        }

        // Creacion
        Pokemon p = new Pokemon(name, number, type, imageUrl);

        List<Pokemon> pokes = (List<Pokemon>) getServletContext().getAttribute("pokemonList");
        if (pokes == null) {
            pokes = new ArrayList<>();
            getServletContext().setAttribute("pokemonList", pokes);
        }

        pokes.add(p);
        response.sendRedirect(request.getContextPath() + "/list.jsp");
    }
    
    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
