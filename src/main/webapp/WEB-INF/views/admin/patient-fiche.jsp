<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Fiche patient - KoloCare</title>
</head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <aside class="sidebar-glass hidden w-64 flex-col p-5 md:flex">
        <div class="mb-8 flex items-center gap-3">
            <div class="flex h-11 w-11 items-center justify-center rounded-2xl bg-[#157f8c] font-bold text-white">K</div>
            <div><div class="font-bold">KoloCare</div><div class="text-xs text-slate-500">Administrateur</div></div>
        </div>
        <nav class="space-y-2 text-sm">
            <a href="${pageContext.request.contextPath}/admin/dashboard" class="flex rounded-xl px-4 py-3 font-semibold text-slate-600">Tableau de bord</a>
            <a href="${pageContext.request.contextPath}/patients" class="nav-active flex rounded-xl px-4 py-3 font-semibold">Patients</a>
            <a href="${pageContext.request.contextPath}/users" class="flex rounded-xl px-4 py-3 font-semibold text-slate-600">Utilisateurs</a>
        </nav>
        <a href="${pageContext.request.contextPath}/logout" class="mt-auto rounded-xl border border-white/70 px-4 py-3 text-sm font-semibold text-slate-600">Se deconnecter</a>
    </aside>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <div class="mb-6 flex flex-wrap items-center justify-between gap-4">
            <div><p class="text-sm text-slate-500">Administration</p><h1 class="text-2xl font-bold md:text-3xl">Fiche patient</h1></div>
            <a href="${pageContext.request.contextPath}/patients" class="rounded-xl border border-white/80 px-5 py-3 text-sm font-semibold">Retour aux patients</a>
        </div>
        <c:choose>
            <c:when test="${not empty patient}">
                <div class="grid gap-5 lg:grid-cols-3">
                    <section class="glass-card p-6 lg:col-span-1">
                        <div class="mx-auto flex h-20 w-20 items-center justify-center rounded-full bg-gradient-to-br from-[#157f8c] to-[#0e6370] text-2xl font-bold text-white">P</div>
                        <h2 class="mt-4 text-center text-xl font-bold">${patient.prenoms} ${patient.nom}</h2>
                        <p class="mt-1 text-center text-sm text-slate-500">Patient KoloCare</p>
                        <div class="mt-5 rounded-2xl bg-white/55 p-4 text-center"><p class="text-xs font-semibold text-slate-500">Numero CIN</p><p class="mt-1 font-mono font-bold text-[#157f8c]">${patient.cin}</p></div>
                        <div class="mt-4 rounded-2xl bg-white/55 p-4 text-center">
                            <p class="mb-3 text-xs font-semibold text-slate-500">QR Code patient</p>
                            <img
                                src="${initParam.patient_qr_base_url}/${patient.id}/qr-code/${patient.id}-qr-code.jpeg"
                                alt="QR code du patient ${patient.prenoms} ${patient.nom}"
                                class="mx-auto h-40 w-40 rounded-2xl bg-white object-contain p-2"
                            >
                        </div>
                    </section>
                    <section class="glass-card p-6 lg:col-span-2">
                        <h2 class="text-lg font-bold">Informations personnelles</h2>
                        <div class="mt-5 grid gap-4 sm:grid-cols-2">
                            <div class="rounded-2xl bg-white/45 p-4"><p class="text-xs text-slate-500">Nom</p><p class="mt-1 font-semibold">${patient.nom}</p></div>
                            <div class="rounded-2xl bg-white/45 p-4"><p class="text-xs text-slate-500">Prenoms</p><p class="mt-1 font-semibold">${patient.prenoms}</p></div>
                            <div class="rounded-2xl bg-white/45 p-4"><p class="text-xs text-slate-500">Date de naissance</p><p class="mt-1 font-semibold">${empty patient.dateNaissance ? "-" : patient.dateNaissance}</p></div>
                            <div class="rounded-2xl bg-white/45 p-4"><p class="text-xs text-slate-500">Email</p><p class="mt-1 font-semibold">${empty patient.email ? "-" : patient.email}</p></div>
                            <div class="rounded-2xl bg-white/45 p-4"><p class="text-xs text-slate-500">Telephone</p><p class="mt-1 font-semibold">${empty patient.telephone ? "-" : patient.telephone}</p></div>
                            <div class="rounded-2xl bg-white/45 p-4"><p class="text-xs text-slate-500">Adresse</p><p class="mt-1 font-semibold">${empty patient.adresse ? "-" : patient.adresse}</p></div>
                        </div>
                    </section>
                </div>
            </c:when>
            <c:otherwise>
                <div class="glass-card p-6 text-slate-600">Patient introuvable.</div>
            </c:otherwise>
        </c:choose>
    </main>
</div>
</body>
</html>
