<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head><%@ include file="../layout/head.jspf" %><title>Nouvelle consultation - KoloCare</title></head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <%@ include file="../layout/sidebar.jspf" %>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <div class="mb-6"><p class="text-sm text-slate-500">Suivi médical</p><h1 class="text-2xl font-bold">Nouvelle consultation</h1></div>
        <c:if test="${not empty error}"><div class="mb-4 rounded-xl bg-red-50 px-4 py-3 text-sm text-red-700">${error}</div></c:if>
        <form action="${pageContext.request.contextPath}/consultations/save" method="post" class="space-y-6">
            <section class="glass-card grid gap-4 p-5 md:grid-cols-3">
                <label class="text-sm font-semibold">Patient<select class="glass-input mt-2" name="idPatient" required><option value="">Sélectionner</option><c:forEach var="patient" items="${patients}"><option value="${patient.id}" ${consultation.idPatient == patient.id ? 'selected' : ''}>${patient.nom} ${patient.prenoms}</option></c:forEach></select></label>
                <label class="text-sm font-semibold">Médecin<select class="glass-input mt-2" name="idMedecin" required><option value="">Sélectionner</option><c:forEach var="medecin" items="${medecins}"><option value="${medecin.idMedecin}">${medecin.nom} ${medecin.prenom}</option></c:forEach></select></label>
                <label class="text-sm font-semibold">Établissement<select class="glass-input mt-2" name="idEtablissement" required><option value="">Sélectionner</option><c:forEach var="etablissement" items="${etablissements}"><option value="${etablissement.idEtablissement}">${etablissement.nom}</option></c:forEach></select></label>
                <label class="text-sm font-semibold md:col-span-3">Motif<textarea class="glass-input mt-2" name="motif" rows="2">${consultation.motif}</textarea></label>
                <label class="text-sm font-semibold md:col-span-3">Observations<textarea class="glass-input mt-2" name="observations" rows="3">${consultation.observations}</textarea></label>
            </section>

            <section class="glass-card p-5">
                <h2 class="mb-4 text-lg font-bold">Paramètres mesurés</h2>
                <div class="overflow-x-auto"><table class="w-full text-left text-sm"><thead><tr><th class="p-2">Paramètre</th><th class="p-2">Valeur</th><th class="p-2">Commentaire</th></tr></thead><tbody>
                <c:forEach var="parametre" items="${parametres}"><tr><td class="p-2"><input type="hidden" name="parametreIds" value="${parametre.idParametre}">${parametre.nom} (${parametre.unite})</td><td class="p-2"><c:choose><c:when test="${parametre.typeValeur == 'NUMERIQUE'}"><input class="glass-input" type="number" step="any" name="valeursNumeriques"></c:when><c:otherwise><input class="glass-input" name="valeursTextes"></c:otherwise></c:choose></td><td class="p-2"><input class="glass-input" name="commentaires"></td></tr></c:forEach>
                </tbody></table></div>
            </section>

            <section class="glass-card p-5">
                <div class="mb-4 flex items-center justify-between"><h2 class="text-lg font-bold">Ordonnance</h2><button type="button" onclick="addPrescriptionRow()" class="rounded-lg border border-[#157f8c] px-3 py-2 text-sm font-semibold text-[#157f8c]">+ Ajouter un médicament</button></div>
                <div class="overflow-x-auto"><table class="w-full min-w-[1100px] text-left text-sm"><thead><tr><th class="p-2">Médicament</th><th class="p-2">Dosage</th><th class="p-2">Dose</th><th class="p-2">Unité</th><th class="p-2">Fréquence *</th><th class="p-2">Durée</th><th class="p-2">Unité durée</th><th class="p-2">Quantité</th><th class="p-2">Voie</th><th class="p-2">Moment</th><th class="p-2">Instructions</th><th></th></tr></thead><tbody id="prescription-lines"></tbody></table></div>
                <div class="mt-4 grid gap-4 md:grid-cols-2"><label class="text-sm font-semibold">Validité<input class="glass-input mt-2" type="date" name="dateValidite"></label><label class="text-sm font-semibold">Observations<textarea class="glass-input mt-2" name="ordonnanceObservations" rows="2"></textarea></label></div>
            </section>
            <div class="flex gap-3"><button class="rounded-xl bg-[#157f8c] px-5 py-3 font-semibold text-white">Enregistrer la consultation</button><a href="${pageContext.request.contextPath}/consultations" class="rounded-xl border border-white/80 px-5 py-3 font-semibold">Annuler</a></div>
        </form>
    </main>
</div>
<template id="prescription-template"><tr><td class="p-2"><select class="glass-input" name="medicamentIds"><option value="">Choisir</option><c:forEach var="medicament" items="${medicaments}"><option value="${medicament.idMedicament}">${medicament.nom} ${medicament.dosageReference}</option></c:forEach></select></td><td class="p-2"><input class="glass-input" name="dosages"></td><td class="p-2"><input class="glass-input" type="number" step="any" name="doses"></td><td class="p-2"><input class="glass-input" name="unitesDoses" placeholder="mg"></td><td class="p-2"><input class="glass-input" name="frequences" placeholder="2 fois/jour"></td><td class="p-2"><input class="glass-input" type="number" name="durees"></td><td class="p-2"><input class="glass-input" name="unitesDurees" placeholder="jours"></td><td class="p-2"><input class="glass-input" type="number" step="any" name="quantites"></td><td class="p-2"><input class="glass-input" name="voies"></td><td class="p-2"><input class="glass-input" name="moments"></td><td class="p-2"><input class="glass-input" name="instructions"></td><td class="p-2"><button type="button" onclick="this.closest('tr').remove()" class="text-red-600">Supprimer</button></td></tr></template>
<script>function addPrescriptionRow(){document.getElementById('prescription-lines').appendChild(document.getElementById('prescription-template').content.cloneNode(true));} addPrescriptionRow();</script>
</body>
</html>
