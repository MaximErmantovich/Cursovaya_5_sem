package com.example.cursach.server.DAO;

import com.example.cursach.server.DTO.CarDTO;
import com.example.cursach.server.Entities.Car;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.Year;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CarDAO implements GenericDAO<Car>{
    @Override
    public void save(Car entity) {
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
    public void update(Car entity) {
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
    public void delete(Car entity) {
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
    public Car findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Car.class, id);
        }
    }

    @Override
    public List<Car> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Car", Car.class).list();
        }
    }
    public List<Car> findUserCar() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Car", Car.class).list();
        }
    }
    public List<CarDTO> findAllCars() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Object[]> results = session.createQuery(
                            "SELECT c.vin, c.model, c.make, c.price, ch.color, ch.frame, ch.yearOfIssue " +
                                    "FROM Car c JOIN c.characteristics ch", Object[].class).getResultList();

            List<CarDTO> carDTOs = new ArrayList<>();
            for (Object[] result : results) {
                CarDTO carDTO = new CarDTO();
                carDTO.setVin((String) result[0]);
                carDTO.setModel((String) result[1]);
                carDTO.setMake((String) result[2]);
                carDTO.setPrice((Integer) result[3]);
                carDTO.setColor((String) result[4]);
                carDTO.setFrame((String) result[5]);
                carDTO.setYearOfIssue((Integer) result[6]);
                carDTOs.add(carDTO);
            }
            return carDTOs;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public List<String> findCarsByUserId(int userId) {
        List<String> vinNumbers = new ArrayList<>();
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Выполняем запрос для получения VIN-номеров
            vinNumbers = session.createQuery("SELECT c.vin FROM Car c WHERE c.client.id = :userId", String.class)
                    .setParameter("userId", userId)
                    .getResultList();

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
        return vinNumbers;
    }

}
