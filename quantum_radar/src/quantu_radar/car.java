/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quantu_radar;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class car {
    private int plate;
    private String date;
    private String type;
    private double speed;
    private Boolean belt;
    private List<String> violations=new ArrayList<String>();
    private int amount=0;
    
    public car(int plate, String date, String type,double speed,Boolean belt){
        this.plate=plate;
        this.date=date;
        this.type=type;
        this.speed=speed;
        this.belt=belt;
        if (!belt) {
            violations.add("- Seatbelt not fastned : 100 EGP");
            amount+=100;
        }
        if(type.equals("truck") && speed>60){
            violations.add("- Speed of "+speed+" exceeded max allowed 60 : 1000 EGP");
            amount+=1000;
        }
        if(type.equals("Private car") && speed>80){
            violations.add("- Speed of "+speed+" exceeded max allowed 80 : 300 EGP");
            amount+=300;
        }
    }
    
    public int getplate(){
        return plate;
    }
    public int getamount(){
        return amount;
    }
    public List<String> getviolations(){
        return violations;
    }
    
    
}
