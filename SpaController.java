package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * SPA (Single Page Application) Routing Controller
 * Handles routing for React frontend
 * All non-API requests are served by index.html to allow React Router to handle routing
 */
@Controller
public class SpaController {

    /**
     * Serve index.html for all root path requests
     * This allows React Router to handle client-side navigation
     */
    @GetMapping(value = "/")
    public String index() {
        return "forward:/index.html";
    }

    /**
     * Handle all other routes by serving index.html
     * This supports React Router's client-side routing
     * The asterisks match any path that doesn't match other mappings
     * Excluded: /api/*, /actuator/*, etc.
     */
    @GetMapping(value = "/**/{path:[^\\.]*}")
    public String forwardIndex() {
        return "forward:/index.html";
    }
}
