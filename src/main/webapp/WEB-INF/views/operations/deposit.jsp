<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 10/08/2026
  Time: 21:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Dépôt - MicroBank</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container" style="max-width:600px;">

    <div class="card shadow-sm">

        <div class="card-header bg-success text-white">
            <h4 class="mb-0">
                <i class="fas fa-arrow-down me-2"></i>
                Effectuer un dépôt
            </h4>
        </div>

        <div class="card-body">

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    <i class="fas fa-exclamation-circle me-2"></i>
                    <c:out value="${error}"/>
                </div>
            </c:if>

            <c:if test="${not empty account}">

                <div class="alert alert-light border">

                    <div class="row">

                        <div class="col-md-6">
                            <small class="text-muted">Compte</small>
                            <div class="fw-bold">
                                <c:out value="${account.numeroCompte}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <small class="text-muted">Solde actuel</small>
                            <div class="fw-bold">
                                <c:out value="${account.solde}"/> FCFA
                            </div>
                        </div>

                    </div>

                    <hr>

                    <small class="text-muted">Client</small>

                    <div class="fw-bold">
                        <c:out value="${account.client.prenom}"/>
                        <c:out value="${account.client.nom}"/>
                    </div>

                </div>

            </c:if>

            <form action="${pageContext.request.contextPath}/operations/deposit"
                  method="post">

                <c:if test="${not empty account}">
                    <input type="hidden"
                           name="accountId"
                           value="${account.id}">
                </c:if>

                <c:if test="${empty account}">

                    <div class="mb-3">

                        <label for="accountId" class="form-label fw-semibold">
                            Compte
                        </label>

                        <select class="form-select"
                                id="accountId"
                                name="accountId"
                                required>

                            <option value="">
                                Sélectionner un compte
                            </option>

                            <c:forEach var="a" items="${accounts}">

                                <option value="${a.id}">

                                    <c:out value="${a.numeroCompte}"/>
                                    -
                                    <c:out value="${a.client.prenom}"/>
                                    <c:out value="${a.client.nom}"/>
                                    -
                                    <c:out value="${a.solde}"/> FCFA

                                </option>

                            </c:forEach>

                        </select>

                    </div>

                </c:if>

                <div class="mb-3">

                    <label for="montant"
                           class="form-label fw-semibold">

                        <i class="fas fa-money-bill-wave me-1"></i>
                        Montant du dépôt
                        <span class="text-danger">*</span>

                    </label>

                    <div class="input-group">

                        <input type="number"
                               class="form-control form-control-lg"
                               id="montant"
                               name="montant"
                               value="<c:out value='${montant}'/>"
                               min="1"
                               step="0.01"
                               required
                               autofocus>

                        <span class="input-group-text">
                            FCFA
                        </span>

                    </div>

                </div>

                <div class="mb-4">

                    <label for="description"
                           class="form-label fw-semibold">

                        <i class="fas fa-align-left me-1"></i>
                        Description

                    </label>

                    <textarea class="form-control"
                              id="description"
                              name="description"
                              rows="3"
                              maxlength="255"
                              placeholder="Description du dépôt..."><c:out value="${description}"/></textarea>

                </div>

                <div class="d-flex gap-2">

                    <button type="submit"
                            class="btn btn-success">

                        <i class="fas fa-check me-1"></i>
                        Effectuer le dépôt

                    </button>

                    <c:choose>

                        <c:when test="${not empty account}">

                            <a href="${pageContext.request.contextPath}/operations?accountId=${account.id}"
                               class="btn btn-outline-secondary">

                                <i class="fas fa-times me-1"></i>
                                Annuler

                            </a>

                        </c:when>

                        <c:otherwise>

                            <a href="${pageContext.request.contextPath}/operations"
                               class="btn btn-outline-secondary">

                                <i class="fas fa-times me-1"></i>
                                Annuler

                            </a>

                        </c:otherwise>

                    </c:choose>

                </div>

            </form>

        </div>

    </div>

</div>

</body>
</html>