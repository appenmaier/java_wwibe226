package main;

import java.util.ArrayList;

import model.AstronautFigure;
import model.LegoFigure;
import model.LegoFigureHead;
import model.LegoFigureLegs;
import model.LegoFigureTorso;
import model.PirateFigure;

/**
 * Demo 32: demonstrates inheritance, upcasting and downcasting, and dynamic polymorphism
 * using a list of LEGO figures and their subclasses.
 */
public class D32_Repetition4 {

   public static void main(String[] args) {
      ArrayList<LegoFigure> legoFigures = new ArrayList<>();

      LegoFigure figure1 =
            new LegoFigure(LegoFigureHead.DEFAULT, LegoFigureTorso.OUTLAW, LegoFigureLegs.DEFAULT);

      AstronautFigure figure2 = new AstronautFigure(true);
      AstronautFigure figure3 = new AstronautFigure(false);

      PirateFigure figure4 = new PirateFigure(LegoFigureLegs.PIRATE);
      PirateFigure figure5 = new PirateFigure(LegoFigureLegs.DEFAULT);
      PirateFigure figure6 = new PirateFigure(LegoFigureLegs.DEFAULT);

      legoFigures.add(figure1);
      legoFigures.add(figure2); // Upcast
      legoFigures.add(figure3); // Upcast
      legoFigures.add(figure4); // Upcast
      legoFigures.add(figure5); // Upcast
      legoFigures.add(figure6); // Upcast

      for (LegoFigure figure : legoFigures) {
         figure.walk(); // Dynamic Polymorphism

         if (figure instanceof PirateFigure) {
            PirateFigure pirateFigure = (PirateFigure) figure; // Downcast
            pirateFigure.depose();
            // pattern-matching instanceof: the two preceding lines combined into one
         } else if (figure instanceof AstronautFigure astronautFigure) { // Downcast
            astronautFigure.setJetPack(true);
         }

         System.out.println(figure);
      }
   }

}
