<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Patient - KoloCare</title>
</head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <%@ include file="../layout/sidebar.jspf" %>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <div class="mb-6">
            <p class="text-sm text-slate-500">Administration</p>
            <h1 class="text-2xl font-bold">${patient.id > 0 ? 'Modifier le patient' : 'Nouveau patient'}</h1>
        </div>
        <% if (request.getAttribute("error") != null) { %>
            <div class="mb-4 rounded-xl bg-red-50 px-4 py-3 text-sm text-red-700">${error}</div>
        <% } %>
        <form action="${pageContext.request.contextPath}${action}" method="post" class="glass-card grid gap-4 p-5 md:grid-cols-2">
            <input type="hidden" name="id" value="${patient.id}">
            <label class="text-sm font-semibold">Nom<input class="glass-input mt-2" name="nom" value="${patient.nom}" required></label>
            <label class="text-sm font-semibold">Prenoms<input class="glass-input mt-2" name="prenoms" value="${patient.prenoms}" required></label>
            <label class="text-sm font-semibold">CIN<input class="glass-input mt-2" name="cin" value="${patient.cin}"></label>
            <label class="text-sm font-semibold">Date de naissance<input class="glass-input mt-2" type="date" name="dateNaissance" value="${patient.dateNaissance}"></label>
            <label class="text-sm font-semibold">Email<input class="glass-input mt-2" type="email" name="email" value="${patient.email}"></label>
            <label class="text-sm font-semibold">Telephone<input class="glass-input mt-2" name="telephone" value="${patient.telephone}"></label>
            <label class="text-sm font-semibold">Sexe
                <select class="glass-input mt-2" name="sexeId">
                    <option value="">Selectionner</option>
                    <option value="1">Homme</option>
                    <option value="2">Femme</option>
                    <option value="3">Autre</option>
                </select>
            </label>
            <label class="text-sm font-semibold">Adresse<input class="glass-input mt-2" name="adresse" value="${patient.adresse}"></label>
            <div class="flex gap-3 md:col-span-2">
                <button class="rounded-xl bg-[#157f8c] px-5 py-3 font-semibold text-white">Enregistrer</button>
                <a href="${pageContext.request.contextPath}/patients" class="rounded-xl border border-white/80 px-5 py-3 font-semibold">Annuler</a>
            </div>
        </form>
    </main>
</div>
</body>
</html>
