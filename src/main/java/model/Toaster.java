package model;

/**
 * A simple toaster that can be plugged into and unplugged from a power supply.
 */
public class Toaster implements WiredDevice {

   @Override
   public void plugIn() {
      System.out.println("I'm connected");
   }

   @Override
   public void pullThePlug() {
      System.out.println("I'm disconnected");
   }

}
