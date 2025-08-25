package com.example.cursach.server.DAO;

import com.example.cursach.server.DTO.CarDTO;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.server.Entities.Client;
import com.example.cursach.server.Entities.Person;
import com.example.cursach.server.Entities.Role;
import com.example.cursach.server.Entities.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.example.cursach.server.Entities.Role.RoleType.CLIENT;

public class ClientDAO implements GenericDAO<Client>{
    @Override
    public void save(Client entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void update(Client entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Client entity) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.delete(entity);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public Client findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Client.class, id);
        }
    }

    @Override
    public List<Client> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Client", Client.class).list();
        }
    }
    public Client findByUserId(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql ="SELECT e FROM Client e WHERE e.user.id = :userId";
            Query<Client> query = session.createQuery(hql, Client.class);
            query.setParameter("userId", userId);
            return query.uniqueResult(); // Возвращает единственный результат или null
        }
    }
    public void setVipStatus(int clientId, boolean vipStatus) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Client client = session.get(Client.class, clientId);
            if (client != null) {
                client.setVip(vipStatus ? true : false); // Обновляем значение поля vip
                session.update(client);
                transaction.commit();
            } else {
                throw new IllegalArgumentException("Клиент не найден");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Ошибка обновления статуса VIP", e);
        }
    }

    public List<ClientDTO> findAllClients() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT p.firstName, p.lastName, p.phone, p.email, p.birthDate, " +
                    "c.vip, c.driveLicense, u.login, u.password " +
                    "FROM Client c " +
                    "JOIN User u ON c.user.id = u.id " +
                    "JOIN Person p ON u.person.id = p.id";

            Query<Object[]> query = session.createQuery(hql, Object[].class);
            List<Object[]> results = query.getResultList();

            List<ClientDTO> clientDTOs = new ArrayList<>();
            for (Object[] result : results) {
                ClientDTO clientDTO = new ClientDTO();
                clientDTO.setFirstName((String) result[0]);
                clientDTO.setLastName((String) result[1]);
                clientDTO.setPhone((String) result[2]);
                clientDTO.setEmail((String) result[3]);
                clientDTO.setBirthDate((LocalDate) result[4]); // Прямое присваивание
                clientDTO.setVip((Boolean) result[5]);
                clientDTO.setDriveLicense((Boolean) result[6]);
                clientDTO.setLogin((String) result[7]);
                clientDTO.setPassword((String) result[8]);
                clientDTOs.add(clientDTO);
            }
            return clientDTOs;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    // Метод для сохранения клиента
    public void saveClient(ClientDTO clientDTO) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            Role role = new Role();
            role.setRole(CLIENT);
            session.save(role);
            // Преобразование ClientDTO в Client
            Client client = new Client();
            client.setVip(clientDTO.isVip());
            client.setDriveLicense(clientDTO.isDriveLicense());

            // Предполагается, что у вас есть метод для сохранения пользователя и персоны
            User user = new User();
            user.setLogin(clientDTO.getLogin());
            user.setPassword(clientDTO.getPassword());

            Person person = new Person();
            person.setFirstName(clientDTO.getFirstName());
            person.setLastName(clientDTO.getLastName());
            person.setPhone(clientDTO.getPhone());
            person.setEmail(clientDTO.getEmail());
            person.setBirthDate(clientDTO.getBirthDate());

            // Сохранение
            session.save(role);
            session.save(person);
            user.setPerson(person);
            user.setRole(role);
            session.save(user);
            client.setUser(user);
            session.save(client);

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Метод для удаления клиента
//    public void deleteClient(Long clientId) {
//        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
//            session.beginTransaction();
//
//            // Получаем клиента по ID
//            Client client = session.get(Client.class, clientId);
//            if (client != null) {
//                // Удаляем связанные сущности
//                User user = client.getUser();
//                if (user != null) {
//                    Person person = user.getPerson();
//                    Role role = user.getRole();
//                    if (person != null && role !=null) {
//                        session.delete(role);
//                        session.delete(person);
//                    }
//                    session.delete(user);
//                }
//                session.delete(client); // Удаляем клиента
//            }
//
//            session.getTransaction().commit();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    public void deleteClient(String login) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();

            // Получаем пользователя по логину
            User user = session.createQuery("FROM User u WHERE u.login = :login", User.class)
                    .setParameter("login", login)
                    .uniqueResult();

            if (user != null) {
                Client client = user.getClient();
                if (user != null) {
                    Person person = user.getPerson();
                    Role role = user.getRole();
                    if (person != null) {
                        session.delete(role);
                        session.delete(person);
                    }
                    session.delete(user);
                }
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // Метод для обновления клиента
//    public void updateClient(ClientDTO clientDTO) {
//        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
//            session.beginTransaction();
//
//            // Получаем существующего клиента по ID
//            Client existingClient = session.get(Client.class, clientDTO.getId());
//            if (existingClient != null) {
//                existingClient.setVip(clientDTO.isVip());
//                existingClient.setDriveLicense(clientDTO.isDriveLicense());
//
//                // Обновляем пользователя
//                User existingUser = existingClient.getUser();
//                existingUser.setLogin(clientDTO.getLogin());
//                existingUser.setPassword(clientDTO.getPassword());
//
//                // Обновляем персону
//                Person existingPerson = existingUser.getPerson();
//                existingPerson.setFirstName(clientDTO.getFirstName());
//                existingPerson.setLastName(clientDTO.getLastName());
//                existingPerson.setPhone(clientDTO.getPhone());
//                existingPerson.setEmail(clientDTO.getEmail());
//                existingPerson.setBirthDate(clientDTO.getBirthDate());
//
//                // Сохранение изменений
//                session.update(existingPerson);
//                session.update(existingUser);
//                session.update(existingClient);
//            }
//
//            session.getTransaction().commit();
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    public void updateClient(ClientDTO clientDTO) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();

            // Получаем клиента по логину
            User existingUser = session.createQuery("FROM User u WHERE u.login = :login", User.class)
                    .setParameter("login", clientDTO.getLogin())
                    .uniqueResult();

            if (existingUser != null) {
                Client existingClient = existingUser.getClient(); // Получаем клиента через пользователя
                existingClient.setVip(clientDTO.isVip());
                existingClient.setDriveLicense(clientDTO.isDriveLicense());

                // Обновляем персону
                Person existingPerson = existingUser.getPerson();
                existingPerson.setFirstName(clientDTO.getFirstName());
                existingPerson.setLastName(clientDTO.getLastName());
                existingPerson.setPhone(clientDTO.getPhone());
                existingPerson.setEmail(clientDTO.getEmail());
                existingPerson.setBirthDate(clientDTO.getBirthDate());

                // Сохранение изменений
                session.update(existingPerson);
                session.update(existingUser);
                session.update(existingClient);
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
