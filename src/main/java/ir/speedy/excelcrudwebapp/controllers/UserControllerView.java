//package ir.speedy.excelcrudwebapp.controllers;
//
//import ir.speedy.excelcrudwebapp.dtos.InsertUserDto;
//import ir.speedy.excelcrudwebapp.models.User;
//import ir.speedy.excelcrudwebapp.services.UserService;
//import jakarta.validation.Valid;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//
//import java.io.IOException;
//
//@Controller
//@RequestMapping("/users/v1")
//public class UserControllerView {
//    private final UserService userService;
//
//    public UserControllerView(UserService userService) {
//        this.userService = userService;
//    }
//
//    @GetMapping
//    public String listAllUsers(Model model) throws IOException {
//        model.addAttribute("users" , userService.readExcelFile());
//        return "users";
//    }
//
//    @GetMapping("/new")
//    public String newUser(Model model) {
//        model.addAttribute("user" , new InsertUserDto());
//        model.addAttribute("action", "/users/v1");
//        return "user-form";
//    }
//
//    @PostMapping
//    public String saveUser(@Valid @ModelAttribute("user") InsertUserDto user, BindingResult bindingResult) throws IOException {
//        if (bindingResult.hasErrors()) {
//            return "user-form";
//        }
//        userService.insertUser(user);
//        return "redirect:/users/v1";
//    }
//
//    @GetMapping("/edit/{id}")
//    public String editUser(@PathVariable("id") String id, Model model) {
//        User existing = userService.getUserById(id);
//        InsertUserDto user = new InsertUserDto();
//        user.setId(id);
//        user.setName(existing.getName());
//        user.setLastName(existing.getLastName());
//        user.setBirthDate(existing.getBirthDate());
//        model.addAttribute("user", user);
//        model.addAttribute("action", "/users/v1/update");
//        return "user-form";
//    }
//
//    @PostMapping("/update")
//    public String updateUser(@Valid @ModelAttribute("user") User user) throws IOException {
//        userService.updateUser(user.getId(),user);
//        return "redirect:/users/v1";
//    }
//
//    @GetMapping("/delete/{id}")
//    public String deleteUser(@PathVariable("id") String id) throws IOException {
//        userService.deleteUserById(id);
//        return "redirect:/users/v1";
//    }
//
//}
