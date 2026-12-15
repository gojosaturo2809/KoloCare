package com.kolocare.controllers;

import com.kolocare.services.PatientFicheApiService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import java.io.IOException;

public class PatientApiServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        String rawId = request.getParameter("id");
        long patientId;
        try {
            patientId = Long.parseLong(rawId == null ? "" : rawId);
        } catch (NumberFormatException exception) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"error\":\"Identifiant patient invalide\"}");
            return;
        }

        WebApplicationContext context = WebApplicationContextUtils
                .getWebApplicationContext(getServletContext());
        String json = context.getBean(PatientFicheApiService.class).findByIdAsJson(patientId);
        if (json.contains("\"error\"")) response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        response.getWriter().write(json);
    }
}
