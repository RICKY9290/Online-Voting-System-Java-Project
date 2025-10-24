package com.vote.indian_voting_sim;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import java.util.concurrent.atomic.AtomicInteger;

@Controller
public class WebController {

    @Autowired
    private VotingService votingService;
    private static final AtomicInteger nextVoterNumber = new AtomicInteger(1001);

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam String voterId,
            @RequestParam String name,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        voterId = voterId != null ? voterId.trim() : "";
        name = name != null ? name.trim() : "";
        password = password != null ? password : "";

        if (!votingService.isVoterValid(voterId, name)) {
            model.addAttribute("error", "Name or Voter ID is incorrect.");
            return "login";
        }

        if (!votingService.validatePassword(name, password)) {
            model.addAttribute("error", "Password is incorrect.");
            return "login";
        }

        Voter voter = new Voter(name, voterId, password);
        session.setAttribute("voter", voter);
        model.addAttribute("candidates", votingService.getCandidates());
        return "ballot";
    }

    @GetMapping("/register")
    public String showRegisterForm() {
        return "register";
    }

    @PostMapping("/register")
    public String registerVoter(
            @RequestParam String name,
            @RequestParam String password,
            HttpSession session,
            Model model) {

        if (name == null || name.trim().isEmpty()) {
            model.addAttribute("error", "Name is required.");
            return "register";
        }
        if (password == null || !isValidPassword(password)) {
            model.addAttribute("error",
                    "Password must be 8+ chars with uppercase, lowercase, digit, and special char (@#$%^&+=!).");
            return "register";
        }

        String cleanName = name.trim();
        if (votingService.isNameRegistered(cleanName)) {
            model.addAttribute("error", "This name is already registered.");
            return "register";
        }

        String voterId = "IN2025-" + nextVoterNumber.getAndIncrement();
        votingService.registerVoter(cleanName, voterId, password);

        session.setAttribute("newVoterId", voterId);
        session.setAttribute("newVoterName", cleanName);
        return "redirect:/registration-success";
    }

    @GetMapping("/registration-success")
    public String showRegistrationSuccess(HttpSession session, Model model) {
        String voterId = (String) session.getAttribute("newVoterId");
        String name = (String) session.getAttribute("newVoterName");
        if (voterId == null)
            return "redirect:/register";
        model.addAttribute("voterId", voterId);
        model.addAttribute("name", name);
        session.removeAttribute("newVoterId");
        session.removeAttribute("newVoterName");
        return "registration-success";
    }

    @PostMapping("/submit-vote")
    public String submitVote(
            @RequestParam(required = false) String candidate,
            HttpSession session,
            Model model) {

        Voter voter = (Voter) session.getAttribute("voter");
        if (voter == null)
            return "redirect:/login";

        if (candidate == null || candidate.trim().isEmpty()) {
            model.addAttribute("voter", voter);
            model.addAttribute("candidates", votingService.getCandidates());
            model.addAttribute("error", "Please select a candidate.");
            return "ballot";
        }

        boolean success = votingService.castVote(candidate, voter.getVoterId());
        model.addAttribute("success", success);
        model.addAttribute("candidate", candidate);
        return "confirmation";
    }

    @GetMapping("/results")
    public String showResults(Model model) {
        model.addAttribute("candidates", votingService.getCandidates());
        return "results";
    }

    private boolean isValidPassword(String password) {
        return password.length() >= 8 &&
                password.matches(".*[a-z].*") &&
                password.matches(".*[A-Z].*") &&
                password.matches(".*\\d.*") &&
                password.matches(".*[@#$%^&+=!].*");
    }
}