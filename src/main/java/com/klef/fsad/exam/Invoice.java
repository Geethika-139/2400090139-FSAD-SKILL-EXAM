package com.klef.fsad.exam;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name="invoice")
public class Invoice
{
    @Id
    private int id;

    @Column(name="productname")
    private String productname;

    @Column(name="date")
    private String date;

    @Column(name="status")
    private String status;

    @Column(name="price")
    private double price;

    public Invoice(){}

    public Invoice(int id, String productname, String date, String status, double price)
    {
        this.id = id;
        this.productname = productname;
        this.date = date;
        this.status = status;
        this.price = price;
    }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id = id;
    }

    public String getProductname()
    {
        return productname;
    }

    public void setProductname(String productname)
    {
        this.productname = productname;
    }

    public String getDate()
    {
        return date;
    }

    public void setDate(String date)
    {
        this.date = date;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    public double getPrice()
    {
        return price;
    }

    public void setPrice(double price)
    {
        this.price = price;
    }

    public String toString()
    {
        return id + " " + productname + " " + date + " " + status + " " + price;
    }
}