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

    <title>Détails du compte - MicroBank</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>


<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>


<div class="container" style="max-width: 800px;">

    <div class="d-flex justify-content-between align-items-center mb-3">

        <h2><i class="fas fa-wallet me-2 text-secondary"></i>Détails du compte</h2>

        <a href="${pageContext.request.contextPath}/accounts" class="btn btn-outline-secondary">
            <i class="fas fa-arrow-left me-1"></i>
            Retour
        </a>

    </div>

    <div class="card shadow-sm mb-4">

        <div class="card-header"><h5 class="mb-0"><i class="fas fa-id-card me-2"></i>Informations du compte</h5></div>

        <div class="card-body">

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-hashtag me-1"></i>Numéro de compte</div>

                <div class="col-md-8"><span class="fw-bold"><c:out value="${account.numeroCompte}"/></span></div>

            </div>

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-user me-1"></i>Client</div>

                <div class="col-md-8">

                    <c:out value="${account.client.nom}"/>

                    <c:out value="${account.client.prenom}"/>

                </div>

            </div>

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-phone me-1"></i>Téléphone</div>

                <div class="col-md-8"><c:out value="${account.client.telephone}"/></div>

            </div>

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-wallet me-1"></i>Type</div>

                <div class="col-md-8">

                    <c:choose>

                        <c:when test="${account.type == 'COURANT'}">
                            <span class="badge bg-primary"><i class="fas fa-wallet me-1"></i>Compte courant</span>
                        </c:when>

                        <c:when test="${account.type == 'EPARGNE'}">
                            <span class="badge bg-info text-dark">
                                <i class="fas fa-piggy-bank me-1"></i>
                                Compte épargne
                            </span>
                        </c:when>

                        <c:otherwise><span class="badge bg-secondary"><c:out value="${account.type}"/></span></c:otherwise>

                    </c:choose>

                </div>

            </div>

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-money-bill-wave me-1"></i>Solde</div>

                <div class="col-md-8"><span class="fs-4 fw-bold"><c:out value="${account.solde}"/>FCFA</span></div>

            </div>

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-calendar me-1"></i>Date d'ouverture</div>

                <div class="col-md-8"><c:out value="${account.dateOuverture}"/></div>

            </div>

            <div class="row mb-3">

                <div class="col-md-4 fw-semibold"><i class="fas fa-toggle-on me-1"></i>Statut</div>

                <div class="col-md-8">

                    <c:choose>

                        <c:when test="${account.statut == 'ACTIF'}"><span class="badge bg-success">Actif</span></c:when>

                        <c:when test="${account.statut == 'BLOQUE'}"><span class="badge bg-warning text-dark">Bloqué</span></c:when>

                        <c:when test="${account.statut == 'CLOTURE'}"><span class="badge bg-danger">Clôturé</span></c:when>

                        <c:otherwise><span class="badge bg-secondary"><c:out value="${account.statut}"/></span></c:otherwise>

                    </c:choose>

                </div>

            </div>


        </div>

        <div class="card-footer">

            <div class="d-flex gap-2">


                <a href="${pageContext.request.contextPath}/accounts/${account.id}/edit" class="btn btn-primary">
                    <i class="fas fa-pen me-1"></i>
                    Modifier
                </a>

                <a href="${pageContext.request.contextPath}/accounts" class="btn btn-outline-secondary">
                    <i class="fas fa-arrow-left me-1"></i>
                    Retour aux comptes
                </a>

            </div>

        </div>

    </div>

    <div class="card shadow-sm">

        <div class="card-header"><h5 class="mb-0"><i class="fas fa-money-bill-transfer me-2"></i>Opérations</h5></div>

        <div class="card-body">

            <p class="text-muted">
                Consultez l'historique des opérations ou effectuez
                une nouvelle opération sur ce compte.
            </p>

            <div class="d-flex gap-2 flex-wrap">

                <a href="${pageContext.request.contextPath}/operations?accountId=${account.id}" class="btn btn-outline-primary">
                    <i class="fas fa-list me-1"></i>
                    Historique
                </a>

                <a href="${pageContext.request.contextPath}/operations/deposit?accountId=${account.id}" class="btn btn-success">
                    <i class="fas fa-arrow-down me-1"></i>
                    Dépôt
                </a>

                <a href="${pageContext.request.contextPath}/operations/withdraw?accountId=${account.id}" class="btn btn-warning">
                    <i class="fas fa-arrow-up me-1"></i>
                    Retrait
                </a>

                <a href="${pageContext.request.contextPath}/operations/transfer?sourceAccountId=${account.id}" class="btn btn-info">
                    <i class="fas fa-money-bill-transfer me-1"></i>
                    Virement
                </a>

            </div>

        </div>

    </div>

</div>


</body>

</html>