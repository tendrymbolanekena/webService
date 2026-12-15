<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Patient, model.Medicin, model.Personne, model.Etablissement" %>
<%
    Patient patient = (Patient) request.getAttribute("patient");
    Personne patientPersonne = patient == null ? null : patient.getPersonne();
    List<Medicin> medecins = (List<Medicin>) request.getAttribute("medecins");
    List<Etablissement> etablissements = (List<Etablissement>) request.getAttribute("etablissements");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Nouvelle consultation</title>
    <style>
        body { margin: 0; padding: 28px 16px; background: #f2f5f4; color: #23322c; font-family: Arial, sans-serif; }
        main { max-width: 620px; margin: auto; padding: 24px; background: white; border-top: 4px solid #28745b; }
        h1 { margin-top: 0; font-size: 24px; }
        label { display: block; margin: 18px 0 6px; font-weight: 600; }
        select, button { width: 100%; box-sizing: border-box; padding: 11px; font: inherit; }
        select { border: 1px solid #cbd5d0; background: white; }
        button { margin-top: 24px; border: 0; color: white; background: #28745b; cursor: pointer; }
        .error { color: #a32727; }
        a { display: inline-block; margin-top: 16px; color: #28745b; }
    </style>
</head>
<body>
<main>
    <h1>Nouvelle consultation</h1>
    <% if (patient != null) { %><p>Patient : <strong><%= patientPersonne == null ? "-" : patientPersonne.getPrenom() + " " + patientPersonne.getNom() %></strong></p><% } %>
    <% if (request.getAttribute("erreur") != null) { %><p class="error">${erreur}</p><% } %>
    <form action="${pageContext.request.contextPath}/consultation/ajouter" method="post" data-object="Consultation">
        <input type="hidden" name="patientId" value="<%= patient == null ? "" : patient.getId() %>">
        <input type="date" name="daty" value="<%= java.time.LocalDate.now() %>" required>
        <label for="medicinId">Médecin</label>
        <select id="medicinId" name="medicinId" required>
            <option value="">Sélectionner un médecin</option>
            <% if (medecins != null) for (Medicin medecin : medecins) { %>
                <% Personne personneMedecin = medecin.getPersonne(); %>
                <option value="<%= medecin.getId() %>"><%= personneMedecin == null ? "-" : personneMedecin.getPrenom() + " " + personneMedecin.getNom() %></option>
            <% } %>
        </select>
        <label for="etablissementId">Établissement</label>
        <select id="etablissementId" name="etablissementId" required>
            <option value="">Sélectionner un établissement</option>
            <% if (etablissements != null) for (Etablissement etablissement : etablissements) { %>
                <option value="<%= etablissement.getId() %>"><%= etablissement.getNom() %></option>
            <% } %>
        </select>
        <button type="submit">Créer la consultation</button>
    </form>
    <% if (patient != null) { %><a href="${pageContext.request.contextPath}/patient/fiche?id=<%= patient.getId() %>">Retour à la fiche</a><% } %>
</main>
<script src="${pageContext.request.contextPath}/FrameWork.js"></script>
</body>
</html>
