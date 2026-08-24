<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Opérations - MicroBank Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>

<div class="container">

    <div class="d-flex justify-content-between align-items-center mb-3">
        <div>
            <h2>
                <i class="fas fa-money-bill-transfer me-2"></i>
                Opérations
            </h2>

            <c:if test="${not empty account}">
                <p class="text-muted mb-0">
                    Historique du compte
                    <strong>
                        <c:out value="${account.numeroCompte}"/>
                    </strong>
                </p>
            </c:if>
        </div>

        <div class="d-flex gap-3">
            <c:if test="${not empty account}">
                <a href="${pageContext.request.contextPath}/operations/pdf?accountId=${account.id}"
                   class="btn btn-danger">
                    <i class="fas fa-file-pdf me-1"></i>
                    Télécharger PDF
                </a>
            </c:if>

            <c:if test="${not empty account}">
                <a href="${pageContext.request.contextPath}/operations/export-csv?accountId=${account.id}"
                   class="btn btn-success">
                    <i class="fas fa-file-csv me-1"></i>
                    Exporter CSV
                </a>
            </c:if>

            <a href="${pageContext.request.contextPath}/accounts"
               class="btn btn-outline-secondary">
                <i class="fas fa-arrow-left me-1"></i>
                Comptes
            </a>

        </div>
    </div>

    <div class="card shadow-sm mb-3">
        <div class="card-body">

            <form action="${pageContext.request.contextPath}/operations"
                  method="get"
                  class="row g-3 align-items-end">

                <c:if test="${not empty accountId}">
                    <input type="hidden"
                           name="accountId"
                           value="${accountId}">
                </c:if>

                <div class="col-md-5">
                    <label for="keyword" class="form-label">
                        <i class="fas fa-search me-1"></i>
                        Recherche
                    </label>

                    <input type="text"
                           class="form-control"
                           id="keyword"
                           name="keyword"
                           value="<c:out value='${keyword}'/>"
                           placeholder="Référence, description ou compte...">
                </div>

                <div class="col-md-4">
                    <label for="type" class="form-label">
                        <i class="fas fa-filter me-1"></i>
                        Type
                    </label>

                    <select class="form-select"
                            id="type"
                            name="type">

                        <option value="">
                            Toutes les opérations
                        </option>

                        <option value="DEPOT"
                                <c:if test="${type == 'DEPOT'}">
                                    selected
                                </c:if>>
                            Dépôt
                        </option>

                        <option value="RETRAIT"
                                <c:if test="${type == 'RETRAIT'}">
                                    selected
                                </c:if>>
                            Retrait
                        </option>

                        <option value="VIREMENT"
                                <c:if test="${type == 'VIREMENT'}">
                                    selected
                                </c:if>>
                            Virement
                        </option>

                    </select>
                </div>

                <div class="col-md-3 d-flex gap-2">

                    <button type="submit"
                            class="btn btn-primary">
                        <i class="fas fa-search me-1"></i>
                        Rechercher
                    </button>

                    <c:if test="${not empty keyword or not empty type}">
                        <a href="${pageContext.request.contextPath}/operations<c:if test='${not empty accountId}'>?accountId=${accountId}</c:if>"
                           class="btn btn-outline-danger">
                            <i class="fas fa-times"></i>
                        </a>
                    </c:if>

                </div>

            </form>

        </div>
    </div>

    <div class="card shadow-sm">

        <div class="card-body p-0">

            <c:choose>

                <c:when test="${empty operations}">

                    <div class="text-center py-5">

                        <i class="fas fa-money-bill-transfer fa-4x text-muted mb-3"></i>

                        <p class="text-muted fs-5">
                            Aucune opération trouvée.
                        </p>

                        <c:if test="${not empty account}">
                            <p class="text-muted">
                                Ce compte ne possède aucune opération correspondant aux critères.
                            </p>
                        </c:if>

                    </div>

                </c:when>

                <c:otherwise>

                    <div class="table-responsive">

                        <table class="table table-hover mb-0">

                            <thead class="table-dark">

                            <tr>
                                <th>Référence</th>
                                <th>Type</th>
                                <th>Montant</th>
                                <th>Date</th>
                                <th>Compte</th>
                                <th>Utilisateur</th>
                                <th>Description</th>
                                <th class="text-center">Action</th>
                            </tr>

                            </thead>

                            <tbody>

                            <c:forEach var="operation"
                                       items="${operations}">

                                <tr>

                                    <td>
                                        <strong>
                                            <c:out value="${operation.reference}"/>
                                        </strong>
                                    </td>

                                    <td>

                                        <c:choose>

                                            <c:when test="${operation.type == 'DEPOT'}">
                                                <span class="badge bg-success">
                                                    <i class="fas fa-arrow-down me-1"></i>
                                                    Dépôt
                                                </span>
                                            </c:when>

                                            <c:when test="${operation.type == 'RETRAIT'}">
                                                <span class="badge bg-danger">
                                                    <i class="fas fa-arrow-up me-1"></i>
                                                    Retrait
                                                </span>
                                            </c:when>

                                            <c:when test="${operation.type == 'VIREMENT'}">
                                                <span class="badge bg-primary">
                                                    <i class="fas fa-right-left me-1"></i>
                                                    Virement
                                                </span>
                                            </c:when>

                                        </c:choose>

                                    </td>

                                    <td class="fw-bold">
                                        <c:out value="${operation.montant}"/>
                                        FCFA
                                    </td>

                                    <td>
                                        <c:out value="${operation.dateOperation}"/>
                                    </td>

                                    <td>
                                        <c:out value="${operation.account.numeroCompte}"/>
                                    </td>

                                    <td>
                                        <c:out value="${operation.user.prenom}"/>
                                        <c:out value="${operation.user.nom}"/>
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty operation.description}">
                                                <c:out value="${operation.description}"/>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">
                                                    Aucune description
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                    <td class="text-center">

                                        <a href="${pageContext.request.contextPath}/operations/${operation.id}"
                                           class="btn btn-sm btn-outline-primary">
                                            <i class="fas fa-eye"></i>
                                        </a>

                                    </td>

                                </tr>

                            </c:forEach>

                            </tbody>

                        </table>

                    </div>

                </c:otherwise>

            </c:choose>

        </div>

    </div>

    <div class="d-flex justify-content-between align-items-center mt-3">

        <div class="text-muted">

            <c:choose>

                <c:when test="${not empty keyword or not empty type}">
                    <i class="fas fa-info-circle me-1"></i>
                    <c:out value="${totalOperations}"/>
                    opération(s) trouvée(s)
                </c:when>

                <c:otherwise>
                    <i class="fas fa-info-circle me-1"></i>
                    <c:out value="${totalOperations}"/>
                    opération(s)
                </c:otherwise>

            </c:choose>

        </div>

        <c:if test="${totalPages > 1}">

            <nav>

                <ul class="pagination mb-0">

                    <c:url var="previousUrl"
                           value="/operations">

                        <c:if test="${not empty keyword}">
                            <c:param name="keyword" value="${keyword}"/>
                        </c:if>

                        <c:if test="${not empty type}">
                            <c:param name="type" value="${type}"/>
                        </c:if>

                        <c:if test="${not empty accountId}">
                            <c:param name="accountId" value="${accountId}"/>
                        </c:if>

                        <c:param name="page"
                                 value="${currentPage - 1}"/>

                    </c:url>

                    <li class="page-item ${currentPage <= 1 ? 'disabled' : ''}">

                        <a class="page-link"
                           href="${previousUrl}">
                            <i class="fas fa-chevron-left"></i>
                        </a>

                    </li>

                    <c:forEach begin="1"
                               end="${totalPages}"
                               var="p">

                        <c:url var="pageUrl"
                               value="/operations">

                            <c:if test="${not empty keyword}">
                                <c:param name="keyword"
                                         value="${keyword}"/>
                            </c:if>

                            <c:if test="${not empty type}">
                                <c:param name="type"
                                         value="${type}"/>
                            </c:if>

                            <c:if test="${not empty accountId}">
                                <c:param name="accountId"
                                         value="${accountId}"/>
                            </c:if>

                            <c:param name="page"
                                     value="${p}"/>

                        </c:url>

                        <li class="page-item ${p == currentPage ? 'active' : ''}">

                            <a class="page-link"
                               href="${pageUrl}">
                                    ${p}
                            </a>

                        </li>

                    </c:forEach>

                    <c:url var="nextUrl"
                           value="/operations">

                        <c:if test="${not empty keyword}">
                            <c:param name="keyword"
                                     value="${keyword}"/>
                        </c:if>

                        <c:if test="${not empty type}">
                            <c:param name="type"
                                     value="${type}"/>
                        </c:if>

                        <c:if test="${not empty accountId}">
                            <c:param name="accountId"
                                     value="${accountId}"/>
                        </c:if>

                        <c:param name="page"
                                 value="${currentPage + 1}"/>

                    </c:url>

                    <li class="page-item ${currentPage >= totalPages ? 'disabled' : ''}">

                        <a class="page-link"
                           href="${nextUrl}">
                            <i class="fas fa-chevron-right"></i>
                        </a>

                    </li>

                </ul>

            </nav>

        </c:if>

    </div>

</div>

</body>
</html>