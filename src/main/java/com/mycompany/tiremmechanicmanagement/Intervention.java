/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiremmechanicmanagement;

/**
 *
 * @author colombo.jordan
 */
public class Intervention 
{
    private String tag;
    private String intervention_type;
    private int quantity;
    private double singlePrice;
    
    public Intervention(String tag, String intervention_type, int quantity, double singlePrice) {
        this.tag = tag;
        this.intervention_type = intervention_type;
        this.quantity = quantity;
        this.singlePrice = singlePrice;
    }
    public String getTag() {
        return tag;
    }

    public String getInterventionType() {
        return intervention_type;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSinglePrice() {
        return singlePrice;
    }
    
    public double CalculatePrice()
    {
        double result;
        if(intervention_type.equals("substitution")==false)
        {          
            result=singlePrice*quantity;
            return result;
        }
        else if(intervention_type.equals("substitution")==true)
        {
            result=singlePrice+(15*quantity);
            return result; 
        }
        return 0;
    }
}
