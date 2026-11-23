<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Patients - KoloCare</title>
</head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <%@ include file="../layout/sidebar.jspf" %>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <div class="mb-6 flex items-center justify-between">
            <div>
                <p class="text-sm text-slate-500">Administration</p>
                <h1 class="text-2xl font-bold">Gestion des patients</h1>
            </div>
            <a href="${pageContext.request.contextPath}/patients/new" class="rounded-xl bg-[#157f8c] px-4 py-3 text-sm font-semibold text-white">+ Nouveau patient</a>
        </div>
        <div class="glass-card overflow-x-auto">
            <table class="w-full text-left text-sm">
                <thead class="border-b border-white/70 text-slate-500">
                    <tr><th class="p-4">Nom</th><th class="p-4">CIN</th><th class="p-4">Email</th><th class="p-4">Telephone</th><th class="p-4">Actions</th></tr>
                </thead>
                <tbody>
                <c:forEach var="patient" items="${patients}">
                    <tr class="border-b border-white/50">
                        <td class="p-4 font-semibold">${patient.nom} ${patient.prenoms}</td>
                        <td class="p-4">${patient.cin}</td>
                        <td class="p-4">${patient.email}</td>
                        <td class="p-4">${patient.telephone}</td>
                        <td class="p-4">
                            <a class="font-semibold text-[#157f8c]" href="${pageContext.request.contextPath}/admin/patient/fiche?id=${patient.id}">Voir la fiche</a>
                            <a class="ml-3 font-semibold text-[#157f8c]" href="${pageContext.request.contextPath}/patients/edit?id=${patient.id}">Modifier</a>
                            <a class="ml-3 font-semibold text-red-600" href="${pageContext.request.contextPath}/patients/delete?id=${patient.id}" onclick="return confirm('Supprimer ce patient ?')">Supprimer</a>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty patients}">
                    <tr><td colspan="5" class="p-8 text-center text-slate-500">Aucun patient enregistre.</td></tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </main>
</div>
</body>
</html>
