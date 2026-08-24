<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 20/08/2026
  Time: 21:04
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Clients - MicroBank</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container">

    <div class="d-flex justify-content-between align-items-center mb-3">

        <h2><i class="fas fa-users me-2 text-secondary"></i>Clients</h2>

        <a href="${pageContext.request.contextPath}/clients/new"
           class="btn btn-primary">

            <i class="fas fa-plus me-1"></i>
            Nouveau client

        </a>

    </div>

    <div class="card shadow-sm mb-3">

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/clients" method="get" class="row g-3 align-items-end">

                <div class="col-md-10">

                    <label for="search" class="form-label">

                        <i class="fas fa-search me-1"></i>
                        Rechercher

                    </label>

                    <input
                            type="text"
                            class="form-control"
                            id="search"
                            name="search"
                            placeholder="Nom, prénom, téléphone ou numéro de pièce..."
                            value="<c:out value='${search}'/>">

                </div>

                <div class="col-md-2 d-flex gap-1">

                    <button type="submit" class="btn btn-primary w-100">

                        <i class="fas fa-search"></i>

                    </button>

                    <c:if test="${not empty search}">

                        <a href="${pageContext.request.contextPath}/clients" class="btn btn-outline-danger">

                            <i class="fas fa-times"></i>

                        </a>

                    </c:if>

                </div>

            </form>

        </div>

    </div>

    <c:choose>

        <c:when test="${empty clients}">

            <div class="text-center py-5">

                <i class="fas fa-users fa-4x text-muted mb-3"></i>

                <p class="text-muted fs-5">Aucun client trouvé.</p>

                <a href="${pageContext.request.contextPath}/clients/new" class="btn btn-primary">

                    <i class="fas fa-plus me-1"></i>
                    Ajouter le premier client

                </a>

            </div>

        </c:when>


        <c:otherwise>

            <div class="card shadow-sm">

                <div class="card-body p-0">

                    <table class="table table-hover mb-0">

                        <thead class="table-dark">

                        <tr>

                            <th>ID</th>

                            <th>Nom</th>

                            <th>Prénom</th>

                            <th>Téléphone</th>

                            <th>Pièce</th>

                            <th>Statut</th>

                            <th class="text-center">Actions</th>

                        </tr>

                        </thead>

                        <tbody>

                        <c:forEach var="client" items="${clients}">

                            <tr>

                                <td><c:out value="${client.id}"/></td>

                                <td class="fw-semibold"><c:out value="${client.nom}"/></td>

                                <td><c:out value="${client.prenom}"/></td>

                                <td><c:out value="${client.telephone}"/></td>

                                <td><c:out value="${client.numeroPiece}"/></td>

                                <td>

                                    <c:choose>

                                        <c:when test="${client.statut == 'ACTIF'}"><span class="badge bg-success">Actif</span></c:when>

                                        <c:otherwise><span class="badge bg-secondary"><c:out value="${client.statut}"/></span></c:otherwise>

                                    </c:choose>

                                </td>

                                <td class="text-center text-nowrap">

                                    <a href="${pageContext.request.contextPath}/clients/${client.id}" class="btn btn-sm btn-outline-primary me-1" title="Détails">
                                        <i class="fas fa-eye"></i>
                                    </a>

                                    <a href="${pageContext.request.contextPath}/clients/${client.id}/edit" class="btn btn-sm btn-outline-secondary me-1" title="Modifier">
                                        <i class="fas fa-pen"></i>
                                    </a>

                                    <form action="${pageContext.request.contextPath}/clients/${client.id}/delete" method="post" class="d-inline"
                                            onsubmit="return confirm('Supprimer ce client ?')">

                                        <button type="submit" class="btn btn-sm btn-outline-danger" title="Supprimer">
                                            <i class="fas fa-trash"></i>
                                        </button>

                                    </form>

                                </td>

                            </tr>

                        </c:forEach>

                        </tbody>

                    </table>

                </div>

            </div>

            <div class="d-flex justify-content-between align-items-center mt-2">

                <p class="text-muted mb-0">

                    <i class="fas fa-info-circle me-1"></i>

                        ${totalClients} client(s)
                    — page ${currentPage} / ${totalPages}

                </p>


                <c:if test="${totalPages > 1}">

                    <nav>

                        <ul class="pagination mb-0">


                            <li class="page-item
                                ${currentPage == 1 ? 'disabled' : ''}">

                                <a class="page-link" href="?search=${search}&page=${currentPage - 1}">

                                    <i class="fas fa-chevron-left"></i>

                                </a>

                            </li>

                            <c:forEach begin="1" end="${totalPages}" var="p">

                                <li class="page-item
                                    ${p == currentPage ? 'active' : ''}">

                                    <a class="page-link" href="?search=${search}&page=${p}">${p}</a>

                                </li>

                            </c:forEach>

                            <li class="page-item
                                ${currentPage == totalPages ? 'disabled' : ''}">

                                <a class="page-link" href="?search=${search}&page=${currentPage + 1}">
                                    <i class="fas fa-chevron-right"></i>
                                </a>

                            </li>

                        </ul>

                    </nav>

                </c:if>

            </div>

        </c:otherwise>

    </c:choose>

</div>

</body>

</html>
