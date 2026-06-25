<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Conecto - Conectando Soluções</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/conecto.css">
    <style>
        .hero-section {
            min-height: 100vh;
            background: linear-gradient(135deg, #1f4e79 0%, #2e75b6 100%);
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            position: relative;
            overflow: hidden;
        }

        .hero-section::before {
            content: '';
            position: absolute;
            width: 400px;
            height: 400px;
            background: rgba(255, 255, 255, 0.1);
            border-radius: 50%;
            top: -50px;
            right: -50px;
            animation: float 6s ease-in-out infinite;
        }

        .hero-section::after {
            content: '';
            position: absolute;
            width: 300px;
            height: 300px;
            background: rgba(255, 255, 255, 0.08);
            border-radius: 50%;
            bottom: -30px;
            left: -30px;
            animation: float 8s ease-in-out infinite reverse;
        }

        @keyframes float {
            0%, 100% { transform: translateY(0px); }
            50% { transform: translateY(20px); }
        }

        .hero-content {
            text-align: center;
            z-index: 10;
            animation: slideUp 0.8s ease-out;
        }

        @keyframes slideUp {
            from {
                opacity: 0;
                transform: translateY(30px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .logo-container {
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 15px;
            margin-bottom: 30px;
        }

        .logo-icon {
            width: 80px;
            height: 80px;
            background: rgba(255, 255, 255, 0.2);
            border-radius: 20px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 48px;
            backdrop-filter: blur(10px);
            border: 2px solid rgba(255, 255, 255, 0.3);
            animation: bounce 2s ease-in-out infinite;
        }

        @keyframes bounce {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-10px); }
        }

        .platform-name {
            font-size: 4rem;
            font-weight: 800;
            margin-bottom: 20px;
            text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.2);
            letter-spacing: -1px;
        }

        .tagline {
            font-size: 1.5rem;
            margin-bottom: 40px;
            font-weight: 300;
            opacity: 0.95;
            max-width: 600px;
            margin-left: auto;
            margin-right: auto;
        }

        .cta-button {
            padding: 14px 50px;
            font-size: 1.1rem;
            font-weight: 600;
            border-radius: 50px;
            transition: all 0.3s ease;
            border: none;
            text-decoration: none;
            display: inline-block;
        }

        .cta-button-primary {
            background: white;
            color: #1f4e79;
            box-shadow: 0 8px 25px rgba(0, 0, 0, 0.2);
        }

        .cta-button-primary:hover {
            transform: translateY(-3px);
            box-shadow: 0 12px 35px rgba(0, 0, 0, 0.3);
            color: #1f4e79;
        }

        .secondary-buttons {
            margin-top: 40px;
            display: flex;
            gap: 20px;
            justify-content: center;
            flex-wrap: wrap;
        }

        .secondary-button {
            padding: 12px 30px;
            font-size: 1rem;
            border-radius: 50px;
            transition: all 0.3s ease;
            border: 2px solid white;
            background: transparent;
            color: white;
            text-decoration: none;
            display: inline-block;
            font-weight: 600;
        }

        .secondary-button:hover {
            background: white;
            color: #1f4e79;
            transform: translateY(-2px);
        }

        .feature-icons {
            margin-top: 80px;
            display: flex;
            gap: 50px;
            justify-content: center;
            flex-wrap: wrap;
            padding-top: 40px;
            border-top: 1px solid rgba(255, 255, 255, 0.2);
        }

        .feature-item {
            text-align: center;
            flex: 0 1 150px;
        }

        .feature-icon {
            font-size: 2.5rem;
            margin-bottom: 15px;
            opacity: 0.9;
        }

        .feature-text {
            font-size: 0.95rem;
            opacity: 0.9;
        }

        @media (max-width: 768px) {
            .platform-name {
                font-size: 2.5rem;
            }

            .tagline {
                font-size: 1.2rem;
            }

            .logo-icon {
                width: 60px;
                height: 60px;
                font-size: 36px;
            }

            .feature-icons {
                gap: 30px;
            }

            .feature-item {
                flex: 0 1 120px;
            }
        }
    </style>
</head>
<body>
<div class="hero-section">
    <div class="hero-content">
        <div class="logo-container">
            <div class="logo-icon">
                <i class="fas fa-handshake"></i>
            </div>
        </div>

        <h1 class="platform-name">Conecto</h1>

        <p class="tagline">Conectando demandas a soluções, profissionais a oportunidades</p>

        <a href="${pageContext.request.contextPath}/login" class="cta-button cta-button-primary">
            <i class="fas fa-sign-in-alt"></i> Entrar na Plataforma
        </a>

        <div class="secondary-buttons">
            <a href="${pageContext.request.contextPath}/cadastro/cliente" class="secondary-button">
                <i class="fas fa-user-plus"></i> Sou Cliente
            </a>
            <a href="${pageContext.request.contextPath}/cadastro/profissional" class="secondary-button">
                <i class="fas fa-briefcase"></i> Sou Profissional
            </a>
        </div>

        <div class="feature-icons">
            <div class="feature-item">
                <div class="feature-icon">
                    <i class="fas fa-handshake"></i>
                </div>
                <div class="feature-text">Confiança</div>
            </div>
            <div class="feature-item">
                <div class="feature-icon">
                    <i class="fas fa-bolt"></i>
                </div>
                <div class="feature-text">Rapidez</div>
            </div>
            <div class="feature-item">
                <div class="feature-icon">
                    <i class="fas fa-star"></i>
                </div>
                <div class="feature-text">Qualidade</div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
