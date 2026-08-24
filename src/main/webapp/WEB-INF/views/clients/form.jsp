<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>
        <c:choose>
            <c:when test="${not empty client.id}">Modifier</c:when>
            <c:otherwise>Nouveau</c:otherwise>
        </c:choose>
        Client - MicroBank
    </title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container" style="max-width: 700px;">

    <div class="card shadow-sm">

        <div class="card-header">

            <h4 class="mb-0">

                <c:choose>

                    <c:when test="${not empty client.id}">

                        <i class="fas fa-pen me-2"></i>
                        Modifier le client

                    </c:when>

                    <c:otherwise>

                        <i class="fas fa-user-plus me-2"></i>
                        Nouveau client

                    </c:otherwise>

                </c:choose>

            </h4>

        </div>


        <div class="card-body">

            <!-- ================= ERREUR ================= -->

            <c:if test="${not empty error}">

                <div class="alert alert-danger">

                    <i class="fas fa-exclamation-circle me-2"></i>

                    <c:out value="${error}"/>

                </div>

            </c:if>

            <c:choose>

                <c:when test="${not empty client.id}">

                    <c:url var="formAction" value="/clients/${client.id}/update"/>

                </c:when>

                <c:otherwise>

                    <c:url var="formAction" value="/clients"/>

                </c:otherwise>

            </c:choose>


            <form action="${formAction}" method="post">

                <div class="row">

                    <div class="col-md-6 mb-3">

                        <label for="nom" class="form-label">

                            <i class="fas fa-user me-1"></i>

                            Nom

                            <span class="text-danger">*</span>

                        </label>

                        <input
                                type="text"
                                class="form-control"
                                id="nom"
                                name="nom"
                                value="<c:out value='${client.nom}'/>"
                                required
                                maxlength="100"
                                autofocus>

                    </div>


                    <div class="col-md-6 mb-3">

                        <label for="prenom" class="form-label">

                            <i class="fas fa-user me-1"></i>

                            Prénom

                            <span class="text-danger">*</span>

                        </label>

                        <input
                                type="text"
                                class="form-control"
                                id="prenom"
                                name="prenom"
                                value="<c:out value='${client.prenom}'/>"
                                required
                                maxlength="100">

                    </div>

                </div>

                <div class="mb-3">

                    <label for="dateNaissance" class="form-label">

                        <i class="fas fa-calendar me-1"></i>

                        Date de naissance

                        <span class="text-danger">*</span>

                    </label>

                    <input
                            type="date"
                            class="form-control"
                            id="dateNaissance"
                            name="dateNaissance"
                            value="${client.dateNaissance}"
                            required>

                </div>

                <div class="row">

                    <div class="col-md-6 mb-3">

                        <label for="telephone" class="form-label">

                            <i class="fas fa-phone me-1"></i>

                            Téléphone

                            <span class="text-danger">*</span>

                        </label>

                        <input
                                type="tel"
                                class="form-control"
                                id="telephone"
                                name="telephone"
                                value="<c:out value='${client.telephone}'/>"
                                required
                                maxlength="30"
                                placeholder="Ex : 77 123 45 67">

                    </div>


                    <div class="col-md-6 mb-3">

                        <label for="email" class="form-label">

                            <i class="fas fa-envelope me-1"></i>

                            Email

                        </label>

                        <input
                                type="email"
                                class="form-control"
                                id="email"
                                name="email"
                                value="<c:out value='${client.email}'/>"
                                maxlength="150"
                                placeholder="exemple@email.com">

                    </div>

                </div>

                <div class="mb-3">

                    <label for="adresse" class="form-label">

                        <i class="fas fa-location-dot me-1"></i>

                        Adresse

                    </label>

                    <textarea
                            class="form-control"
                            id="adresse"
                            name="adresse"
                            rows="2"
                            maxlength="255"
                            placeholder="Adresse du client"><c:out value="${client.adresse}"/></textarea>

                </div>

                <div class="mb-3">

                    <label for="numeroPiece" class="form-label">

                        <i class="fas fa-id-card me-1"></i>

                        Numéro de pièce

                        <span class="text-danger">*</span>

                    </label>

                    <input
                            type="text"
                            class="form-control"
                            id="numeroPiece"
                            name="numeroPiece"
                            value="<c:out value='${client.numeroPiece}'/>"
                            required
                            maxlength="100"
                            placeholder="CNI / Passeport">

                </div>

                <div class="row">

                    <div class="col-md-6 mb-3">

                        <label for="dateCreation" class="form-label">

                            <i class="fas fa-calendar-plus me-1"></i>

                            Date de création

                        </label>

                        <input
                                type="date"
                                class="form-control"
                                id="dateCreation"
                                name="dateCreation"
                                value="${client.dateCreation}">

                    </div>


                    <div class="col-md-6 mb-3">

                        <label for="statut" class="form-label">

                            <i class="fas fa-toggle-on me-1"></i>

                            Statut

                        </label>

                        <select class="form-select" id="statut" name="statut">

                            <option value="ACTIF" <c:if test="${client.statut == 'ACTIF'}">selected</c:if>>
                                Actif
                            </option>

                            <option value="INACTIF" <c:if test="${client.statut == 'INACTIF'}">selected</c:if>>
                                Inactif
                            </option>

                        </select>

                    </div>

                </div>

                <div class="d-flex gap-2 mt-3">

                    <button type="submit" class="btn btn-primary">

                        <c:choose>

                            <c:when test="${not empty client.id}"><i class="fas fa-save me-1"></i>Enregistrer</c:when>

                            <c:otherwise><i class="fas fa-plus me-1"></i>Ajouter</c:otherwise>

                        </c:choose>

                    </button>


                    <a href="${pageContext.request.contextPath}/clients" class="btn btn-outline-secondary">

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