<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 10/08/2026
  Time: 21:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Comptes - MicroBank</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container">

    <div class="d-flex justify-content-between align-items-center mb-3">

        <h2><i class="fas fa-wallet me-2 text-secondary"></i>Comptes</h2>

        <a href="${pageContext.request.contextPath}/accounts/new" class="btn btn-primary">
            <i class="fas fa-plus me-1"></i>
            Nouveau compte
        </a>

    </div>

    <div class="card shadow-sm mb-3">

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/accounts" method="get" class="row g-3 align-items-end">

                <div class="col-md-10">

                    <label for="search" class="form-label">
                        <i class="fas fa-search me-1"></i>
                        Rechercher
                    </label>

                    <input type="text"
                           class="form-control"
                           id="search"
                           name="search"
                           placeholder="Numéro de compte, nom ou prénom du client..."
                           value="<c:out value='${search}'/>"
                    >

                </div>

                <div class="col-md-2 d-flex gap-1">

                    <button type="submit" class="btn btn-primary w-100"><i class="fas fa-search"></i></button>

                    <c:if test="${not empty search}">

                        <a href="${pageContext.request.contextPath}/accounts" class="btn btn-outline-danger">
                            <i class="fas fa-times"></i>
                        </a>

                    </c:if>

                </div>

            </form>

        </div>

    </div>


    <c:choose>

        <c:when test="${empty accounts}">

            <div class="text-center py-5">

                <i class="fas fa-wallet fa-4x text-muted mb-3"></i>

                <p class="text-muted fs-5">Aucun compte trouvé.</p>

                <a href="${pageContext.request.contextPath}/accounts/new" class="btn btn-primary">
                    <i class="fas fa-plus me-1"></i>
                    Ajouter le premier compte
                </a>

            </div>

        </c:when>


        <c:otherwise>

            <div class="card shadow-sm">

                <div class="card-body p-0">

                    <table class="table table-hover mb-0">

                        <thead class="table-dark">

                        <tr>

                            <th><i class="fas fa-hashtag me-1"></i>Num</th>

                            <th><i class="fas fa-user me-1"></i>Client</th>

                            <th><i class="fas fa-wallet me-1"></i>Type</th>

                            <th><i class="fas fa-money-bill-wave me-1"></i> Solde</th>

                            <th><i class="fas fa-calendar me-1"></i> Ouverture</th>

                            <th><i class="fas fa-toggle-on me-1"></i> Statut</th>

                            <th class="text-center"><i class="fas fa-gears me-1"></i> Actions</th>

                        </tr>

                        </thead>

                        <tbody>

                        <c:forEach var="account" items="${accounts}">

                            <tr>

                                <td class="fw-semibold"><c:out value="${account.numeroCompte}"/></td>

                                <td>

                                    <c:out value="${account.client.nom}"/>

                                    <c:out value="${account.client.prenom}"/>

                                </td>

                                <td>

                                    <c:choose>

                                        <c:when test="${account.type == 'COURANT'}">

                                            <span class="badge bg-primary">
                                                <i class="fas fa-wallet me-1"></i>
                                                Courant
                                            </span>

                                        </c:when>

                                        <c:when test="${account.type == 'EPARGNE'}">
                                            <span class="badge bg-info text-dark"><i class="fas fa-piggy-bank me-1"></i>Épargne</span>
                                        </c:when>

                                        <c:otherwise><span class="badge bg-secondary"><c:out value="${account.type}"/></span></c:otherwise>

                                    </c:choose>

                                </td>

                                <td class="fw-semibold"><c:out value="${account.solde}"/>FCFA</td>

                                <td><c:out value="${account.dateOuverture}"/></td>

                                <td>

                                    <c:choose>

                                        <c:when test="${account.statut == 'ACTIF'}"><span class="badge bg-success">Actif</span></c:when>

                                        <c:when test="${account.statut == 'BLOQUE'}"><span class="badge bg-warning text-dark">Bloqué</span></c:when>

                                        <c:when test="${account.statut == 'CLOTURE'}"><span class="badge bg-danger">Clôturé</span></c:when>

                                        <c:otherwise><span class="badge bg-secondary"><c:out value="${account.statut}"/></span></c:otherwise>

                                    </c:choose>

                                </td>

                                <td class="text-center text-nowrap">

                                    <a href="${pageContext.request.contextPath}/accounts/${account.id}" class="btn btn-sm btn-outline-primary me-1" title="Détails">
                                        <i class="fas fa-eye"></i>
                                    </a>

                                    <a href="${pageContext.request.contextPath}/accounts/${account.id}/edit" class="btn btn-sm btn-outline-secondary me-1" title="Modifier">
                                        <i class="fas fa-pen"></i>
                                    </a>

                                    <form action="${pageContext.request.contextPath}/accounts/${account.id}/delete" method="post"
                                          class="d-inline"
                                          onsubmit="return confirm('Supprimer ce compte ?')">
                                        <button type="submit" class="btn btn-sm btn-outline-danger" title="Supprimer"><i class="fas fa-trash"></i></button>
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
                        ${totalAccounts} compte(s)
                    — page ${currentPage} / ${totalPages}

                </p>

                <c:if test="${totalPages > 1}">

                    <nav>

                        <ul class="pagination mb-0">

                            <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                <a class="page-link" href="?search=${search}&page=${currentPage - 1}"><i class="fas fa-chevron-left"></i></a>
                            </li>

                            <c:forEach begin="1" end="${totalPages}" var="p">
                                <li class="page-item${p == currentPage ? 'active' : ''}">
                                    <a class="page-link" href="?search=${search}&page=${p}">${p}</a>
                                </li>
                            </c:forEach>


                            <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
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