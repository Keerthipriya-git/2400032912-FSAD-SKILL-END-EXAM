package com.klef.fsad.exam.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "shipment")
public class Shipment {

    @Id
    private Long shipmentId;   

    private String name;
    private Date date;
    private String status;

    
    public Shipment() {}

    public Shipment(Long shipmentId, String name, Date date, String status) {
        this.shipmentId = shipmentId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}