/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tiremmechanicmanagement;

import java.util.ArrayList;
public class TireMechanic 
{
    private String name;  
    private ArrayList<Intervention> interventions;
    
    public TireMechanic(String name)
    {
        this.name = name;
    }
    public boolean RegisterIntervention(String plate,String interventionType,int n)
    {
        
        if(interventionType=="Hole repair")
        {
          Intervention i=new Intervention(plate,interventionType,n,20);
          interventions.add(i);
          return true;
        }
        else if(interventionType=="Tire inversion")
        {
          Intervention i=new Intervention(plate,interventionType,1,30);
          interventions.add(i);
          return true;
        }
        else if(interventionType=="Tire inversion")
        {
          Intervention i=new Intervention(plate,interventionType,1,50);
          interventions.add(i);
          return true;
        }       
        return false;
    }
    
    public boolean RegisterSubstitution(TireSeller seller,String tireCode,String plate,String interventionType,int n)
    {
        if(seller.FindTire(tireCode)!=null)
        {
            /*
            null disequivalence is being used so that if nothing is found code proceeds as usual and does not crash :3
            */
            Intervention i=new Intervention(plate,interventionType,n,seller.FindTire(tireCode).getPrice());
            interventions.add(i);
            return true;
        }
        
     return false;   
    }
    
    public double FindTotalMoney()
    {
        /*
        This format for FindTotalMoney allows me to keep the code cleaner thanks to precautions taken beforehand in Intervention
        */
        double result=0;
        for(int i=0;i<interventions.size();i++)
        {
            result+=interventions.get(i).CalculatePrice();
        }
        return result;
    }
}
