<%-- 
    Document   : index
    Created on : Oct 30, 2025, 11:52:31 AM
    Author     : Dana Chavez
--%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="styles/styles.css">
        <title>Registro Pokemon</title>
    </head>
    <body>
        <nav class="navbar">
            <div class="container">
                <a class="navbar-brand" href="#">Pokedex</a>
                <ul class="nav-menu">
                    <li><a href="index.jsp" class="active">Agregar</a></li>
                    <li><a href="list.jsp">Ver Pokemons</a></li>
                </ul>
            </div>
        </nav>
        
        <main class="container">
            <div class="form-container">
                <div class="form-card">
                    <h2>Registrar Nuevo Pokémon</h2>
                    
                    <c:if test="${error != null}">
                        <div class="alert alert-danger">
                            <strong>Error:</strong> <c:out value="${error}"/>
                        </div>
                    </c:if>
                    
                    <form action="list" method="POST">
                        <div class="form-group">
                            <label for="name">Nombre del Pokémon</label>
                            <input name="name" type="text" id="name" 
                                   placeholder="Ej: Pikachu" required maxlength="100"/>
                        </div>
                        
                        <div class="form-group">
                            <label for="number">Número</label>
                            <input name="number" type="number" id="number" 
                                   placeholder="Ej: 25" required min="1"/>
                        </div>
                        
                        <div class="form-group">
                            <label for="type">Tipo</label>
                            <input name="type" type="text" id="type" 
                                   placeholder="Ej: Eléctrico" required maxlength="100"/>
                        </div>
                        
                        <div class="form-group">
                            <label for="imageUrl">URL de Imagen (opcional)</label>
                            <input name="imageUrl" type="url" id="imageUrl" 
                                   placeholder="https://ejemplo.com/imagen.png"/>
                            <small>Deja vacío si no tienes imagen</small>
                        </div>
                        
                        <button name="submit" type="submit" class="btn btn-primary btn-block">
                            Registrar Pokémon
                        </button>
                        <a href="list.jsp" class="btn btn-secondary btn-block">
                            Ver lista completa
                        </a>
                    </form>
                </div>
            </div>
        </main>
    </body>
</html>