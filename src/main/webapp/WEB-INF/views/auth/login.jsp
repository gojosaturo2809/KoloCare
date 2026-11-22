<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <%@ include file="../layout/head.jspf" %>
    <title>Connexion - KoloCare</title>
</head>
<body class="flex items-center justify-center p-4">
<main class="glass-card w-full max-w-md p-8">
    <div class="mb-7 text-center">
        <div class="mx-auto mb-4 h-14 w-14 rounded-2xl bg-[#157f8c] text-white flex items-center justify-center text-xl font-bold">K</div>
        <h1 class="text-2xl font-bold">Connexion</h1>
        <p class="mt-1 text-sm text-slate-500">Accedez a votre espace KoloCare</p>
    </div>
    <% if (request.getAttribute("error") != null) { %>
        <div class="mb-4 rounded-xl bg-red-50 px-4 py-3 text-sm text-red-700">${error}</div>
    <% } %>
    <% if (request.getAttribute("success") != null) { %>
        <div class="mb-4 rounded-xl bg-emerald-50 px-4 py-3 text-sm text-emerald-700">${success}</div>
    <% } %>
    <form action="${pageContext.request.contextPath}/login" method="post" class="space-y-4">
        <label class="block text-sm font-semibold">Nom d'utilisateur
            <input class="glass-input mt-2" name="username" required autocomplete="username">
        </label>
        <label class="block text-sm font-semibold">Mot de passe
            <input class="glass-input mt-2" type="password" name="password" required autocomplete="current-password">
        </label>
        <button class="w-full rounded-xl bg-[#157f8c] px-4 py-3 font-semibold text-white">Se connecter</button>
    </form>
    <p class="mt-5 text-center text-sm text-slate-600">
        Nouveau compte ? <a class="font-semibold text-[#157f8c]" href="${pageContext.request.contextPath}/register">S'inscrire</a>
    </p>
</main>
</body>
</html>
