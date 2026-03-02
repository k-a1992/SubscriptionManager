<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%-- =========================================
     サブスクリプション編集画面
     Controllerから受け取った1件のデータを表示し、
     更新処理を行うフォーム
     ========================================= --%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>サブスク編集</title>

<%-- 共通CSS読み込み --%>
<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <%-- 画面タイトル --%>
    <h1 style="text-align: center;">サブスク編集</h1>

    <%-- 入力フォーム全体 --%>
    <div class="form-container">

        <%-- update処理へPOST送信 --%>
        <form action="${pageContext.request.contextPath}/update" method="post">

            <%-- 更新対象ID（画面には表示しない） --%>
            <input type="hidden" name="id" value="${sub.id}">

            <%-- サービス名入力欄 --%>
            <div class="field">
                <label>サービス名</label>
                <input type="text"
                       name="service_name"
                       value="${sub.service_name}"
                       required>
            </div>

            <%-- 月額料金入力欄 --%>
            <div class="field">
                <label>月額料金 (¥)</label>
                <input type="number"
                       name="price"
                       value="${sub.price}"
                       required>
            </div>

            <%-- 更新日入力欄 --%>
            <div class="field">
                <label>更新日</label>
                <input type="date"
                       name="billing_date"
                       value="${sub.billing_date}"
                       required>
            </div>

            <%-- 更新ボタン --%>
            <button type="submit" class="btn-save">
                内容を更新する
            </button>

            <%-- 一覧画面へ戻るリンク --%>
            <a href="${pageContext.request.contextPath}/list"
               class="cancel-link">
               キャンセルして戻る
            </a>

        </form>
    </div>

</body>
</html>