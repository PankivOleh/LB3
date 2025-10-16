package org.example;
import Droids.*;
import Game.Player;

import java.util.ArrayList;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        ArrayList<Droid> droids = new ArrayList<>();
        AttackDroid attackDroid = new AttackDroid("attacker1" , 100, 15 );
        DefensiveDroid defensiveDroid = new DefensiveDroid("defender1" , 100 , 15);
        RepairDroid repairDroid = new RepairDroid("repairer1" , 100 , 15, 15);
        droids.add(attackDroid);
        droids.add(defensiveDroid);
        droids.add(repairDroid);
        ArrayList<Droid> droids2 = new ArrayList<>();
        AttackDroid attackDroid2 = new AttackDroid("attacker2" , 100, 15 );
        DefensiveDroid defensiveDroid2 = new DefensiveDroid("defender2" , 100 , 15);
        RepairDroid repairDroid2 = new RepairDroid("repairer2" , 100 , 15, 15);
        droids2.add(attackDroid2);
        droids2.add(defensiveDroid2);
        droids2.add(repairDroid2);
        for(Droid droid:droids){
           System.out.println(droid.toString());
        }
        System.out.println("---------------------------------------");
        for(Droid droid:droids2){
            System.out.println(droid.toString());
        }
        while(droids.get(1).getHp()>0){
            droids2.get(0).attack(droids.get(1));
            System.out.println(droids.get(1).toString());
            System.out.println("---------------------------------------");
        }
        System.out.println(droids2.get(0).toString());
        while(droids.get(0).getHp()>0){
            droids2.get(0).attack(droids.get(0));
            System.out.println(droids.get(0).toString());
            System.out.println("---------------------------------------");
        }
        System.out.println(droids2.get(0).toString());
        while(droids.get(2).getHp()>0){
            droids2.get(0).attack(droids.get(2));
            System.out.println(droids.get(2).toString());
            System.out.println("---------------------------------------");
        }
        System.out.println(droids2.get(0).toString());
        Player player1 = new Player("Oleg");
        player1.crateTeam();
        player1.showTeam();
    }
}