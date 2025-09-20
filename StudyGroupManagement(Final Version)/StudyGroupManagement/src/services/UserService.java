package services;

import java.util.ArrayList;
import java.util.List;
import models.User;

public class UserService {
    private List<User> users = new ArrayList<User>();

    public void addUser(User u) {
        if (findUserById(u.getId()) == null) 
        {
            users.add(u);
        } else 
        {
            System.out.println("User with id " + u.getId() + " already exists.");
        }
    }

    public User findUserById(String id) 
    {
        for (User u : users) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public boolean updateEmail(String id, String newEmail) {
        User u = findUserById(id);
        if (u != null) {
            u.setEmail(newEmail);
            return true;
        }
        return false;
    }

    public boolean removeUser(String id) {
        User u = findUserById(id);
        if (u != null) {
            return users.remove(u);
        }
        return false;
    }

    public List<User> getAll() {
        return users;
    }

    public void listUsers() {
        System.out.println("Users:");
        for (User u : users) {
            u.showInfo();
        }
        if (users.isEmpty()) {
            System.out.println("(none)");
        }
    }

    public boolean updateUser(String id, String name, String email) {
        User u = findUserById(id);
        if (u == null) {
            return false;
        }
        u.setName(name);
        u.setEmail(email);
        return true;
    }
}

