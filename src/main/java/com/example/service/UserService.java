package com.example.service;

import com.example.dao.UserDao;
import com.example.dao.UserDaoImpl;
import com.example.model.User;

import java.util.List;
import java.util.Optional;

public class UserService {

    private final UserDao userDao;

    public UserService() {
        this.userDao = new UserDaoImpl();
    }

    public User createUser(String name, String email, Integer age) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Некорректный email");
        }
        if (age == null || age < 0 || age > 150) {
            throw new IllegalArgumentException("Некорректный возраст");
        }
        User user = new User(name, email, age);
        return userDao.save(user);
    }

    public Optional<User> findById(Long id) {
        return userDao.findById(id);
    }

    public List<User> findAll() {
        return userDao.findAll();
    }

    public User updateUser(Long id, String name, String email, Integer age) {
        User user = userDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Пользователь с id=" + id + " не найден"));
        user.setName(name);
        user.setEmail(email);
        user.setAge(age);
        return userDao.update(user);
    }

    public boolean deleteUser(Long id) {
        return userDao.deleteById(id);
    }
}