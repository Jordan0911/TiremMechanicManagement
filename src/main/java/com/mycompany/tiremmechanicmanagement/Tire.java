/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiremmechanicmanagement;


public class Tire
{
    private String code;
    private String dimension;
    private double price;
    public Tire(String code, String dimension, double price) {
        this.code = code;
        this.dimension = dimension;
        this.price = price;
    }
    
      public String getCode() {
        return code;
    }

    public String getDimension() {
        return dimension;
    }

    public double getPrice() {
        return price;
    }
}
