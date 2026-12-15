<?php
declare(strict_types=1);

$patientId = filter_input(INPUT_GET, 'id', FILTER_VALIDATE_INT);
$apiBaseUrl = getenv('KOLOCARE_API_URL') ?: 'http://localhost:8080/dev/api/patient';
$error = null;
$fiche = null;

if (!$patientId || $patientId < 1) {
    $error = 'Identifiant patient invalide.';
} else {
    $apiUrl = $apiBaseUrl . '?id=' . rawurlencode((string) $patientId);
    $context = stream_context_create([
        'http' => [
            'method' => 'GET',
            'timeout' => 8,
            'header' => "Accept: application/json\r\n",
        ],
    ]);
    $json = @file_get_contents($apiUrl, false, $context);
    $fiche = $json === false ? null : json_decode($json, true);
    if (!is_array($fiche) || isset($fiche['error'])) {
        $error = $fiche['error'] ?? 'La fiche patient est indisponible.';
    }
}

function e(mixed $value): string {
    return htmlspecialchars((string) ($value ?? '-'), ENT_QUOTES, 'UTF-8');
}

function dateValue(mixed $value): string {
    if (!$value) return '-';
    $timestamp = strtotime((string) $value);
    return $timestamp === false ? (string) $value : date('d/m/Y H:i', $timestamp);
}

