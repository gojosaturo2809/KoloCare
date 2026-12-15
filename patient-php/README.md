# Fiche patient PHP

Cette application est la destination du QR code patient. Elle appelle l’API Spring et n’affiche pas le QR code.

## Démarrage

Depuis le dossier `patient-php` :

```bash
php -S localhost:8000
```

URL appelée par le QR code : `http://localhost:8000/patient.php?id=ID_PATIENT`

L’API Spring utilisée par défaut est :
`http://localhost:8080/dev/api/patient?id=ID_PATIENT`

Pour la modifier :

```bash
KOLOCARE_API_URL=http://localhost:8080/dev/api/patient php -S localhost:8000
```
