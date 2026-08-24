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

    <title>Détails client - MicroBank</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container" style="max-width: 800px;">

    <div class="d-flex justify-content-between align-items-center mb-3">

        <h2><i class="fas fa-user me-2 text-secondary"></i>Détails du client</h2>

        <a href="${pageContext.request.contextPath}/clients" class="btn btn-outline-secondary">

            <i class="fas fa-arrow-left me-1"></i>
            Retour

        </a>

    </div>


    <div class="card shadow-sm">

        <div class="card-header">

            <div class="d-flex justify-content-between align-items-center">

                <h5 class="mb-0">

                    <i class="fas fa-user-circle me-2"></i>

                    <c:out value="${client.nom}"/>
                    <c:out value="${client.prenom}"/>

                </h5>


                <c:choose>

                    <c:when test="${client.statut == 'ACTIF'}"><span class="badge bg-success">Actif</span></c:when>

                    <c:otherwise><span class="badge bg-secondary"><c:out value="${client.statut}"/></span></c:otherwise>

                </c:choose>

            </div>

        </div>

        <div class="card-body">

            <div class="row">

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-hashtag me-1"></i>Identifiant</label>

                    <div class="fw-semibold"><c:out value="${client.id}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-user me-1"></i>Nom</label>

                    <div class="fw-semibold"><c:out value="${client.nom}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-user me-1"></i>Prénom</label>

                    <div><c:out value="${client.prenom}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-calendar me-1"></i>Date de naissance</label>

                    <div><c:out value="${client.dateNaissance}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-phone me-1"></i>Téléphone</label>

                    <div><c:out value="${client.telephone}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-envelope me-1"></i>Email</label>

                    <div>

                        <c:choose>

                            <c:when test="${not empty client.email}"><c:out value="${client.email}"/></c:when>

                            <c:otherwise><span class="text-muted">Non renseigné</span></c:otherwise>

                        </c:choose>

                    </div>

                </div>

                <div class="col-12 mb-3">

                    <label class="text-muted"><i class="fas fa-location-dot me-1"></i>Adresse</label>

                    <div>

                        <c:choose>

                            <c:when test="${not empty client.adresse}"><c:out value="${client.adresse}"/></c:when>

                            <c:otherwise><span class="text-muted">Non renseignée</span></c:otherwise>

                        </c:choose>

                    </div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted">
                        <i class="fas fa-id-card me-1"></i>
                        Numéro de pièce
                    </label>

                    <div><c:out value="${client.numeroPiece}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-calendar-plus me-1"></i>
                        Date de création
                    </label>

                    <div><c:out value="${client.dateCreation}"/></div>

                </div>

                <div class="col-md-6 mb-3">

                    <label class="text-muted"><i class="fas fa-toggle-on me-1"></i>Statut</label>

                    <div><c:out value="${client.statut}"/></div>

                </div>

            </div>

        </div>

        <div class="card-footer">

            <div class="d-flex gap-2">

                <a href="${pageContext.request.contextPath}/clients/${client.id}/edit" class="btn btn-primary">

                    <i class="fas fa-pen me-1"></i>
                    Modifier

                </a>


                <form action="${pageContext.request.contextPath}/clients/${client.id}/delete" method="post" class="d-inline"
                      onsubmit="return confirm('Supprimer ce client ?')">

                    <button type="submit" class="btn btn-outline-danger"><i class="fas fa-trash me-1"></i>
                        Supprimer
                    </button>

                </form>

            </div>

        </div>

    </div>

</div>

</body>

</html>
