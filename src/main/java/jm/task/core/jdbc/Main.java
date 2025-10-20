package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {
    public static void main(String[] args) {
        UserService service = new UserServiceImpl();

        service.createUsersTable();

        service.saveUser("Ivan", "Ivanov", (byte) 25);
        System.out.println("User с именем — Ivan добавлен в базу данных");
        service.saveUser("Petr", "Petrov", (byte) 30);
        System.out.println("User с именем — Petr добавлен в базу данных");
        service.saveUser("Sidor", "Sidorov", (byte) 40);
        System.out.println("User с именем — Sidor добавлен в базу данных");
        service.saveUser("Anna", "Smirnova", (byte) 22);
        System.out.println("User с именем — Anna добавлен в базу данных");

        service.getAllUsers().forEach(System.out::println);

        service.cleanUsersTable();
        service.dropUsersTable();
    }
}
