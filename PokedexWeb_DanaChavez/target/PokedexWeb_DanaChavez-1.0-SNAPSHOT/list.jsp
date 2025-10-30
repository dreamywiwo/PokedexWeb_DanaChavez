<%-- 
    Document   : list
    Created on : Oct 30, 2025, 12:01:15 PM
    Author     : Dana Chavez
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="styles/styles.css">
        <title>Lista Pokedex</title>     
    </head>
    <body>
    <nav class="navbar">
      <div class="container">
        <a class="navbar-brand" href="#">Pokedex</a>
        <ul class="nav-menu">
          <li><a href="index.jsp">Agregar</a></li>
          <li><a href="list.jsp" class="active">Ver Pokemons</a></li>
        </ul>
      </div>
    </nav>
    
    <main class="container">
      <div class="header">
        <h2>Pokémons registrados</h2>
        <a class="btn btn-success" href="index.jsp">+ Agregar nuevo</a>
      </div>
      
      <c:choose>
        <c:when test="${empty applicationScope.pokemonList}">
          <div class="alert alert-info">
            <strong>¡No hay Pokémons aún!</strong> Agrega tu primer Pokémon usando el formulario.
          </div>
        </c:when>
        <c:otherwise>
          <div class="pokemon-grid">
            <c:forEach var="p" items="${applicationScope.pokemonList}">
              <div class="pokemon-card">
                <c:choose>
                  <c:when test="${not empty p.imageUrl}">
                    <div class="pokemon-image" style="background-image: url('${p.imageUrl}');"></div>
                  </c:when>
                  <c:otherwise>
                    <div class="pokemon-image placeholder">
                      <span>Sin imagen</span>
                    </div>
                  </c:otherwise>
                </c:choose>
                <div class="pokemon-info">
                  <div class="pokemon-number">#<c:out value="${p.number}"/></div>
                  <div class="pokemon-name"><c:out value="${p.name}"/></div>
                  <div class="pokemon-type">Tipo: <c:out value="${p.type}"/></div>
                </div>
              </div>
            </c:forEach>
          </div>
        </c:otherwise>
      </c:choose>
    </main>
    </body>
</html>