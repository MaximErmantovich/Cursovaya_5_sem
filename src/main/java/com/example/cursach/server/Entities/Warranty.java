package com.example.cursach.server.Entities;
/*
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
*/

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "warranty")

public class Warranty implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "warranty_start")
    private Date warrantyStart;

    @Column(name = "warranty_end")
    private Date warrantyEnd;

    @Column(name = "warranty_text")
    private String warrantyText;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getWarrantyStart() {
        return warrantyStart;
    }

    public void setWarrantyStart(Date warrantyStart) {
        this.warrantyStart = warrantyStart;
    }

    public Date getWarrantyEnd() {
        return warrantyEnd;
    }

    public void setWarrantyEnd(Date warrantyEnd) {
        this.warrantyEnd = warrantyEnd;
    }

    public String getWarrantyText() {
        return warrantyText;
    }

    public void setWarrantyText(String warrantyText) {
        this.warrantyText = warrantyText;
    }

}

