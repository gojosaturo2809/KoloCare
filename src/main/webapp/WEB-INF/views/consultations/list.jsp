<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head><%@ include file="../layout/head.jspf" %><title>Consultations - KoloCare</title></head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <%@ include file="../layout/sidebar.jspf" %>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <div class="mb-6 flex items-center justify-between">
            <div><p class="text-sm text-slate-500">Suivi médical</p><h1 class="text-2xl font-bold">Consultations</h1></div>
            <a href="${pageContext.request.contextPath}/consultations/new" class="rounded-xl bg-[#157f8c] px-4 py-3 text-sm font-semibold text-white">+ Nouvelle consultation</a>
        </div>
        <div class="glass-card overflow-x-auto">
            <table class="w-full text-left text-sm">
                <thead class="border-b border-white/70 text-slate-500"><tr><th class="p-4">Date</th><th class="p-4">Patient</th><th class="p-4">Médecin</th><th class="p-4">Établissement</th><th class="p-4">Statut</th></tr></thead>
                <tbody>
                <c:forEach var="consultation" items="${consultations}">
                    <tr class="border-b border-white/50"><td class="p-4">${consultation.dateConsultation}</td><td class="p-4">Patient #${consultation.idPatient}</td><td class="p-4">Médecin #${consultation.idMedecin}</td><td class="p-4">Établissement #${consultation.idEtablissement}</td><td class="p-4">${consultation.statut}</td></tr>
                </c:forEach>
                <c:if test="${empty consultations}"><tr><td colspan="5" class="p-8 text-center text-slate-500">Aucune consultation enregistrée.</td></tr></c:if>
                </tbody>
            </table>
        </div>
    </main>
</div>
</body>
</html>
