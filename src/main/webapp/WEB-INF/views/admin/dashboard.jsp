<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Tableau de bord administrateur - KoloCare</title>
</head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <aside class="sidebar-glass hidden w-64 flex-col p-5 md:flex">
        <div class="mb-8 flex items-center gap-3">
            <div class="flex h-11 w-11 items-center justify-center rounded-2xl bg-[#157f8c] font-bold text-white">K</div>
            <div><div class="font-bold">KoloCare</div><div class="text-xs text-slate-500">Administrateur</div></div>
        </div>
        <nav class="space-y-2 text-sm">
            <a href="${pageContext.request.contextPath}/admin/dashboard" class="nav-active flex rounded-xl px-4 py-3 font-semibold">Tableau de bord</a>
            <a href="${pageContext.request.contextPath}/patients" class="flex rounded-xl px-4 py-3 font-semibold text-slate-600">Patients</a>
            <a href="${pageContext.request.contextPath}/users" class="flex rounded-xl px-4 py-3 font-semibold text-slate-600">Utilisateurs</a>
        </nav>
        <a href="${pageContext.request.contextPath}/logout" class="mt-auto rounded-xl border border-white/70 px-4 py-3 text-sm font-semibold text-slate-600">Se deconnecter</a>
    </aside>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <p class="text-sm text-slate-500">Vue generale</p>
        <h1 class="text-2xl font-bold md:text-3xl">Tableau de bord administrateur</h1>
        <div class="mt-6 grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
            <div class="glass-card p-5"><p class="text-sm text-slate-500">Patients</p><p class="mt-2 text-3xl font-bold">${patientCount}</p></div>
            <div class="glass-card p-5"><p class="text-sm text-slate-500">Utilisateurs</p><p class="mt-2 text-3xl font-bold">${userCount}</p></div>
            <div class="glass-card p-5"><p class="text-sm text-slate-500">Acces</p><p class="mt-2 text-lg font-bold text-[#157f8c]">Administration active</p></div>
        </div>
        <div class="glass-card mt-6 overflow-x-auto">
            <div class="flex items-center justify-between p-5"><h2 class="font-bold">Patients recents</h2><a href="${pageContext.request.contextPath}/patients" class="font-semibold text-[#157f8c]">Voir tous</a></div>
            <table class="w-full text-left text-sm">
                <thead class="border-y border-white/70 text-slate-500"><tr><th class="p-4">Patient</th><th class="p-4">CIN</th><th class="p-4">Telephone</th></tr></thead>
                <tbody>
                    <c:forEach var="patient" items="${patients}">
                        <tr class="border-b border-white/50">
                            <td class="p-4 font-semibold">${patient.nom} ${patient.prenoms}</td>
                            <td class="p-4">${patient.cin}</td>
                            <td class="p-4">
                                <span>${patient.telephone}</span>
                                <a class="ml-3 font-semibold text-[#157f8c]" href="${pageContext.request.contextPath}/admin/patient/fiche?id=${patient.id}">Voir la fiche</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </main>
</div>
</body>
</html>
