<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Créer un compte</title>
    <style>
        body { margin: 0; padding: 32px 16px; background: #f2f5f4; color: #23322c; font-family: Arial, sans-serif; }
        main { max-width: 460px; margin: 5vh auto; padding: 28px; background: #fff; border-top: 4px solid #28745b; }
        h1 { margin-top: 0; font-size: 24px; }
        label { display: block; margin: 18px 0 6px; font-weight: 600; }
        input, button { width: 100%; box-sizing: border-box; padding: 11px; border: 1px solid #cbd5d0; font: inherit; }
        button { margin-top: 22px; background: #28745b; color: #fff; border: 0; cursor: pointer; }
        .message { color: #a32727; }
        a { display: inline-block; margin-top: 16px; color: #28745b; }
    </style>
</head>
<body>
<main>
    <h1>Créer un compte professionnel</h1>
    <% if (request.getAttribute("erreur") != null) { %><p class="message">${erreur}</p><% } %>
    <form action="${pageContext.request.contextPath}/compte/inscription" method="post">
        <label for="email">Courriel</label>
        <input id="email" name="email" type="email" required>
        <label for="mdp">Mot de passe</label>
        <input id="mdp" name="mdp" type="password" required>
        <button type="submit">Créer le compte</button>
    </form>
    <a href="${pageContext.request.contextPath}/">Retour à la connexion</a>
</main>
</body>
</html>