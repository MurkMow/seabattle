package com.seabattle.Course_work.controller;

import com.seabattle.Course_work.repository.UserRepository;
import com.seabattle.Course_work.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/register")
public class RegistrationController {

    private final UserService userService;
    private final UserRepository userRepository;

    @GetMapping
    public String showRegistrationForm() {
        return "register";
    }

    @PostMapping
    public String registerUser(@RequestParam String login, @RequestParam String password, @RequestParam String repeat_password, Model model, RedirectAttributes redirectAttributes) {

        if (userRepository.findByLogin(login).isPresent()) {
            model.addAttribute("error", "Такой пользователь уже существует");
            return "register";
        }
        try {
            userService.saveUser(login, password);
        }
        catch (Exception e) {
            model.addAttribute("error", "Ошибка регистрации: " + e.getMessage());
            return "register";
        }
        redirectAttributes.addFlashAttribute("sucsess","успех");
        return "redirect:/login";
    }
}