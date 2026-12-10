package main;

import java.util.ArrayList;

import model.AstronautFigure;
import model.Backpack;
import model.Equippable;
import model.LegoFigure;
import model.LegoFigureHead;
import model.LegoFigureLegs;
import model.LegoFigureTorso;
import model.PirateFigure;

/**
 * Demo 34: demonstrates interfaces across class hierarchies by equipping LEGO figures and backpacks
 * through the common {@link Equippable} type.
 */
public class D34_Repetition5 {

   public static void main(String[] args) {
      ArrayList<Equippable> equippables = new ArrayList<>();

      LegoFigure figure1 =
            new LegoFigure(LegoFigureHead.DEFAULT, LegoFigureTorso.OUTLAW, LegoFigureLegs.DEFAULT);

      AstronautFigure figure2 = new AstronautFigure(true);
      AstronautFigure figure3 = new AstronautFigure(false);

      PirateFigure figure4 = new PirateFigure(LegoFigureLegs.PIRATE);
      PirateFigure figure5 = new PirateFigure(LegoFigureLegs.DEFAULT);
      PirateFigure figure6 = new PirateFigure(LegoFigureLegs.DEFAULT);

      Backpack backpack1 = new Backpack(5);
      Backpack backpack2 = new Backpack(10);

      equippables.add(figure1); // Upcast
      equippables.add(figure2); // Upcast
      equippables.add(figure3); // Upcast
      equippables.add(figure4); // Upcast
      equippables.add(figure5); // Upcast
      equippables.add(figure6); // Upcast
      equippables.add(backpack1); // Upcast
      equippables.add(backpack2); // Upcast

      for (Equippable e : equippables) {
         e.equip("Pistol"); // Dynamic Polymorphism
         e.equip("Sword"); // Dynamic Polymorphism
         e.equip("Scanner"); // Dynamic Polymorphism
         e.equip("Pencil"); // Dynamic Polymorphism
         System.out.println(e);

         if (e instanceof LegoFigure) {
            LegoFigure legoFigure = (LegoFigure) e; // Downcast
            legoFigure.walk();
         }
      }
   }

}
