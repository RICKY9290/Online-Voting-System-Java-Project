// src/main/java/com/vote/indian_voting_sim/AdminController.java
package com.vote.indian_voting_sim;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

    @Autowired
    private VotingService votingService;

    // Admin login page
    @GetMapping("/admin/login")
    public String showAdminLogin() {
        return "admin/login";
    }

    // Process admin login
    @PostMapping("/admin/login")
    public String processAdminLogin(@RequestParam String password, HttpSession session, Model model) {
        // Hardcoded admin password (for demo only!)
        if ("admin123".equals(password)) {
            session.setAttribute("adminLoggedIn", true);
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid password");
            return "admin/login";
        }
    }

    // Admin dashboard - list candidates
    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        if (!isAdminLoggedIn(session)) {
            return "redirect:/admin/login";
        }
        model.addAttribute("candidates", votingService.getCandidates());
        return "admin/dashboard";
    }

    // Show add candidate form
    @GetMapping("/admin/add")
    public String showAddForm(HttpSession session, Model model) {
        if (!isAdminLoggedIn(session)) {
            return "redirect:/admin/login";
        }
        model.addAttribute("candidate");
        return "admin/add";
    }

    // Process add candidate
    @PostMapping("/admin/add")
    public String addCandidate(@ModelAttribute Candidate candidate, HttpSession session) {
        if (!isAdminLoggedIn(session)) {
            return "redirect:/admin/login";
        }
        votingService.addCandidate(candidate);
        return "redirect:/admin/dashboard";
    }

    // Delete candidate by name
    @GetMapping("/admin/delete")
    public String deleteCandidate(@RequestParam String name, HttpSession session) {
        if (!isAdminLoggedIn(session)) {
            return "redirect:/admin/login";
        }
        votingService.deleteCandidate(name);
        return "redirect:/admin/dashboard";
    }

    // Logout
    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private boolean isAdminLoggedIn(HttpSession session) {
        return session.getAttribute("adminLoggedIn") != null;
    }
}