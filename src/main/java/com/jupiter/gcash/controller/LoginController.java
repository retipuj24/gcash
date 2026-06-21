package com.jupiter.gcash.controller;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.jupiter.gcash.model.Balance;
import com.jupiter.gcash.model.LoginForm;
import com.jupiter.gcash.model.User;
import com.jupiter.gcash.repository.UserRepository;
import com.jupiter.gcash.service.CheckBalance;
import com.jupiter.gcash.service.UserAuthentication;



@Controller
public class LoginController {
    @Autowired
    private UserRepository userRepository;
    // UserAuthentication
    
    /** Display login screen */
    @GetMapping ("/login" )
    public String showLogin(Model model ) {
        model.addAttribute("loginForm", new LoginForm());
    
        return "login/login" ;
    }

    @PostMapping ("/home" )
    public String postLogin(@ModelAttribute("loginForm") LoginForm login, Model model) {
        String page = "";
        // Optional<User> user = Optional.empty();
        User rUser = new User();
        model.addAttribute("login", login );
        Optional<User> user = new UserAuthentication(userRepository).login(login.getEmailOrNumInput(), login.getPin());
        
        if (user.isEmpty()) {
            page = "login/login";
        }else{
            rUser = user.get();
            CheckBalance bal = new CheckBalance();
            BigDecimal balance = bal.checkBalance(rUser.getId());
            model.addAttribute("user", rUser);
            model.addAttribute("balance", balance);
            page = "home/home";
        }
        // if(EmailValidator.isValidEmail((login.getEmailOrNumInput()))){
        //     System.out.println(" input is email");
        //     user =  userRepository.findByEmail(login.getEmailOrNumInput())
        //             .filter(u -> u.getPin().equals(login.getPin()));
        //     page = "home/home";
        //     if(user.isEmpty()){
        //         System.out.println("User is EMpty");
        //     }else{
        //         System.out.println(user.toString());
        //     rUser = user.get();
        //     }
        // }else if( PhoneValidator.isValid(login.getEmailOrNumInput())){
        //     System.out.println("input is phoneNumber");
        //     user =  userRepository.findByPhoneNumber(login.getEmailOrNumInput())
        //             .filter(u -> u.getPin().equals(login.getPin()));
            
        //     page = "home/home";
        //     if(user.isEmpty()){
        //         System.out.println("User is EMpty");
        //     }else{
            
        //         System.out.println("++++" + user.toString());
        //     rUser = user.get();
        //     }
        // }else{
        //     System.out.println("Not an email and Not a phoneNumber");
        // }
        
        // if(user.isPresent()){
        //     model.addAttribute("user", rUser);
        // }

        return page;
    }
    
}
