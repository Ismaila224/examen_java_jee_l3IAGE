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

    <title>

        <c:choose>

            <c:when test="${not empty account.id}">Modifier</c:when>

            <c:otherwise>Nouveau</c:otherwise>

        </c:choose>

        Compte - MicroBank

    </title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container" style="max-width: 650px;">

    <div class="card shadow-sm">

        <div class="card-header">

            <h4 class="mb-0">

                <c:choose>

                    <c:when test="${not empty account.id}"><i class="fas fa-pen me-2"></i>Modifier le compte</c:when>

                    <c:otherwise> <i class="fas fa-wallet me-2"></i> Nouveau compte</c:otherwise>

                </c:choose>

            </h4>

        </div>

        <div class="card-body">

            <c:if test="${not empty error}">

                <div class="alert alert-danger"><i class="fas fa-exclamation-circle me-2"></i><c:out value="${error}"/></div>

            </c:if>

            <c:choose>

                <c:when test="${not empty account.id}"><c:url var="formAction" value="/accounts/${account.id}/update"/></c:when>

                <c:otherwise><c:url var="formAction" value="/accounts"/></c:otherwise>

            </c:choose>


            <form action="${formAction}" method="post">

                <c:if test="${empty account.id}">

                    <div class="mb-3">

                        <label for="clientId" class="form-label"><i class="fas fa-user me-1"></i>
                            Client
                            <span class="text-danger">*</span>
                        </label>

                        <select class="form-select" id="clientId" name="clientId" required>

                            <option value="" selected disabled>Choisir un client</option>

                            <c:forEach var="client" items="${clients}">

                                <option value="${client.id}">

                                    <c:out value="${client.nom}"/>

                                    <c:out value="${client.prenom}"/>
                                    -
                                    <c:out value="${client.numeroPiece}"/>

                                </option>

                            </c:forEach>

                        </select>

                    </div>

                </c:if>

                <c:if test="${not empty account.id}">

                    <div class="mb-3">

                        <label for="numeroCompte" class="form-label">
                            <i class="fas fa-hashtag me-1"></i>
                            Numéro de compte
                        </label>

                        <input type="text"
                               class="form-control"
                               id="numeroCompte"
                               value="<c:out value='${account.numeroCompte}'/>"
                               disabled>

                    </div>

                </c:if>

                <div class="mb-3">

                    <label for="type" class="form-label">
                        <i class="fas fa-wallet me-1"></i>
                        Type de compte
                        <span class="text-danger">*</span>
                    </label>

                    <select class="form-select" id="type" name="type" required>
                        <option value="" disabled <c:if test="${empty account.type}">selected</c:if>>
                            Choisir un type
                        </option>

                        <option value="COURANT" <c:if test="${account.type == 'COURANT'}">selected</c:if>>
                            Compte courant
                        </option>

                        <option value="EPARGNE" <c:if test="${account.type == 'EPARGNE'}">selected</c:if>>
                            Compte épargne
                        </option>

                    </select>

                </div>

                <c:if test="${empty account.id}">

                    <div class="mb-3">

                        <label for="depotInitial" class="form-label">
                            <i class="fas fa-money-bill-wave me-1"></i>
                            Dépôt initial
                        </label>

                        <div class="input-group">
                            <input type="number"
                                   class="form-control"
                                   id="depotInitial"
                                   name="depotInitial"
                                   value="0"
                                   min="0"
                                   step="0.01"
                                   placeholder="0">

                            <span class="input-group-text">FCFA</span>

                        </div>

                        <div class="form-text">Le dépôt initial peut être égal à 0.</div>

                    </div>

                </c:if>

                <c:if test="${not empty account.id}">

                    <div class="mb-3">

                        <label class="form-label">
                            <i class="fas fa-money-bill-wave me-1"></i>
                            Solde actuel
                        </label>

                        <div class="form-control bg-light"><strong><c:out value="${account.solde}"/>FCFA</strong></div>

                        <div class="form-text">Le solde est modifié uniquement par les opérations.</div>

                    </div>

                </c:if>

                <c:if test="${not empty account.id}">

                    <div class="mb-3">

                        <label for="statut" class="form-label">
                            <i class="fas fa-toggle-on me-1"></i>
                            Statut
                            <span class="text-danger">*</span>
                        </label>

                        <select class="form-select" id="statut" name="statut" required>

                            <option value="ACTIF" <c:if test="${account.statut == 'ACTIF'}">selected</c:if>>
                                Actif
                            </option>

                            <option value="BLOQUE" <c:if test="${account.statut == 'BLOQUE'}">selected</c:if>>
                                Bloqué
                            </option>

                            <option value="CLOTURE" <c:if test="${account.statut == 'CLOTURE'}">selected</c:if>>
                                Clôturé
                            </option>

                        </select>

                    </div>

                </c:if>

                <c:if test="${not empty account.id}">

                    <div class="mb-3">

                        <label class="form-label"><i class="fas fa-calendar me-1"></i>Date d'ouverture</label>

                        <input type="text" class="form-control" value="<c:out value='${account.dateOuverture}'/>" disabled>

                    </div>

                </c:if>

                <div class="d-flex gap-2 mt-4">

                    <button type="submit" class="btn btn-primary">

                        <c:choose>

                            <c:when test="${not empty account.id}"><i class="fas fa-save me-1"></i>Enregistrer</c:when>

                            <c:otherwise><i class="fas fa-plus me-1"></i>Ajouter</c:otherwise>

                        </c:choose>

                    </button>

                    <a href="${pageContext.request.contextPath}/accounts" class="btn btn-outline-secondary">
                        <i class="fas fa-times me-1"></i>
                        Annuler
                    </a>

                </div>

            </form>

        </div>

    </div>

</div>

</body>

</html>
