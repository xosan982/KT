<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>PolySys - Video Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    <style>
        body {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }
        .welcome-card {
            background: rgba(255, 255, 255, 0.95);
            border-radius: 20px;
            padding: 3rem;
            text-align: center;
            box-shadow: 0 20px 40px rgba(0,0,0,0.1);
            backdrop-filter: blur(10px);
            max-width: 600px;
            width: 100%;
            margin: 2rem;
        }
        .welcome-title {
            font-size: 3rem;
            font-weight: bold;
            color: #333;
            margin-bottom: 1rem;
        }
        .welcome-subtitle {
            font-size: 1.2rem;
            color: #666;
            margin-bottom: 2rem;
        }
        .btn-welcome {
            background: linear-gradient(45deg, #667eea, #764ba2);
            border: none;
            padding: 15px 30px;
            border-radius: 25px;
            color: white;
            text-decoration: none;
            font-weight: 500;
            font-size: 1.1rem;
            transition: all 0.3s ease;
            margin: 0.5rem;
            display: inline-block;
        }
        .btn-welcome:hover {
            color: white;
            transform: translateY(-3px);
            box-shadow: 0 10px 20px rgba(0,0,0,0.2);
        }
        .features {
            margin-top: 2rem;
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
            gap: 1rem;
        }
        .feature {
            padding: 1rem;
            background: rgba(102, 126, 234, 0.1);
            border-radius: 10px;
            border: 2px solid rgba(102, 126, 234, 0.2);
        }
        .feature i {
            font-size: 2rem;
            color: #667eea;
            margin-bottom: 0.5rem;
        }
    </style>
</head>
<body>
    <div class="welcome-card">
        <h1 class="welcome-title">🎬 PolySys</h1>
        <p class="welcome-subtitle">Video Management System</p>
        
        <div class="mb-4">
            <a href="${pageContext.request.contextPath}/video/list" class="btn-welcome">
                <i class="bi bi-play-circle"></i> Browse Videos
            </a>
            <a href="${pageContext.request.contextPath}/login" class="btn-welcome">
                <i class="bi bi-box-arrow-in-right"></i> Login
            </a>
        </div>
        
        <div class="features">
            <div class="feature">
                <i class="bi bi-film"></i>
                <div><strong>Videos</strong></div>
            </div>
            <div class="feature">
                <i class="bi bi-heart"></i>
                <div><strong>Favorites</strong></div>
            </div>
            <div class="feature">
                <i class="bi bi-share"></i>
                <div><strong>Share</strong></div>
            </div>
            <div class="feature">
                <i class="bi bi-people"></i>
                <div><strong>Users</strong></div>
            </div>
        </div>
    </div>
</body>
</html>


