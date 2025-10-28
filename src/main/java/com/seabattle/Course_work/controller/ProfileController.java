package com.seabattle.Course_work.controller;

import com.seabattle.Course_work.model.Result;
import com.seabattle.Course_work.model.User;
import com.seabattle.Course_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import com.seabattle.Course_work.repository.ResultRepository;
import java.security.Principal;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final ResultRepository resultRepository;
    private final UserRepository userRepository;

    @GetMapping("/profile")
    public String profile(Model model, Principal principal)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || authentication instanceof AnonymousAuthenticationToken) {
            model.addAttribute("isAuthenticated", false);
            model.addAttribute("username", null);
        } else {
            model.addAttribute("isAuthenticated", true);
            model.addAttribute("username", authentication.getName());
        }
        model.addAttribute("username", principal.getName());
        System.out.println(principal.getName());
        User user = userRepository.findByLogin(principal.getName()).get();
        if ((Integer)user.getDefeats() ==null){
        model.addAttribute("defeats", 0);

        }
        else
        {
            model.addAttribute("defeats", user.getDefeats());
        }
        if ((Integer)user.getWins() == null)
        {
            model.addAttribute("wins", 0);
        }
        else
        {
            model.addAttribute("wins", user.getWins());
        }
        List<Result> results = resultRepository.findByWinnerOrLoser( principal.getName(),  principal.getName());
        model.addAttribute("results", results);
        return "profile";
    }

}
