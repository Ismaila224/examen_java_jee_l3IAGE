<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 21/08/2026
  Time: 05:37
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">

    <div class="container">

        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/dashboard">

            <i class="fas fa-landmark me-2"></i>
            Lampy Micro Bank

        </a>

        <ul class="navbar-nav me-auto">

            <li class="nav-item">

                <a class="nav-link" href="${pageContext.request.contextPath}/dashboard">

                    <i class="fas fa-home me-1"></i>
                    Dashboard

                </a>

            </li>

            <li class="nav-item">

                <a class="nav-link" href="${pageContext.request.contextPath}/clients">

                    <i class="fas fa-users me-1"></i>
                    Clients

                </a>

            </li>

            <li class="nav-item">

                <a class="nav-link" href="${pageContext.request.contextPath}/accounts">

                    <i class="fas fa-wallet me-1"></i>
                    Comptes

                </a>

            </li>

            <li class="nav-item">

                <a class="nav-link" href="${pageContext.request.contextPath}/operations">

                    <i class="fas fa-money-bill-transfer me-1"></i>
                    Opérations

                </a>

            </li>

        </ul>

        <ul class="navbar-nav">

            <li class="nav-item">

                <span class="nav-link text-white-50 small">

                    <i class="fas fa-user-circle me-1"></i>

                    <c:out value="${sessionScope.currentUser.prenom}"/>

                    <c:out value="${sessionScope.currentUser.nom}"/>

                </span>

            </li>

            <li class="nav-item">

                <a class="nav-link" href="${pageContext.request.contextPath}/auth/profile">

                    <i class="fas fa-id-card me-1"></i>

                </a>

            </li>

            <li class="nav-item">

                <a class="nav-link text-danger" href="${pageContext.request.contextPath}/auth/logout">

                    <i class="fas fa-sign-out-alt me-1"></i>

                </a>

            </li>

        </ul>

    </div>

</nav>
