<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - PolySys</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .error-container {
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .error-card {
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            padding: 3rem;
            text-align: center;
            max-width: 600px;
            width: 100%;
            margin: 2rem;
        }
        .error-code {
            font-size: 6rem;
            font-weight: bold;
            color: #dc3545;
            margin-bottom: 1rem;
        }
        .error-message {
            font-size: 1.5rem;
            color: #6c757d;
            margin-bottom: 2rem;
        }
        .error-details {
            background-color: #f8f9fa;
            border-radius: 10px;
            padding: 1.5rem;
            margin: 2rem 0;
            text-align: left;
            font-family: 'Courier New', monospace;
            font-size: 0.9rem;
            color: #495057;
            border-left: 4px solid #dc3545;
        }
        .btn-home {
            background-color: #007bff;
            border: none;
            padding: 12px 30px;
            border-radius: 25px;
            color: white;
            text-decoration: none;
            font-weight: 500;
            transition: all 0.3s ease;
        }
        .btn-home:hover {
            background-color: #0056b3;
            color: white;
            transform: translateY(-2px);
        }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-card">
            <div class="error-code">
                <c:choose>
                    <c:when test="${pageContext.errorData.statusCode != null}">
                        ${pageContext.errorData.statusCode}
                    </c:when>
                    <c:otherwise>500</c:otherwise>
                </c:choose>
            </div>
            
            <div class="error-message">
                <c:choose>
                    <c:when test="${pageContext.errorData.statusCode == 404}">
                        Page Not Found
                    </c:when>
                    <c:when test="${pageContext.errorData.statusCode == 500}">
                        Internal Server Error
                    </c:when>
                    <c:when test="${pageContext.errorData.statusCode == 403}">
                        Access Forbidden
                    </c:when>
                    <c:otherwise>
                        Something went wrong
                    </c:otherwise>
                </c:choose>
            </div>

            <c:if test="${pageContext.errorData.requestURI != null}">
                <div class="error-details">
                    <strong>Request URI:</strong> ${pageContext.errorData.requestURI}<br>
                    <strong>Servlet Name:</strong> ${pageContext.errorData.servletName}<br>
                    <c:if test="${pageContext.errorData.throwable != null}">
                        <strong>Exception:</strong> ${pageContext.errorData.throwable.className}<br>
                        <strong>Message:</strong> ${pageContext.errorData.throwable.message}
                    </c:if>
                    <c:if test="${not empty error}">
                        <strong>Error Details:</strong> ${error}
                    </c:if>
                </div>
            </c:if>

            <div class="mt-4">
                <a href="${pageContext.request.contextPath}/video/list" class="btn-home">
                    <i class="bi bi-house-door"></i> Go to Home
                </a>
                <a href="javascript:history.back()" class="btn-home ms-3" style="background-color: #6c757d;">
                    <i class="bi bi-arrow-left"></i> Go Back
                </a>
            </div>
        </div>
    </div>
</body>
</html>
