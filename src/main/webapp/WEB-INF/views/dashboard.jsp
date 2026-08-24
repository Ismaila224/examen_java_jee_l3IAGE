<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 21/08/2026
  Time: 03:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ page import="sn.iage.isi.examenmicrofinance.model.User" %>

<%User currentUser = (User) session.getAttribute("currentUser");%>

<!DOCTYPE html>

<html lang="fr">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Dashboard - Lampy Micro Bank Manager</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-dark">

    <div class="container">

        <a class="navbar-brand" href="${pageContext.request.contextPath}/dashboard">

            <i class="fas fa-building-columns me-2"></i>

            Lampy Micro Bank Manager

        </a>

        <div class="text-white">

            <i class="fas fa-user me-1"></i><%= currentUser.getPrenom() %><%= currentUser.getNom() %>

            <a href="${pageContext.request.contextPath}/auth/logout" class="btn btn-outline-light btn-sm ms-3">

                <i class="fas fa-sign-out-alt me-1"></i>

                Déconnexion

            </a>

        </div>

    </div>

</nav>

<div class="container mt-4">

    <div class="mb-4">

        <h2>Tableau de bord</h2>

        <p class="text-muted">Bienvenue <strong> <%= currentUser.getPrenom() %> <%= currentUser.getNom() %> </strong></p>

    </div>

    <div class="row g-4">

        <div class="col-md-4">

            <div class="card shadow-sm border-0">

                <div class="card-body text-center">

                    <i class="fas fa-users fa-3x text-primary mb-3"></i>

                    <h4>Clients</h4>

                    <h6>Total: <c:out value=" ${totalClients}"/></h6>

                    <p class="text-muted">Gestion des clients</p>

                    <a href="${pageContext.request.contextPath}/clients" class="btn btn-primary">Consulter</a>

                </div>

            </div>

        </div>

        <div class="col-md-4">

            <div class="card shadow-sm border-0">

                <div class="card-body text-center">

                    <i class="fas fa-wallet fa-3x text-success mb-3"></i>

                    <h4>Comptes</h4>
                    <h6>Total: <c:out value=" ${totalContes}"/> </h6>

                    <p class="text-muted">Gestion des comptes</p>

                    <a href="${pageContext.request.contextPath}/accounts" class="btn btn-success">Consulter</a>

                </div>

            </div>

        </div>

        <div class="col-md-4">

            <div class="card shadow-sm border-0">

                <div class="card-body text-center">

                    <i class="fas fa-money-bill-transfer fa-3x text-warning mb-3"></i>

                    <h5>Opérations</h5>

                    <p class="text-muted">Dépôts, retraits et virements</p>

                    <a href="${pageContext.request.contextPath}/operations" class="btn btn-warning">Consulter</a>

                </div>

            </div>

        </div>

    </div>

</div>

</body>

</html>
