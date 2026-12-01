package model;

/**
 * A LEGO figure specialized as a pirate; a figure with a wooden leg starts out as a pirate captain.
 */
public class PirateFigure extends LegoFigure {

   /* Attributes */
   private boolean isPirateCaptain;

   /* Methods */

   /**
    * Creates a pirate figure. A figure with pirate legs (a wooden leg) becomes a pirate captain.
    *
    * @param legs the leg assembly of this pirate
    */
   public PirateFigure(LegoFigureLegs legs) {
      super(LegoFigureHead.PIRATE, LegoFigureTorso.PIRATE, legs);

      // a pirate with a wooden leg is treated as the captain
      if (legs == LegoFigureLegs.PIRATE) {
         isPirateCaptain = true;
      }
   }

   /**
    * Deposes the captain. The captain loses the title; a figure that is not the captain is unaffected.
    */
   public void depose() {
      if (isPirateCaptain) {
         isPirateCaptain = false;
      }
   }

   public boolean isPirateCaptain() {
      return isPirateCaptain;
   }

   /**
    * Prints a walking message; a pirate with a wooden leg limps instead of walking normally.
    */
   @Override
   public void walk() {
      if (getLegs() == LegoFigureLegs.PIRATE) {
         System.out.println("I'm limping on my wooden leg");
      } else {
         super.walk();
      }
   }

   @Override
   public String toString() {
      return "PirateFigure [head=" + getHead() + ", torso=" + getTorso() + ", legs=" + getLegs()
            + ", headGear=" + getHeadGear() + ", leftTool=" + getLeftTool() + ", rightTool="
            + getRightTool() + ", isPirateCaptain=" + isPirateCaptain + "]";
   }

}
