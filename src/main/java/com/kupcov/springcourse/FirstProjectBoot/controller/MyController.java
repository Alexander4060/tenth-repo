package com.kupcov.springcourse.FirstProjectBoot.controller;

import com.kupcov.springcourse.FirstProjectBoot.model.User;
import com.kupcov.springcourse.FirstProjectBoot.service.UserService;
import com.kupcov.springcourse.FirstProjectBoot.service.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/test")
public class MyController {
    private final UserService userService;

    @Autowired
    public MyController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public String getUsers(Model model) {
        model.addAttribute("users", userService.getUsers());
        return "users";
    }

    @PostMapping("/create")
    public String saveOrUpdateUser(@ModelAttribute("user") User user) {
        userService.saveOrUpdateUser(user);
        return "redirect:/test/users";
    }

    @GetMapping("/new")
    public String getNewUserForm(Model model) {
        model.addAttribute("user", new User());
        return "new";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam("id") long id) {
        userService.deleteUserById(id);
        return "redirect:/test/users";
    }

    @GetMapping("/edit")
    public String getUserForUpdate(@RequestParam ("id") Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "new";
    }
}
