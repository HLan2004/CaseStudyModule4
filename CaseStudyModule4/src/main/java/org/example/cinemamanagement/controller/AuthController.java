package org.example.cinemamanagement.controller;

import org.example.cinemamanagement.model.Role;
import org.example.cinemamanagement.model.User;
import org.example.cinemamanagement.repository.IRoleRepository;
import org.example.cinemamanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Set;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private IRoleRepository roleRepository;

    @GetMapping("/my-login")
    public String loginPage() {
        return "auth/login";
    }

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("user", new User());
        return "auth/signup";
    }

    @PostMapping("/signup")
    public String signup(
            @ModelAttribute("user") User newUser,
            @RequestParam("role") String roleName,
            RedirectAttributes redirectAttributes) {

        if (userService.findByUsername(newUser.getUsername()) != null) {
            redirectAttributes.addFlashAttribute("error", "Username already exists!");
            return "redirect:/auth/signup";
        }

        Role selectedRole = roleRepository.findByName(roleName);
        if (selectedRole == null) {
            redirectAttributes.addFlashAttribute("error", "Invalid role selected!");
            return "redirect:/auth/signup";
        }

        newUser.setRoles(Set.of(selectedRole));

        // Lưu user (service sẽ encode password)
        userService.add(newUser);

        redirectAttributes.addFlashAttribute("success", "Sign up successful! Please log in.");
        return "redirect:/auth/my-login";
    }


}