$patient = $fiche['patient'] ?? [];
$consultations = $fiche['consultations'] ?? [];
?>
<!doctype html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche patient - KoloCare</title>
    <style>
        :root { color-scheme: light; --primary: #157f8c; --ink: #18272c; --muted: #64748b; --card: rgba(255,255,255,.82); }
        * { box-sizing: border-box; }
        body { margin: 0; min-height: 100vh; padding: 28px 16px; font-family: Arial, sans-serif; color: var(--ink); background: linear-gradient(135deg,#d5ece7,#e8e0f2 55%,#d6edf1); }
        .container { max-width: 1100px; margin: auto; }
        .header, .card { background: var(--card); border: 1px solid rgba(255,255,255,.8); border-radius: 22px; box-shadow: 0 14px 35px rgba(24,39,44,.1); }
        .header { padding: 28px; margin-bottom: 18px; }
        h1, h2, h3 { margin-top: 0; } h1 { margin-bottom: 8px; } h2 { color: var(--primary); }
        .muted { color: var(--muted); } .grid { display: grid; gap: 16px; grid-template-columns: repeat(auto-fit,minmax(210px,1fr)); }
        .card { padding: 22px; margin-bottom: 18px; } .field { padding: 13px; border-radius: 14px; background: rgba(255,255,255,.62); }
        .label { display: block; color: var(--muted); font-size: 12px; margin-bottom: 5px; } .value { font-weight: 600; }
        table { width: 100%; border-collapse: collapse; font-size: 14px; } th, td { padding: 11px 9px; text-align: left; border-bottom: 1px solid #dbe4e7; vertical-align: top; } th { color: var(--muted); }
        .consultation { margin-top: 18px; padding-top: 18px; border-top: 1px solid #dbe4e7; } .badge { display: inline-block; padding: 5px 9px; border-radius: 99px; background: #d9f1ed; color: #11636d; font-size: 12px; }
        .error { max-width: 650px; margin: 50px auto; text-align: center; background: #fff; border-radius: 20px; padding: 35px; color: #a33; }
        @media (max-width: 700px) { body { padding: 14px 10px; } .header, .card { padding: 17px; border-radius: 16px; } table { min-width: 720px; } .scroll { overflow-x: auto; } }
    </style>
</head>
<body>
<main class="container">
<?php if ($error !== null): ?>
    <section class="error"><h1>Fiche indisponible</h1><p><?= e($error) ?></p></section>
<?php else: ?>
    <header class="header">
        <p class="muted">KoloCare · Dossier médical</p>
        <h1><?= e($patient['prenoms'] ?? '') ?> <?= e($patient['nom'] ?? '') ?></h1>
        <p class="muted">Identifiant patient : <?= e($patient['id'] ?? $patientId) ?></p>
    </header>
    <section class="card">
        <h2>Informations personnelles</h2>
        <div class="grid">
            <div class="field"><span class="label">CIN</span><span class="value"><?= e($patient['cin'] ?? null) ?></span></div>
            <div class="field"><span class="label">Date de naissance</span><span class="value"><?= e($patient['dateNaissance'] ?? null) ?></span></div>
            <div class="field"><span class="label">Email</span><span class="value"><?= e($patient['email'] ?? null) ?></span></div>
            <div class="field"><span class="label">Téléphone</span><span class="value"><?= e($patient['telephone'] ?? null) ?></span></div>
            <div class="field"><span class="label">Adresse</span><span class="value"><?= e($patient['adresse'] ?? null) ?></span></div>
        </div>
    </section>
    <section class="card">
        <h2>Historique des consultations</h2>
        <?php if (!$consultations): ?><p class="muted">Aucune consultation enregistrée.</p><?php endif; ?>
        <?php foreach ($consultations as $consultation): ?>
            <article class="consultation">
                <h3><?= e(dateValue($consultation['dateConsultation'] ?? null)) ?> <span class="badge"><?= e($consultation['statut'] ?? null) ?></span></h3>
                <p><strong>Motif :</strong> <?= e($consultation['motif'] ?? null) ?></p>
                <p><strong>Observations :</strong> <?= e($consultation['observations'] ?? null) ?></p>
                <p><strong>Médecin :</strong> <?= e(($consultation['medecin']['prenom'] ?? '') . ' ' . ($consultation['medecin']['nom'] ?? '-')) ?> · <strong>Établissement :</strong> <?= e($consultation['etablissement']['nom'] ?? null) ?></p>
                <?php if (!empty($consultation['parametres'])): ?>
                    <h3>Paramètres mesurés</h3><div class="scroll"><table><thead><tr><th>Paramètre</th><th>Valeur</th><th>Date</th><th>Commentaire</th></tr></thead><tbody>
                    <?php foreach ($consultation['parametres'] as $parameter): ?><tr><td><?= e($parameter['nom'] ?? null) ?></td><td><?= e($parameter['valeurNumerique'] ?? $parameter['valeurTexte'] ?? null) ?> <?= e($parameter['unite'] ?? null) ?></td><td><?= e(dateValue($parameter['dateMesure'] ?? null)) ?></td><td><?= e($parameter['commentaire'] ?? null) ?></td></tr><?php endforeach; ?>
                    </tbody></table></div>
                <?php endif; ?>
                <?php foreach (($consultation['ordonnances'] ?? []) as $prescription): ?>
                    <h3>Ordonnance du <?= e(dateValue($prescription['dateCreation'] ?? null)) ?></h3>
                    <p><strong>Validité :</strong> <?= e($prescription['dateValidite'] ?? null) ?> · <strong>Statut :</strong> <?= e($prescription['statut'] ?? null) ?></p>
                    <div class="scroll"><table><thead><tr><th>Médicament</th><th>Posologie</th><th>Durée</th><th>Voie</th><th>Instructions</th></tr></thead><tbody>
                    <?php foreach (($prescription['lignes'] ?? []) as $line): ?><tr><td><?= e($line['medicament'] ?? null) ?></td><td><?= e(trim(($line['dose'] ?? '') . ' ' . ($line['uniteDose'] ?? '') . ' · ' . ($line['frequence'] ?? ''))) ?></td><td><?= e(trim(($line['duree'] ?? '') . ' ' . ($line['uniteDuree'] ?? ''))) ?></td><td><?= e($line['voieAdministration'] ?? null) ?></td><td><?= e($line['instructions'] ?? null) ?></td></tr><?php endforeach; ?>
                    </tbody></table></div>
                <?php endforeach; ?>
            </article>
        <?php endforeach; ?>
    </section>
<?php endif; ?>
</main>
</body>
</html>
