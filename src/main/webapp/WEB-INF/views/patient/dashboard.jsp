<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Mon tableau de bord - KoloCare</title>
</head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <aside class="sidebar-glass hidden w-64 flex-col p-5 md:flex">
        <div class="mb-8 flex items-center gap-3">
            <div class="flex h-11 w-11 items-center justify-center rounded-2xl bg-[#157f8c] font-bold text-white">K</div>
            <div><div class="font-bold">KoloCare</div><div class="text-xs text-slate-500">Espace patient</div></div>
        </div>
        <nav class="space-y-2 text-sm">
            <a href="${pageContext.request.contextPath}/patient/dashboard" class="nav-active flex rounded-xl px-4 py-3 font-semibold">Tableau de bord</a>
            <a href="${pageContext.request.contextPath}/patient/fiche" class="flex rounded-xl px-4 py-3 font-semibold text-slate-600">Ma fiche patient</a>
        </nav>
        <a href="${pageContext.request.contextPath}/logout" class="mt-auto rounded-xl border border-white/70 px-4 py-3 text-sm font-semibold text-slate-600">Se deconnecter</a>
    </aside>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <p class="text-sm text-slate-500">Bienvenue</p>
        <h1 class="text-2xl font-bold md:text-3xl">
            ${empty patient ? "Mon tableau de bord" : patient.prenoms.concat(" ").concat(patient.nom)}
        </h1>
        <div class="mt-6 grid gap-4 md:grid-cols-2 lg:grid-cols-3">
            <div class="glass-card p-5">
                <p class="text-sm text-slate-500">Profil patient</p>
                <p class="mt-2 font-bold">${empty patient ? "Profil non associe" : patient.cin}</p>
            </div>
            <div class="glass-card p-5">
                <p class="text-sm text-slate-500">Telephone</p>
                <p class="mt-2 font-bold">${empty patient ? "-" : patient.telephone}</p>
            </div>
            <div class="glass-card p-5">
                <p class="text-sm text-slate-500">Adresse</p>
                <p class="mt-2 font-bold">${empty patient ? "-" : patient.adresse}</p>
            </div>
        </div>
        <div class="glass-card mt-6 p-5">
            <h2 class="font-bold">Mes informations</h2>
            <div class="mt-4 grid gap-3 text-sm sm:grid-cols-2">
                <p><span class="text-slate-500">Email :</span> ${empty patient ? "-" : patient.email}</p>
                <p><span class="text-slate-500">Date de naissance :</span> ${empty patient ? "-" : patient.dateNaissance}</p>
            </div>
        </div>
    </main>
</div>
</body>
</html>
