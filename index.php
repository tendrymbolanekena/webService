
<?php

// 1. Récupération de l'ID du patient
$id = $_GET['id'] ?? null;

if (!$id || !ctype_digit($id)) {
    http_response_code(400);
    die("Identifiant du patient invalide.raz" . $id);
}

// 2. Appel de l'API Java
$url = "http://192.168.1.72:8080/test/cpl/all?patientId=" . $id;

$ch = curl_init();

curl_setopt_array($ch, [
    CURLOPT_URL => $url,
    CURLOPT_RETURNTRANSFER => true,
    CURLOPT_TIMEOUT => 15,
    CURLOPT_HTTPHEADER => [
        "Accept: application/json"
    ]
]);

$response = curl_exec($ch);
$error = curl_error($ch);
$status = curl_getinfo($ch, CURLINFO_HTTP_CODE);

curl_close($ch);

if ($response === false) {
    die("Erreur API : " . htmlspecialchars($error));
}

if ($status !== 200) {
    die("Erreur HTTP de l'API : " . $status);
}

// 3. Conversion JSON en tableau PHP
$consultations = json_decode($response, true);

if (!is_array($consultations)) {
    die("Réponse JSON invalide.");
}

?>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dossier médical du patient</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f9;
            margin: 0;
            padding: 25px;
        }

        .container {
            max-width: 1000px;
            margin: auto;
        }

        .consultation {
            background: white;
            padding: 20px;
            margin-bottom: 20px;
            border-radius: 10px;
            box-shadow: 0 2px 8px #ddd;
        }

        h2 {
            color: #1769aa;
        }

        h3 {
            border-bottom: 1px solid #ddd;
            padding-bottom: 8px;
        }

        .info {
            margin: 8px 0;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 10px;
        }

        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #edf3f8;
        }

        .empty {
            color: #888;
            font-style: italic;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Dossier médical du patient #<?= htmlspecialchars($id) ?></h1>

    <?php if (empty($consultations)): ?>

        <p class="empty">Aucune consultation trouvée.</p>

    <?php else: ?>

        <?php foreach ($consultations as $consultation): ?>

            <div class="consultation">

                <h2>Consultation #<?= htmlspecialchars((string)$consultation['id']) ?></h2>

                <div class="info">
                    <strong>Médecin :</strong>
                    <?= htmlspecialchars($consultation['medicin'] ?? '') ?>
                </div>

                <div class="info">
                    <strong>Établissement :</strong>
                    <?= htmlspecialchars($consultation['etablissement'] ?? '') ?>
                </div>

                <div class="info">
                    <strong>Patient ID :</strong>
                    <?= htmlspecialchars((string)($consultation['patientId'] ?? '')) ?>
                </div>

                <!-- MEDICAMENTS -->
                <h3>Médicaments prescrits</h3>

                <?php if (!empty($consultation['lignes'])): ?>

                    <table>
                        <thead>
                            <tr>
                                <th>Médicament</th>
                                <th>Quantité</th>
                                <th>Posologie</th>
                                <th>Date début</th>
                                <th>Durée</th>
                            </tr>
                        </thead>

                        <tbody>

                        <?php foreach ($consultation['lignes'] as $ligne): ?>

                            <tr>
                                <td><?= htmlspecialchars($ligne['medicament'] ?? '') ?></td>
                                <td><?= htmlspecialchars((string)($ligne['quantite'] ?? '')) ?></td>
                                <td><?= htmlspecialchars($ligne['posologie'] ?? '') ?></td>
                                <td><?= htmlspecialchars($ligne['dateDebut'] ?? '') ?></td>
                                <?php
                                    $unitesDuree = [
                                        'JOUR' => 'jour(s)',
                                        'SEMAINE' => 'semaine(s)',
                                        'MOIS' => 'mois',
                                        'ANNEE' => 'année(s)',
                                    ];
                                    $uniteDuree = $unitesDuree[$ligne['uniteDuree'] ?? '']
                                        ?? ($ligne['uniteDuree'] ?? '');
                                ?>
                                <td><?= htmlspecialchars((string)($ligne['duree'] ?? '')) ?> <?= htmlspecialchars($uniteDuree) ?></td>
                            </tr>

                        <?php endforeach; ?>

                        </tbody>
                    </table>

                <?php else: ?>

                    <p class="empty">Aucun médicament prescrit.</p>

                <?php endif; ?>


                <!-- PARAMETRES -->
                <h3>Paramètres médicaux</h3>

                <?php if (!empty($consultation['parametres'])): ?>

                    <table>
                        <thead>
                            <tr>
                                <th>Paramètre</th>
                                <th>Valeur</th>
                            </tr>
                        </thead>

                        <tbody>

                        <?php foreach ($consultation['parametres'] as $parametre): ?>

                            <tr>
                                <td><?= htmlspecialchars($parametre['parametre'] ?? '') ?></td>
                                <td><?= htmlspecialchars((string)($parametre['valeur'] ?? '')) ?></td>
                            </tr>

                        <?php endforeach; ?>

                        </tbody>
                    </table>

                <?php else: ?>

                    <p class="empty">Aucun paramètre médical.</p>

                <?php endif; ?>

            </div>

        <?php endforeach; ?>

    <?php endif; ?>

</div>

</body>
</html>
