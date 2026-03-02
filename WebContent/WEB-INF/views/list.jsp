<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%-- =========================================
     サブスクリプション一覧画面
     Controllerから受け取った一覧データを表示する
     ========================================= --%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>サブスク管理一覧</title>

<%-- 共通CSS読み込み --%>
<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <%-- 画面タイトル --%>
    <h1>マイ・サブスクリプション</h1>

    <%-- 新規登録画面へのリンク --%>
    <div style="margin-bottom: 20px;">
        <a href="${pageContext.request.contextPath}/add" class="btn">
            ＋ 新規登録
        </a>
    </div>

    <%-- サブスクリプション一覧テーブル --%>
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

            <%-- Controllerから渡されたlistを1件ずつ取り出して表示 --%>
            <c:forEach var="sub" items="${list}">
                <tr>
                    <%-- サービス名 --%>
                    <td>${sub.service_name}</td>

                    <%-- 料金（カンマ区切りで表示） --%>
                    <td class="price">
                        ¥ <fmt:formatNumber value="${sub.price}" />
                    </td>

                    <%-- 請求日 --%>
                    <td>${sub.billing_date}</td>

                    <%-- 編集・削除リンク --%>
                    <td>
                        <a href="${pageContext.request.contextPath}/edit?id=${sub.id}"
                           class="edit-link">編集</a>

                        <span style="color: #ccc;">|</span>

                        <%-- 削除時に確認ダイアログ表示 --%>
                        <a href="${pageContext.request.contextPath}/delete?id=${sub.id}"
                           class="delete-link"
                           onclick="return confirm('本当に削除しますか？');">
                           削除
                        </a>
                    </td>
                </tr>
            </c:forEach>

        </tbody>
    </table>

    <%-- 合計金額表示エリア（Controllerで計算した値） --%>
    <div class="total-area">
        合計月額： ¥
        <fmt:formatNumber value="${totalPrice}" />
    </div>

</body>
</html>