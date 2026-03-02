<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>新規登録</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <h1>サブスク新規登録</h1>
    <div class="form-container">
        <form action="${pageContext.request.contextPath}/insert" method="post">
            <div class="field">
                <label>サービス名：</label>
                <input type="text" name="service_name" required>
            </div>
            <div class="field">
                <label>月額料金：</label>
                <input type="number" name="price" required>
            </div>
            <div class="field">
                <label>更新日：</label>
                <input type="date" name="billing_date" required>
            </div>
            <button type="submit" class="btn-save">登録する</button>
            <a href="${pageContext.request.contextPath}/list">戻る</a>
        </form>
    </div>
</body>
</html>