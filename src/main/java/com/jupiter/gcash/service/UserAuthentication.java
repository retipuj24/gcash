package com.jupiter.gcash.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.jupiter.gcash.model.User;
import com.jupiter.gcash.repository.UserRepository;



public class UserAuthentication {
    @Autowired
    private UserRepository userRepository;

    // List<User> user;

    public UserAuthentication(UserRepository userRepository) {
        // user = new ArrayList<>();
        this.userRepository = userRepository;
    }

    public void registration(User nUser) {
        
        // User regUser = userService.getUserByEmail(nUser.getEmail());
        // if (regUser == null) {
        //     if (EmailValidator.isValid(nUser.getEmail()) && PhoneValidator.validatePhoneNumber(nUser.getPhoneNumber(), "63")) {
        //         userService.addUser(nUser);
        //     }
        // }
    }

    public void registration(String email, String phoneNumber, String userName, Long pin) {     

    }

    public Optional<User> login(String emailOrNumInput, String pin) {
        String email;
        String phoneNumber;

        if(EmailValidator.isValidEmail(emailOrNumInput)){
            email = emailOrNumInput;
            phoneNumber = "";
            // Optional<User> user = userRepository.getUserByEmail(email, pin);
            Optional<User> user = userRepository.findByEmail(email)
                .filter(u -> u.getPin().equals(pin));
            return user;

        }else if(PhoneValidator.isValid(emailOrNumInput)){
            email = "";
            phoneNumber = emailOrNumInput;    
            Optional<User> user = userRepository.findByPhoneNumber(phoneNumber)
                .filter(u -> u.getPin().equals(pin));
            return user;
        }
        // return null;
        return Optional.empty();
    }

    public void logout() {

    }
    
    public String changePin(User currentUser, String newPin) {
        String successMsg = "PIN updated successfully.";
        String failedMsg = "Failed to update PIN.";
        
        String oldPin = currentUser.getPin();
        if(validatePin(newPin) && oldPin == currentUser.getPin()){
            currentUser.setPin(newPin);
            System.out.println(successMsg);
            return successMsg;
        }else{
            System.out.println(failedMsg);
            return failedMsg;
        }


    }

    public static boolean validatePin(String pin) {
        return pin.length() == 4 && pin != null && pin.chars().allMatch(Character::isDigit);

    }

    public boolean validateEmail(String email) {
        String trimmedEmail = email.trim();
        return EmailValidator.isValidEmail(trimmedEmail);
    }   

    // Predicate isAllValid = user -> validateEmail(((User) user).getEmail()) && validatePin(((User) user).getPin());
    
    public static void main(String[] args) {
        // UserAuthentication authService = new UserAuthentication();
        // authService.users.add(new User("John Doe", "john@example.com", "1234567890", 1234));

        // Test cases
        // System.out.println(authService.login("john@example.com", 1234));
        // System.out.println(authService.login("jane@example.com", 5678));
        // authService.registration(new User("Jane Doe", "jane@example.com", "0987654321", 5678)); 
        // System.out.println(authService.users.get(0));
        // System.out.println(authService.login("jane@example.com", 5678));
        // authService.changePin(authService.users.get(0), 4321);
        // System.out.println(authService.users.get(0).getPin());
        // for (User user : authService.users) {
        //     System.out.println(user.getName() + " - " + user.getEmail() + " - " + user.getPhoneNumber() + " - " + user.getPin());
        // }
        User user = new User();
        user.setEmail("retipuj24@gmail.com");
        user.setPhoneNumber("+639913276316");
        user.setName("Retipuj Ilipac");
        user.setPin("1234");
        System.out.println(user);
        // UserService userService= new UserService();
        // userService.saveUser(user);
        // authService.registration(user);
        

    }

}