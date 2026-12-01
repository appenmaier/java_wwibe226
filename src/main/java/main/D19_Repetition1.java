package main;

import model.LegoFigure;
import model.LegoFigureHead;
import model.LegoFigureLegs;
import model.LegoFigureTorso;

/**
 * Demo 19: demonstrates object creation and method calls using LEGO figure models.
 */
public class D19_Repetition1 {

   public static void main(String[] args) {
      /* LEGO Figure Astronaut */
      LegoFigure astronaut = new LegoFigure(LegoFigureHead.DEFAULT,
            LegoFigureTorso.ASTRONAUT,
            LegoFigureLegs.DEFAULT);
      astronaut.setHeadGear("White Helmet");

      System.out.println(astronaut);
      astronaut.executeAction("Raise hand");

      System.out.println();

      /* LEGO Figure Knight */
      LegoFigure knight =
            new LegoFigure(LegoFigureHead.DEFAULT, LegoFigureTorso.KNIGHT, LegoFigureLegs.DEFAULT);
      knight.setHeadGear("Knight Helmet");
      knight.setLeftTool("Shield");
      // the second call overwrites the first: the last setter call wins
      knight.setRightTool("Axe");
      knight.setRightTool("Sword");

      // redKnight.present();
      System.out.println(knight);
      knight.walk();
      knight.executeAction("Attack with sword");
   }

}
