package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.WarrantyDAO;
import com.example.cursach.server.Entities.Warranty;

import java.util.List;

public class WarrantyService implements GenericService<Warranty> {
    private final WarrantyDAO warrantyDAO = new WarrantyDAO();

    @Override
    public void save(Warranty warranty) {
        warrantyDAO.save(warranty);
    }

    @Override
    public void update(Warranty warranty) {
        warrantyDAO.update(warranty);
    }

    @Override
    public void delete(int id) {
        Warranty warranty = warrantyDAO.findById(id);
        if (warranty != null) {
            warrantyDAO.delete(warranty);
        }
    }
    @Override
    public Warranty findById(int id) {
        return warrantyDAO.findById(id);
    }

    @Override
    public List<Warranty> findAll() {
        return warrantyDAO.findAll();
    }
}

