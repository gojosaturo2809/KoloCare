<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="layout/head.jspf" %>
    <title>Utilisateurs - KoloCare</title>
</head>
<body class="p-3 md:p-6">
<div class="app-shell mx-auto flex min-h-[calc(100vh-3rem)] max-w-7xl overflow-hidden">
    <%@ include file="layout/sidebar.jspf" %>
    <main class="min-w-0 flex-1 p-5 md:p-8">
        <h1 class="text-2xl font-bold">Utilisateurs</h1>
        <form action="${pageContext.request.contextPath}/users" method="post" class="glass-card mt-5 grid gap-4 p-5 md:grid-cols-3">
            <label class="text-sm font-semibold">Nom d'utilisateur<input class="glass-input mt-2" name="username" required></label>
            <label class="text-sm font-semibold">Mot de passe<input class="glass-input mt-2" type="password" name="password" required></label>
            <label class="text-sm font-semibold">Role
                <select class="glass-input mt-2" name="role"><option value="admin">Admin</option><option value="patient">Patient</option></select>
            </label>
            <button class="rounded-xl bg-[#157f8c] px-5 py-3 font-semibold text-white md:col-span-3">Creer</button>
        </form>
        <div class="glass-card mt-5 overflow-x-auto">
            <table class="w-full text-left text-sm">
                <thead><tr class="border-b border-white/70"><th class="p-4">Utilisateur</th><th class="p-4">Role</th><th class="p-4">Actions</th></tr></thead>
                <tbody>
                <c:forEach var="user" items="${users}">
                    <tr class="border-b border-white/50"><td class="p-4 font-semibold">${user.username}</td><td class="p-4">${user.role}</td>
                        <td class="p-4"><a class="font-semibold text-red-600" href="${pageContext.request.contextPath}/users/delete?id=${user.id}" onclick="return confirm('Supprimer cet utilisateur ?')">Supprimer</a></td></tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </main>
</div>
</body>
</html>

