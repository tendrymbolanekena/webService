<?php

$id = $patient_id ?? null;

// 2. Appel de l'API Java
$url = "http://192.168.1.72:8080/test/cpl/all?patientId=" . urlencode((string)$id);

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

$unitesDuree = [
    'JOUR' => 'jour(s)',
    'SEMAINE' => 'semaine(s)',
    'MOIS' => 'mois',
    'ANNEE' => 'année(s)',
];

?>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dossier médical du patient</title>

    <style>
        :root {
            --bg: #f4f6f9;
            --card: #ffffff;
            --primary: #1769aa;
            --primary-soft: #edf3f8;
            --text: #1f2937;
            --muted: #6b7280;
            --border: #e5e7eb;
        }

        * {
            box-sizing: border-box;
        }

        body {
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Arial, sans-serif;
            background: var(--bg);
            color: var(--text);
            margin: 0;
            padding: 14px;
            font-size: 15px;
            line-height: 1.45;
        }

        .container {
            max-width: 1000px;
            margin: 0 auto;
        }

        .page-header {
            margin-bottom: 16px;
        }

        h1 {
            font-size: 1.35rem;
            margin: 0;
            color: var(--text);
        }

        .consultation {
            background: var(--card);
            padding: 16px;
            margin-bottom: 16px;
            border-radius: 12px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
            border: 1px solid var(--border);
        }

        .consultation-header {
            display: flex;
            flex-wrap: wrap;
            justify-content: space-between;
            align-items: center;
            gap: 8px;
            margin-bottom: 12px;
        }

        h2 {
            font-size: 1.1rem;
            color: var(--primary);
            margin: 0;
        }

        .date-badge {
            background: var(--primary-soft);
            color: var(--primary);
            font-size: 0.85rem;
            font-weight: 600;
            padding: 4px 10px;
            border-radius: 999px;
        }

        .meta-grid {
            display: grid;
            grid-template-columns: 1fr;
            gap: 8px;
            background: #f9fafb;
            padding: 12px;
            border-radius: 8px;
            border: 1px solid var(--border);
            margin-bottom: 14px;
        }

        .info {
            font-size: 0.92rem;
            word-break: break-word;
        }

        .info strong {
            color: #374151;
        }

        h3 {
            font-size: 1rem;
            color: #111827;
            border-bottom: 1px solid var(--border);
            padding-bottom: 6px;
            margin: 16px 0 10px;
        }

        .table-responsive {
            width: 100%;
            overflow-x: auto;
            -webkit-overflow-scrolling: touch;
            border: 1px solid var(--border);
            border-radius: 8px;
        }

        table {
            width: 100%;
            min-width: 520px;
            border-collapse: collapse;
        }

        table.compact-table {
            min-width: 280px;
        }

        th, td {
            padding: 10px 12px;
            border-bottom: 1px solid var(--border);
            text-align: left;
            font-size: 0.88rem;
            white-space: nowrap;
        }

        td.wrap {
            white-space: normal;
            min-width: 140px;
        }

        tr:last-child td {
            border-bottom: none;
        }

        th {
            background: var(--primary-soft);
            color: #1e3a5f;
            font-weight: 600;
        }

        .empty {
            color: var(--muted);
            font-style: italic;
            font-size: 0.9rem;
            margin: 8px 0;
        }

        @media (min-width: 640px) {
            body {
                padding: 24px;
                font-size: 16px;
            }

            h1 {
                font-size: 1.65rem;
            }

            .consultation {
                padding: 20px;
                margin-bottom: 20px;
            }

            h2 {
                font-size: 1.25rem;
            }

            .meta-grid {
                grid-template-columns: repeat(3, 1fr);
                gap: 12px;
            }

            th, td {
                font-size: 0.95rem;
                white-space: normal;
            }

            table {
                min-width: 0;
            }
        }
    </style>
</head>

<body>

<div class="container">

    <div class="page-header">
        <h1>Dossier médical du patient #<?= htmlspecialchars((string)$id) ?></h1>
    </div>

    <?php if (empty($consultations)): ?>

        <div class="consultation">
            <p class="empty">Aucune consultation trouvée.</p>
        </div>

    <?php else: ?>

        <?php foreach ($consultations as $consultation): ?>

            <div class="consultation">

                <div class="consultation-header">
                    <h2>Consultation #<?= htmlspecialchars((string)($consultation['id'] ?? '')) ?></h2>
                    <?php if (!empty($consultation['daty'])): ?>
                        <span class="date-badge"><?= htmlspecialchars((string)$consultation['daty']) ?></span>
                    <?php endif; ?>
                </div>

                <div class="meta-grid">
                    <div class="info">
                        <strong>Médecin :</strong><br>
                        <?= htmlspecialchars((string)($consultation['medicin'] ?? '')) ?>
                    </div>

                    <div class="info">
                        <strong>Établissement :</strong><br>
                        <?= htmlspecialchars((string)($consultation['etablissement'] ?? '')) ?>
                    </div>

                    <div class="info">
                        <strong>Patient ID :</strong><br>
                        <?= htmlspecialchars((string)($consultation['patientId'] ?? '')) ?>
                    </div>
                </div>

                <!-- MEDICAMENTS -->
                <h3>Médicaments prescrits</h3>

                <?php if (!empty($consultation['lignes'])): ?>

                    <div class="table-responsive">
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
                                <?php
                                    $uniteRaw = $ligne['uniteDuree'] ?? '';
                                    $uniteDuree = $unitesDuree[$uniteRaw] ?? $uniteRaw;
                                ?>
                                <tr>
                                    <td class="wrap"><?= htmlspecialchars((string)($ligne['medicament'] ?? '')) ?></td>
                                    <td><?= htmlspecialchars((string)($ligne['quantite'] ?? '')) ?></td>
                                    <td class="wrap"><?= htmlspecialchars((string)($ligne['posologie'] ?? '')) ?></td>
                                    <td><?= htmlspecialchars((string)($ligne['dateDebut'] ?? '')) ?></td>
                                    <td><?= htmlspecialchars((string)($ligne['duree'] ?? '')) ?> <?= htmlspecialchars((string)$uniteDuree) ?></td>
                                </tr>

                            <?php endforeach; ?>

                            </tbody>
                        </table>
                    </div>

                <?php else: ?>

                    <p class="empty">Aucun médicament prescrit.</p>

                <?php endif; ?>


                <!-- PARAMETRES -->
                <h3>Paramètres médicaux</h3>

                <?php if (!empty($consultation['parametres'])): ?>

                    <div class="table-responsive">
                        <table class="compact-table">
                            <thead>
                                <tr>
                                    <th>Paramètre</th>
                                    <th>Valeur</th>
                                </tr>
                            </thead>

                            <tbody>

                            <?php foreach ($consultation['parametres'] as $parametre): ?>

                                <tr>
                                    <td class="wrap"><?= htmlspecialchars((string)($parametre['parametre'] ?? '')) ?></td>
                                    <td><?= htmlspecialchars((string)($parametre['valeur'] ?? '')) ?></td>
                                </tr>

                            <?php endforeach; ?>

                            </tbody>
                        </table>
                    </div>

                <?php else: ?>

                    <p class="empty">Aucun paramètre médical.</p>

                <?php endif; ?>

            </div>

        <?php endforeach; ?>

    <?php endif; ?>

</div>

</body>
</html>