package model;

/**
 * A LEGO figure specialized as an astronaut, optionally equipped with a jet pack.
 */
public class AstronautFigure extends LegoFigure {

   /* Attributes */
   private boolean hasJetPack;

   /* Methods */

   /**
    * Creates an astronaut figure equipped with a scanner.
    *
    * @param hasJetPack whether the astronaut is equipped with a jet pack
    */
   public AstronautFigure(boolean hasJetPack) {
      super(LegoFigureHead.DEFAULT, LegoFigureTorso.ASTRONAUT, LegoFigureLegs.DEFAULT);
      this.setRightTool("Scanner");
      this.hasJetPack = hasJetPack;
   }

   public void setJetPack(boolean hasJetPack) {
      this.hasJetPack = hasJetPack;
   }

   public boolean hasJetPack() {
      return hasJetPack;
   }

   /**
    * Prints a walking message that depends on whether a jet pack is equipped.
    */
   @Override
   public void walk() {
      if (hasJetPack) {
         System.out.println("I'm hovering in low gravity");
      } else {
         System.out.println("I'm stomping in my heavy power armor");
      }
   }

   @Override
   public String toString() {
      return "AstronautFigure [head=" + getHead() + ", torso=" + getTorso() + ", legs=" + getLegs()
            + ", headGear=" + getHeadGear() + ", leftTool=" + getLeftTool() + ", rightTool="
            + getRightTool() + ", hasJetPack=" + hasJetPack + "]";
   }

}
