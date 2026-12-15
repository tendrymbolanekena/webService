<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, model.Consultation, model.Patient, model.Medicin, model.Personne, model.Etablissement, model.Parametre, model.ParamConsultationFll, model.Medicament, model.OrdonnanceFll" %>
<%
    Consultation consultation = (Consultation) request.getAttribute("consultation");
    Patient patient = (Patient) request.getAttribute("patient");
    Medicin medecin = (Medicin) request.getAttribute("medecin");
    Personne patientPersonne = patient == null ? null : patient.getPersonne();
    Personne medecinPersonne = medecin == null ? null : medecin.getPersonne();
    Etablissement etablissement = (Etablissement) request.getAttribute("etablissement");
    List<Parametre> parametres = (List<Parametre>) request.getAttribute("parametres");
    List<ParamConsultationFll> valeursParametres = (List<ParamConsultationFll>) request.getAttribute("valeursParametres");
    List<Medicament> medicaments = (List<Medicament>) request.getAttribute("medicaments");
    List<OrdonnanceFll> lignesOrdonnance = (List<OrdonnanceFll>) request.getAttribute("lignesOrdonnance");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Consultation #<%= consultation.getId() %></title>
    <style>
        body { margin: 0; padding: 28px 16px; background: #f2f5f4; color: #23322c; font-family: Arial, sans-serif; }
        main { max-width: 1050px; margin: auto; }
        header { padding-bottom: 16px; border-bottom: 1px solid #cbd5d0; }
        header a, section a { color: #28745b; }
        .summary { line-height: 1.8; }
        .columns { display: grid; grid-template-columns: repeat(auto-fit, minmax(300px, 1fr)); gap: 24px; margin-top: 22px; }
        section { background: white; padding: 20px; border-top: 3px solid #28745b; }
        label { display: block; margin: 14px 0 5px; font-weight: 600; }
        input, select, button { width: 100%; box-sizing: border-box; padding: 10px; font: inherit; }
        input, select { border: 1px solid #cbd5d0; background: white; }
        button { margin-top: 14px; border: 0; background: #28745b; color: white; cursor: pointer; }
        table { width: 100%; margin-top: 16px; border-collapse: collapse; }
        th, td { padding: 9px 5px; text-align: left; border-bottom: 1px solid #e3e9e5; }
        .muted { color: #69766f; }
        .error { padding: 10px 12px; color: #8d2929; background: #fff0ef; border-left: 3px solid #b33a32; }
    </style>
</head>
<body>
<main>
    <header>
        <a href="${pageContext.request.contextPath}/patient/fiche?id=<%= patient.getId() %>">Retour à <%= patientPersonne == null ? "" : patientPersonne.getPrenom() + " " + patientPersonne.getNom() %></a>
        <h1>Consultation #<%= consultation.getId() %></h1>
        <div class="summary">
            Médecin : <strong><%= medecinPersonne == null ? "-" : medecinPersonne.getPrenom() + " " + medecinPersonne.getNom() %></strong><br>
            Établissement : <strong><%= etablissement.getNom() %></strong>
            Date : <strong><%= consultation.getDaty() %></strong>
        </div>
    </header>
    <% if (request.getAttribute("erreur") != null) { %><p class="error">${erreur}</p><% } %>
    <div class="columns">
        <section>
            <h2>Paramètres</h2>
            <form action="${pageContext.request.contextPath}/consultation/parametre/ajouter" method="post" data-object="ParamConsultationFll">
                <input type="hidden" name="consultationId" value="<%= consultation.getId() %>">
                <label for="parametreId">Paramètre</label>
                <select id="parametreId" name="parametreId" required>
                    <option value="">Sélectionner un paramètre</option>
                    <% if (parametres != null) for (Parametre parametre : parametres) { %>
                        <option value="<%= parametre.getId() %>"><%= parametre.getLibelle() %></option>
                    <% } %>
                </select>
                <label for="valeur">Valeur</label>
                <input id="valeur" name="valeur" type="number" step="0.01" required>
                <button type="submit">Ajouter le paramètre</button>
            </form>
            <% if (valeursParametres != null && !valeursParametres.isEmpty()) { %>
                <table><thead><tr><th>Paramètre</th><th>Valeur</th></tr></thead><tbody>
                <% for (ParamConsultationFll valeur : valeursParametres) { %>
                    <tr><td><% if (parametres != null) for (Parametre parametre : parametres) if (parametre.getId().equals(valeur.getParametreId())) { %><%= parametre.getLibelle() %><% } %></td><td><%= valeur.getValeur() %></td></tr>
                <% } %>
                </tbody></table>
            <% } else { %><p class="muted">Aucun paramètre enregistré.</p><% } %>
        </section>
        <section>
            <h2>Ordonnance</h2>
            <form action="${pageContext.request.contextPath}/consultation/ordonnance/ajouter" method="post">
                <input type="hidden" name="consultationId" value="<%= consultation.getId() %>">
                <label for="medicamentId">Médicament</label>
                <select id="medicamentId" name="medicamentId" required>
                    <option value="">Sélectionner un médicament</option>
                    <% if (medicaments != null) for (Medicament medicament : medicaments) { %>
                        <option value="<%= medicament.getId() %>"><%= medicament.getLibelle() %></option>
                    <% } %>
                </select>
                <label for="quantite">Quantité</label><input id="quantite" name="quantite" type="number" min="1" required>
                <label for="posologie">Posologie</label><input id="posologie" name="posologie" required>
                <label for="dateDebut">Date de début</label><input id="dateDebut" name="dateDebut" type="date" required>
                <label for="duree">Durée</label><input id="duree" name="duree" type="number" min="1" required>
                <label for="uniteDuree">Unité de durée</label>
                <select id="uniteDuree" name="uniteDuree" required>
                    <option value="">Sélectionner une unité</option>
                    <option value="JOUR">Jour(s)</option>
                    <option value="SEMAINE">Semaine(s)</option>
                    <option value="MOIS">Mois</option>
                    <option value="ANNEE">Année(s)</option>
                </select>
                <button type="submit">Ajouter à l’ordonnance</button>
            </form>
            <% if (lignesOrdonnance != null && !lignesOrdonnance.isEmpty()) { %>
                <table><thead><tr><th>Médicament</th><th>Quantité</th><th>Posologie</th><th>Date de début</th><th>Durée</th></tr></thead><tbody>
                <% for (OrdonnanceFll ligne : lignesOrdonnance) { %>
                    <% String unite = ligne.getUniteDuree();
                       String uniteAffichee = "JOUR".equals(unite) ? "jour(s)"
                               : "SEMAINE".equals(unite) ? "semaine(s)"
                               : "MOIS".equals(unite) ? "mois"
                               : "ANNEE".equals(unite) ? "année(s)" : unite; %>
                    <tr><td><% if (medicaments != null) for (Medicament medicament : medicaments) if (medicament.getId().equals(ligne.getMedicamentId())) { %><%= medicament.getLibelle() %><% } %></td><td><%= ligne.getQuantite() %></td><td><%= ligne.getPosologie() %></td><td><%= ligne.getDateDebut() %></td><td><%= ligne.getDuree() %> <%= uniteAffichee %></td></tr>
                <% } %>
                </tbody></table>
            <% } else { %><p class="muted">Aucun médicament prescrit.</p><% } %>
        </section>
    </div>
</main>
<script src="${pageContext.request.contextPath}/FrameWork.js"></script>
</body>
</html>
