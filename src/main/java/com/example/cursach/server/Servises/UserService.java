package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.PersonDAO;
import com.example.cursach.server.DAO.UserDAO;
import com.example.cursach.server.DAO.RoleDAO;
import com.example.cursach.server.Entities.Role;
import com.example.cursach.server.Entities.User;

import java.util.List;

public class UserService implements GenericService<User> {
    private final UserDAO userDAO;
    private final PersonDAO personDAO;
    private final RoleDAO roleDAO ;
    //private final PasswordEncoder passwordEncoder;

    public UserService() {
        this.roleDAO = new RoleDAO();
        this.personDAO =new PersonDAO();
        this.userDAO = new UserDAO();
        //his.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public void save(User user) {
        //user.setPassword(passwordEncoder.encode(user.getPassword()));
        userDAO.save(user);
        personDAO.save(user.getPerson());
        roleDAO.save(user.getRole());
    }

    @Override
    public void update(User user) {
        userDAO.update(user);
    }

    @Override
    public void delete(int id) {
        User user = userDAO.findById(id);
        if (user != null) {
            userDAO.delete(user);
            personDAO.delete(user.getPerson());
            roleDAO.delete(user.getRole());

        }
    }

    @Override
    public User findById(int id) {
        return userDAO.findById(id);
    }

    @Override
    public List<User> findAll() {
        return userDAO.findAll();
    }
    public User findByLogin(String login)
    {return userDAO.findByUsername(login); }
    public String registerUser(String login, String password) {
        if (userDAO.findByUsername(login) != null) {
            return "Пользователь уже существует";
        }
        User newUser = new User();
        newUser.setLogin(login);
        newUser.setPassword((password));
        userDAO.save(newUser);
        return "Регистрация успешна";
    }

//    public String loginUser(String username, String password) {
//        User user = userDAO.findByUsername(username);
//        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
//            return "Вход выполнен успешно";
//        }
//        return "Неверное имя пользователя или пароль";
//    }
    public void assignRoleToUser(User user, Role role) {
        //user.setRole(role);
        userDAO.update(user);
    }
}

