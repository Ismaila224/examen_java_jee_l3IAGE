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
    <title>Virement - MicroBank</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">
</head>
<body class="bg-light">
<jsp:include page="/WEB-INF/views/tools/_navbar.jsp"/>
<div class="container" style="max-width:650px;">
    <div class="card shadow-sm">
        <div class="card-header bg-primary text-white">
            <h4 class="mb-0"><i class="fas fa-right-left me-2"></i>Effectuer un virement</h4>
        </div>
        <div class="card-body">
            <c:if test="${not empty error}">
                <div class="alert alert-danger"><c:out value="${error}"/></div>
            </c:if>

            <form action="${pageContext.request.contextPath}/operations/transfer" method="post">
                <div class="mb-3">
                    <label for="sourceAccountId" class="form-label">Compte source</label>
                    <select class="form-select" id="sourceAccountId" name="sourceAccountId" required>
                        <option value="">Choisir le compte source</option>
                        <c:forEach var="a" items="${accounts}">
                            <option value="${a.id}" <c:if test="${sourceAccount != null && sourceAccount.id == a.id}">selected</c:if>>
                                <c:out value="${a.numeroCompte}"/> - <c:out value="${a.client.prenom}"/> <c:out value="${a.client.nom}"/> - <c:out value="${a.solde}"/> FCFA
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="destinationAccountId" class="form-label">Compte destination</label>
                    <select class="form-select" id="destinationAccountId" name="destinationAccountId" required>
                        <option value="">Choisir le compte destination</option>
                        <c:forEach var="a" items="${accounts}">
                            <option value="${a.id}">
                                <c:out value="${a.numeroCompte}"/> - <c:out value="${a.client.prenom}"/> <c:out value="${a.client.nom}"/>
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label for="montant" class="form-label">Montant</label>
                    <div class="input-group">
                        <input type="number" class="form-control" id="montant" name="montant" min="1" step="0.01" required>
                        <span class="input-group-text">FCFA</span>
                    </div>
                </div>

                <div class="mb-4">
                    <label for="description" class="form-label">Description</label>
                    <textarea class="form-control" id="description" name="description" rows="3"></textarea>
                </div>

                <button type="submit" class="btn btn-primary">
                    <i class="fas fa-right-left me-1"></i>Effectuer le virement
                </button>
                <a href="${pageContext.request.contextPath}/operations" class="btn btn-outline-secondary">Annuler</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>