<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Clínica - Gestión de citas</title>
    <link href="<%= ctx %>/vendor/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: #f4f6f9; }
        .navbar-brand { font-weight: 700; }
        .card { box-shadow: 0 1px 4px rgba(0,0,0,.08); }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-primary mb-4">
    <div class="container">
        <a class="navbar-brand" href="<%= ctx %>/">Clínica</a>
        <div class="navbar-nav flex-wrap">
            <a class="nav-link" href="<%= ctx %>/especialidades">Especialidades</a>
            <a class="nav-link" href="<%= ctx %>/medicos">Médicos</a>
            <a class="nav-link" href="<%= ctx %>/pacientes">Pacientes</a>
            <a class="nav-link" href="<%= ctx %>/citas">Citas</a>
            <a class="nav-link" href="<%= ctx %>/citas?accion=agenda">Agenda / AJAX</a>
        </div>
    </div>
</nav>
<div class="container pb-5">
