<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Conecto</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/conecto.css">
    <style>
        .navbar-top {
            background: linear-gradient(135deg, #1f4e79 0%, #2e75b6 100%);
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
        }

        .navbar-brand-custom {
            font-size: 1.5rem;
            font-weight: 800;
            color: white !important;
            display: flex;
            align-items: center;
            gap: 10px;
            text-decoration: none;
        }

        .navbar-brand-custom i {
            font-size: 1.8rem;
        }

        .navbar-brand-custom:hover {
            color: #e0e0e0 !important;
        }

        .profile-dropdown {
            position: relative;
        }

        .profile-btn {
            background: rgba(255, 255, 255, 0.2);
            border: 1px solid rgba(255, 255, 255, 0.3);
            color: white;
            padding: 8px 16px;
            border-radius: 25px;
            display: flex;
            align-items: center;
            gap: 10px;
            cursor: pointer;
            transition: all 0.3s ease;
            text-decoration: none;
        }

        .profile-btn:hover {
            background: rgba(255, 255, 255, 0.3);
            border-color: rgba(255, 255, 255, 0.5);
            color: white;
        }

        .avatar-circle {
            width: 35px;
            height: 35px;
            border-radius: 50%;
            background: rgba(255, 255, 255, 0.3);
            display: flex;
            align-items: center;
            justify-content: center;
            font-weight: 600;
            font-size: 0.9rem;
        }

        .dropdown-menu-custom {
            border: none;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
            border-radius: 8px;
            margin-top: 10px;
        }

        .dropdown-menu-custom .dropdown-item {
            padding: 10px 20px;
            border-bottom: 1px solid #f0f0f0;
            transition: all 0.2s ease;
        }

        .dropdown-menu-custom .dropdown-item:last-child {
            border-bottom: none;
        }

        .dropdown-menu-custom .dropdown-item:hover {
            background: #f8f9fa;
            color: #1f4e79;
            padding-left: 25px;
        }

        .dropdown-menu-custom .dropdown-item i {
            width: 20px;
            margin-right: 10px;
        }

        .dropdown-divider {
            margin: 8px 0;
        }

        .breadcrumb-custom {
            background: none;
            padding: 0;
            margin: 0 0 20px 0;
            font-size: 0.9rem;
        }

        .breadcrumb-custom .nav-link {
            color: #1f4e79;
            padding: 0;
            margin-right: 10px;
            text-decoration: none;
            transition: all 0.2s ease;
        }

        .breadcrumb-custom .nav-link:hover {
            color: #2e75b6;
            padding-right: 5px;
        }

        .back-button {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            color: #1f4e79;
            text-decoration: none;
            font-weight: 500;
            transition: all 0.2s ease;
            margin-bottom: 20px;
        }

        .back-button:hover {
            color: #2e75b6;
            transform: translateX(-5px);
        }

        .back-button i {
            font-size: 1.1rem;
        }
    </style>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-top">
    <div class="container-fluid px-4">
        <c:choose>
            <c:when test="${not empty sessionScope.clienteLogado}">
                <a href="${pageContext.request.contextPath}/cliente/dashboard" class="navbar-brand-custom">
                    <i class="fas fa-handshake"></i>
                    <span>Conecto</span>
                </a>
            </c:when>
            <c:when test="${not empty sessionScope.profissionalLogado}">
                <a href="${pageContext.request.contextPath}/profissional/dashboard" class="navbar-brand-custom">
                    <i class="fas fa-handshake"></i>
                    <span>Conecto</span>
                </a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/" class="navbar-brand-custom">
                    <i class="fas fa-handshake"></i>
                    <span>Conecto</span>
                </a>
            </c:otherwise>
        </c:choose>

        <div class="profile-dropdown ms-auto">
            <c:if test="${not empty sessionScope.clienteLogado}">
                <div class="dropdown">
                    <button class="profile-btn" type="button" data-bs-toggle="dropdown" aria-expanded="false">
                        <div class="avatar-circle">
                            ${sessionScope.clienteLogado.nome.charAt(0)}
                        </div>
                        <div>
                            <div class="small fw-semibold">${sessionScope.clienteLogado.nome}</div>
                            <div class="small" style="opacity: 0.8; font-size: 0.75rem;">Cliente</div>
                        </div>
                        <i class="fas fa-chevron-down ms-2" style="font-size: 0.7rem;"></i>
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end dropdown-menu-custom">
                        <li>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/cliente/dashboard">
                                <i class="fas fa-home"></i> Dashboard
                            </a>
                        </li>
                        <li>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/cliente/configuracoes">
                                <i class="fas fa-cog"></i> Configurações
                            </a>
                        </li>
                        <li><hr class="dropdown-divider"></li>
                        <li>
                            <a class="dropdown-item text-danger" href="${pageContext.request.contextPath}/logout">
                                <i class="fas fa-sign-out-alt"></i> Sair
                            </a>
                        </li>
                    </ul>
                </div>
            </c:if>

            <c:if test="${not empty sessionScope.profissionalLogado}">
                <div class="dropdown">
                    <button class="profile-btn" type="button" data-bs-toggle="dropdown" aria-expanded="false">
                        <div class="avatar-circle">
                            ${sessionScope.profissionalLogado.nome.charAt(0)}
                        </div>
                        <div>
                            <div class="small fw-semibold">${sessionScope.profissionalLogado.nome}</div>
                            <div class="small" style="opacity: 0.8; font-size: 0.75rem;">Profissional</div>
                        </div>
                        <i class="fas fa-chevron-down ms-2" style="font-size: 0.7rem;"></i>
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end dropdown-menu-custom">
                        <li>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/profissional/dashboard">
                                <i class="fas fa-home"></i> Dashboard
                            </a>
                        </li>
                        <li>
                            <a class="dropdown-item" href="${pageContext.request.contextPath}/profissional/configuracoes">
                                <i class="fas fa-cog"></i> Configurações
                            </a>
                        </li>
                        <li><hr class="dropdown-divider"></li>
                        <li>
                            <a class="dropdown-item text-danger" href="${pageContext.request.contextPath}/logout">
                                <i class="fas fa-sign-out-alt"></i> Sair
                            </a>
                        </li>
                    </ul>
                </div>
            </c:if>
        </div>
    </div>
</nav>
<div class="container py-4">
