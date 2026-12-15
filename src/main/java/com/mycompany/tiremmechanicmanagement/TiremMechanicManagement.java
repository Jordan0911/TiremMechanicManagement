/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiremmechanicmanagement;

/**
 *
 * @author colombo.jordan
 */
public class TiremMechanicManagement {

    public static void main(String[] args) {
        TireSeller q=new TireSeller("Rossi.FC");
        Tire w=new Tire("aiglub","winter tires",30);
        Tire s=new Tire("saytok","summer tires",30);
        q.AddTire(w);
        q.AddTire(s);
        System.out.println(q.FindTire("aiglub"));
        TireMechanic t=new TireMechanic("generic chop shop");
        t.RegisterIntervention("AKLG20", "Hole repair", 3);
        t.RegisterIntervention("JK43V", "Tire inversion", 3);
        t.RegisterIntervention("PG2SO", "Calibration", 3);
        t.RegisterSubstitution(q, "saytok", "BRN4VR", "Substitution", 2);
        t.RegisterSubstitution(q, "error_test", "BRN4VR", "Substitution", 2);
        System.out.println(t.FindTotalMoney());
    }
}
