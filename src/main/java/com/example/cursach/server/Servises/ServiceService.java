package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.CarDAO;
import com.example.cursach.server.DAO.HibernateUtil;
import com.example.cursach.server.DAO.ServiceDAO;
import com.example.cursach.server.Entities.Car;
import com.example.cursach.server.Entities.Service;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ServiceService implements GenericService<Service>{
    private final ServiceDAO serviceDAO = new ServiceDAO();

    @Override
    public void save(Service service) {
        serviceDAO.save(service);
    }

    @Override
    public void update(Service service) {
        serviceDAO.update(service);
    }

    @Override
    public void delete(int id) {
        Service service = serviceDAO.findById(id);
        if (service != null) {
            serviceDAO.delete(service);
        }
    }
    public void deleteService(Service service) {
        serviceDAO.delete(service);
    }
    @Override
    public Service findById(int id) {
        return serviceDAO.findById(id);
    }

    @Override
    public List<Service> findAll() {
        return serviceDAO.findAll();
    }
    public Integer getServiceIdByName(String serviceName) {
        Transaction transaction = null;
        Integer serviceId = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Используем HQL для получения ID услуги по имени
            Query<Integer> query = session.createQuery("SELECT s.id FROM Service s WHERE s.work = :serviceName", Integer.class);
            query.setParameter("serviceName", serviceName);
            serviceId = query.uniqueResult(); // Получаем уникальный результат

            transaction.commit(); // Завершаем транзакцию
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Откатываем транзакцию в случае ошибки
            }
            e.printStackTrace();
        }

        return serviceId; // Возвращаем ID услуги или null, если не найдено
    }

    public List<String> findAllServiceNames(){
        return serviceDAO.findAllServiceNames();
    }
}
