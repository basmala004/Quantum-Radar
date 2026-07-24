/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package quantu_radar;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */


public class Quantu_radar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         List<car> cars = new ArrayList<>();
        cars.add(new car(1234, "2026-07-25", "Private car", 95, false));
        cars.add(new car(5678, "2026-07-25", "truck", 70, true));
        cars.add(new car(9012, "2026-07-25", "Private car", 75, true));
        cars.add(new car(3456, "2026-07-25", "truck", 55, false));
        
        for(car c:cars){
            System.out.println("Traffic for car "+c.getplate());
            System.out.println("Total amount: "+c.getamount()+" EGP");
            System.out.println("Violations:");
            if(c.getviolations().isEmpty()) System.out.println("NO VIOLATIONS !!");
            else{
                for(String v : c.getviolations()){
                    System.out.println(v);
                }
            }
            
            System.out.println("-------");
        }
        
    }
    
}
