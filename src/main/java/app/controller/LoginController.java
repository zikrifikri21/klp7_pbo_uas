package app.controller;

import app.service.UserService;

public class LoginController {
    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    public boolean login(String username, String password) {
        return userService.login(username, password);
    }
}
