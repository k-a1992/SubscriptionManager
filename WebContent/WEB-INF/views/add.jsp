<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%-- =========================================
     サブスクリプション新規登録画面
     入力されたデータをControllerへ送信し、
     データベースへ登録するフォーム
     ========================================= --%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>新規登録</title>

    <%-- 共通CSSの読み込み --%>
    <link rel="stylesheet" type="text/css"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <%-- 画面タイトル --%>
    <h1>サブスク新規登録</h1>

    <%-- 入力フォーム全体 --%>
    <div class="form-container">

        <%-- insert処理へPOST送信 --%>
        <form action="${pageContext.request.contextPath}/insert"
              method="post">

            <%-- サービス名入力欄 --%>
            <div class="field">
                <label>サービス名：</label>
                <input type="text"
                       name="service_name"
                       required>
            </div>

            <%-- 月額料金入力欄 --%>
            <div class="field">
                <label>月額料金：</label>
                <input type="number"
                       name="price"
                       required>
            </div>

            <%-- 更新日入力欄 --%>
            <div class="field">
                <label>更新日：</label>
                <input type="date"
                       name="billing_date"
                       required>
            </div>

            <%-- 登録ボタン --%>
            <button type="submit" class="btn-save">
                登録する
            </button>

            <%-- 一覧画面へ戻るリンク --%>
            <a href="${pageContext.request.contextPath}/list"
               class="cancel-link">
               戻る
            </a>

        </form>
    </div>

</body>
</html>