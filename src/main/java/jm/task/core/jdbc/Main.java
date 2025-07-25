package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();
        userService.saveUser("Ivan", "Ivanov", (byte) 25);
        userService.saveUser("Petr", "Petrov", (byte) 30);

        userService.getAllUsers().forEach(user -> System.out.println(user.getName() + " " + user.getLastName()));

        userService.cleanUsersTable();
        userService.dropUsersTable();
    }
}
