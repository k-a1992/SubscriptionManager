<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>サブスク編集</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

    <h1 style="text-align: center;">サブスク編集</h1>

    <div class="form-container">
        <form action="${pageContext.request.contextPath}/update" method="post">
            <input type="hidden" name="id" value="${sub.id}">
            
            <div class="field">
                <label>サービス名</label>
                <input type="text" name="service_name" value="${sub.service_name}" required>
            </div>
            
            <div class="field">
                <label>月額料金 (¥)</label>
                <input type="number" name="price" value="${sub.price}" required>
            </div>
            
            <div class="field">
                <label>更新日</label>
                <input type="date" name="billing_date" value="${sub.billing_date}" required>
            </div>
            
            <button type="submit" class="btn-save">内容を更新する</button>
            <a href="${pageContext.request.contextPath}/list" class="cancel-link">キャンセルして戻る</a>
        </form>
    </div>

</body>
</html>