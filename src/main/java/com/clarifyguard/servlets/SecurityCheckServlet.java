package com.clarifyguard.servlets;

import com.clarifyguard.services.ExplainableAIService;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SecurityCheckServlet extends HttpServlet {

    private final ExplainableAIService aiService = new ExplainableAIService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String urlAttempted = request.getParameter("url");

        // Set response type to JSON so your JavaScript understands it
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // Trigger the AI explanation
        if (urlAttempted != null) {
            String aiResponseJSON = aiService.analyzeThreat(urlAttempted);
            out.print(aiResponseJSON);
        } else {
            out.print("{\"status\": \"safe\"}");
        }

        out.flush();
    }
}