/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiremmechanicmanagement;

import java.util.ArrayList;

public class TireSeller 
{
  private String name;  
  private ArrayList<Tire> tires;
  
    public TireSeller(String name) 
    {
        this.name = name;
    }
    void AddTire(Tire t)
    {
        tires.add(t);
    }
    Tire FindTire(String c)
    {
        for(int i=0;i<tires.size();i++)
        {
            if(tires.get(i).getCode()==c)
            {
               return tires.get(i);
            }
        }     
        return null;
    }
}
