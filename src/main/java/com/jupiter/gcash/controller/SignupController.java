package com.jupiter.gcash.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jupiter.gcash.model.SignupForm;
import com.jupiter.gcash.model.User;

import lombok.extern.slf4j.Slf4j;

@Controller
@RequestMapping ("/user" )
@Slf4j
public class SignupController {

    /** Display the user signup screen */
    @GetMapping ("/signup" )
    public String getSignup(Model model) {
        model.addAttribute("signupForm", new SignupForm());
        // Transition to user signup screen
        return "user/signup" ;
    }               
    /** User signup process */
    @PostMapping ("/signup" )
    public String postSignup(
                    @ModelAttribute("signupForm") SignupForm form, 
                    @ModelAttribute("user") User user, 
                    Model model) {
        model.addAttribute("signupForm", form);
        System.out.println(form.getEmail());
        // System.out.println();
        log.info(form.toString());
        // Redirect to login screen
        return "redirect:/login" ;
    }
}
