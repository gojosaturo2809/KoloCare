<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Inscription patient - KoloCare</title>
</head>
<body class="flex items-center justify-center p-4">
<main class="glass-card w-full max-w-2xl p-5 sm:p-8">
    <div class="mb-6 flex items-center justify-between">
        <div>
            <h1 class="text-xl font-bold">Inscription dossier patient</h1>
            <p class="text-xs text-slate-500">Compte, identité, coordonnées et création du dossier</p>
        </div>
        <a href="${pageContext.request.contextPath}/login" class="text-xs font-semibold text-[#157f8c]">← Connexion</a>
    </div>

    <div class="mb-7 grid grid-cols-4 gap-2 text-center text-[11px] font-semibold text-slate-500">
        <span id="label-1" class="text-[#157f8c]">1. Compte</span>
        <span id="label-2">2. Identité</span>
        <span id="label-3">3. Coordonnées</span>
        <span id="label-4">4. Validation</span>
    </div>
    <div class="mb-7 h-2 rounded-full bg-white/60 p-0.5">
        <div id="progress" class="h-full rounded-full bg-[#157f8c] transition-all" style="width:25%"></div>
    </div>

    <% if (request.getAttribute("error") != null) { %>
        <div class="mb-4 rounded-xl bg-red-50 px-4 py-3 text-sm text-red-700">${error}</div>
    <% } %>

    <form id="patient-wizard" action="${pageContext.request.contextPath}/register" method="post" class="space-y-4">
        <section id="step-1" class="space-y-4">
            <h2 class="font-bold">Création du compte utilisateur</h2>
            <label class="block text-sm font-semibold">Adresse email *
                <input class="glass-input mt-2" type="email" name="user.username" id="user-email" required>
            </label>
            <div class="grid gap-4 sm:grid-cols-2">
                <label class="text-sm font-semibold">Mot de passe *
                    <input class="glass-input mt-2" type="password" name="user.password" id="password" minlength="6" required>
                </label>
                <label class="text-sm font-semibold">Confirmer le mot de passe *
                    <input class="glass-input mt-2" type="password" name="confirmPassword" id="confirm-password" minlength="6" required>
                </label>
            </div>
            <input type="hidden" name="user.role" value="patient">
            <div class="flex justify-end pt-2">
                <button type="button" onclick="nextStep(1)" class="rounded-full bg-[#157f8c] px-6 py-3 text-sm font-bold text-white">Suivant : identité →</button>
            </div>
        </section>

        <section id="step-2" class="hidden space-y-4">
            <h2 class="font-bold">Identité civile</h2>
            <label class="block text-sm font-semibold">Numéro CIN *
                <input class="glass-input mt-2" name="patient.cin" maxlength="100" required>
            </label>
            <div class="grid gap-4 sm:grid-cols-2">
                <label class="text-sm font-semibold">Nom *
                    <input class="glass-input mt-2" name="patient.nom" maxlength="100" required>
                </label>
                <label class="text-sm font-semibold">Prénoms *
                    <input class="glass-input mt-2" name="patient.prenoms" maxlength="150" required>
                </label>
            </div>
            <div class="flex justify-between pt-2">
                <button type="button" onclick="showStep(1)" class="rounded-full border border-white/80 px-5 py-2.5 text-sm font-semibold">← Précédent</button>
                <button type="button" onclick="nextStep(2)" class="rounded-full bg-[#157f8c] px-6 py-3 text-sm font-bold text-white">Suivant : coordonnées →</button>
            </div>
        </section>

        <section id="step-3" class="hidden space-y-4">
            <h2 class="font-bold">Profil et coordonnées</h2>
            <div class="grid gap-4 sm:grid-cols-2">
                <label class="text-sm font-semibold">Date de naissance *
                    <input class="glass-input mt-2" type="date" name="patient.dateNaissance" required>
                </label>
                <label class="text-sm font-semibold">Sexe *
                    <select class="glass-input mt-2" name="patient.sexeId" required>
                        <option value="1">Masculin</option>
                        <option value="2">Féminin</option>
                        <option value="3">Autre</option>
                    </select>
                </label>
                <label class="text-sm font-semibold">Téléphone *
                    <input class="glass-input mt-2" type="tel" name="patient.telephone" required>
                </label>
                <label class="text-sm font-semibold">Adresse complète *
                    <input class="glass-input mt-2" name="patient.adresse" required>
                </label>
            </div>
            <div class="flex justify-between pt-2">
                <button type="button" onclick="showStep(2)" class="rounded-full border border-white/80 px-5 py-2.5 text-sm font-semibold">← Précédent</button>
                <button type="button" onclick="showStep(4)" class="rounded-full bg-[#157f8c] px-6 py-3 text-sm font-bold text-white">Vérifier les informations ✓</button>
            </div>
        </section>

        <section id="step-4" class="hidden space-y-5">
            <div class="text-center">
                <span class="rounded-full bg-emerald-100 px-3 py-1 text-xs font-bold text-emerald-700">Dossier prêt à être créé</span>
                <h2 class="mt-3 text-lg font-bold">Récapitulatif du dossier patient</h2>
            </div>
            <div class="glass-card grid gap-3 p-5 text-sm sm:grid-cols-2">
                <div><span class="text-slate-500">Email :</span> <b id="summary-email"></b></div>
                <div><span class="text-slate-500">CIN :</span> <b id="summary-cin"></b></div>
                <div><span class="text-slate-500">Identité :</span> <b id="summary-name"></b></div>
                <div><span class="text-slate-500">Téléphone :</span> <b id="summary-phone"></b></div>
            </div>
            <div class="flex justify-between">
                <button type="button" onclick="showStep(3)" class="rounded-full border border-white/80 px-5 py-2.5 text-sm font-semibold">← Modifier</button>
                <button type="submit" class="rounded-full bg-[#157f8c] px-6 py-3 text-sm font-bold text-white">Créer mon compte patient</button>
            </div>
        </section>
    </form>
</main>
<script>
function showStep(step) {
    for (let i = 1; i <= 4; i++) {
        document.getElementById("step-" + i).classList.toggle("hidden", i !== step);
        document.getElementById("label-" + i).classList.toggle("text-[#157f8c]", i === step);
    }
    document.getElementById("progress").style.width = (step * 25) + "%";
    if (step === 4) {
        const form = document.getElementById("patient-wizard");
        document.getElementById("summary-email").textContent = form.elements["user.username"].value;
        document.getElementById("summary-cin").textContent = form.elements["patient.cin"].value;
        document.getElementById("summary-name").textContent = form.elements["patient.nom"].value + " " + form.elements["patient.prenoms"].value;
        document.getElementById("summary-phone").textContent = form.elements["patient.telephone"].value;
    }
}
function nextStep(current) {
    const section = document.getElementById("step-" + current);
    if (!section.querySelectorAll(":invalid").length) showStep(current + 1);
    else section.querySelector(":invalid").reportValidity();
}
</script>
</body>
</html>
