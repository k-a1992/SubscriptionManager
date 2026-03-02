<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>サブスク管理一覧</title>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

	<h1>マイ・サブスクリプション</h1>

	<div style="margin-bottom: 20px;">
		<a href="${pageContext.request.contextPath}/add" class="btn">＋
			新規登録</a>
	</div>

	<table>
		<thead>
			<tr>
				<th>サービス名</th>
				<th>月額料金</th>
				<th>更新日</th>
				<th>操作</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="sub" items="${list}">
				<tr>
					<td>${sub.service_name}</td>
					<td class="price">¥ <fmt:formatNumber value="${sub.price}" />
					</td>
					<td>${sub.billing_date}</td>
					<td><a
						href="${pageContext.request.contextPath}/edit?id=${sub.id}"
						class="edit-link">編集</a> <span style="color: #ccc;">|</span> <a
						href="${pageContext.request.contextPath}/delete?id=${sub.id}"
						class="delete-link" onclick="return confirm('本当に削除しますか？');">削除</a>
					</td>
				</tr>
			</c:forEach>
		</tbody>
	</table>

	<div class="total-area">
		合計月額： ¥
		<fmt:formatNumber value="${totalPrice}" />
	</div>

</body>
</html>