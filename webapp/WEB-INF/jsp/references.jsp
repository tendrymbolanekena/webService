<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Etablissement, model.Parametre, model.Medicament" %>
<%
    List<Etablissement> etablissements = (List<Etablissement>) request.getAttribute("etablissements");
    List<Parametre> parametres = (List<Parametre>) request.getAttribute("parametres");
    List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Données de référence</title>
    <style>
        body { margin: 0; padding: 28px 16px; background: #f2f5f4; color: #23322c; font-family: Arial, sans-serif; }
        main { max-width: 980px; margin: auto; }
        header { display: flex; justify-content: space-between; align-items: center; border-bottom: 1px solid #cbd5d0; }
        .columns { display: grid; grid-template-columns: repeat(auto-fit, minmax(240px, 1fr)); gap: 24px; margin-top: 24px; }
        section { background: white; padding: 20px; border-top: 3px solid #28745b; }
        label { display: block; margin: 14px 0 5px; font-weight: 600; }
        input, button { width: 100%; box-sizing: border-box; padding: 10px; font: inherit; }
        input { border: 1px solid #cbd5d0; }
        button { margin-top: 14px; border: 0; background: #28745b; color: white; cursor: pointer; }
        ul { padding-left: 20px; line-height: 1.8; }
        .notice { color: #28745b; }
        a { color: #28745b; }
    </style>
</head>
<body>
<main>
    <header><h1>Données de référence</h1><a href="${pageContext.request.contextPath}/patient">Liste des patients</a></header>
    <% if (request.getAttribute("message") != null) { %><p class="notice">${message}</p><% } %>
    <div class="columns">
        <section>
            <h2>Établissements</h2>
            <form action="${pageContext.request.contextPath}/etablissement/ajouter" method="post" data-object="Etablissement">
                <label for="etablissement-nom">Nom</label><input id="etablissement-nom" name="nom" required>
                <button type="submit">Ajouter l’établissement</button>
            </form>
            <ul><% if (etablissements != null) for (Etablissement e : etablissements) { %><li><%= e.getNom() %></li><% } %></ul>
        </section>
        <section>
            <h2>Paramètres</h2>
            <form action="${pageContext.request.contextPath}/parametre/ajouter" method="post" data-object="Parametre">
                <label for="parametre-libelle">Libellé</label><input id="parametre-libelle" name="libelle" required>
                <button type="submit">Ajouter le paramètre</button>
            </form>
            <ul><% if (parametres != null) for (Parametre p : parametres) { %><li><%= p.getLibelle() %></li><% } %></ul>
        </section>
        <section>
            <h2>Médicaments</h2>
            <form action="${pageContext.request.contextPath}/medicament/ajouter" method="post" data-object="Medicament">
                <label for="medicament-libelle">Libellé</label><input id="medicament-libelle" name="libelle" required>
                <button type="submit">Ajouter le médicament</button>
            </form>
            <ul><% if (medicaments != null) for (Medicament m : medicaments) { %><li><%= m.getLibelle() %></li><% } %></ul>
        </section>
    </div>
</main>
<script src="${pageContext.request.contextPath}/FrameWork.js"></script>
</body>
</html>