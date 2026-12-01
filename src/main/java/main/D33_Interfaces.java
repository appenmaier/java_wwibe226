package main;

import java.util.ArrayList;

import model.FlashLight;
import model.Light;
import model.LightBulb;
import model.TableLight;
import model.Toaster;
import model.WiredDevice;

/**
 * Demo 33: demonstrates interfaces, interface realization, and dynamic polymorphism
 * using light sources and wired devices.
 */
public class D33_Interfaces {

   public static void main(String[] args) {
      Toaster toaster1 = new Toaster();
      Toaster toaster2 = new Toaster();

      TableLight tableLight1 = new TableLight();
      TableLight tableLight2 = new TableLight();

      FlashLight flashLight = new FlashLight();

      /* Inheritance */
      ArrayList<Light> lights = new ArrayList<>();
      lights.add(tableLight1); // Upcast
      lights.add(tableLight2); // Upcast
      lights.add(flashLight); // Upcast

      for (Light light : lights) {
         light.switchOn(); // Dynamic Polymorphism
      }

      /* Realization */
      ArrayList<WiredDevice> wiredDevices = new ArrayList<>();
      wiredDevices.add(toaster1); // Upcast
      wiredDevices.add(toaster2); // Upcast
      wiredDevices.add(tableLight1); // Upcast
      wiredDevices.add(tableLight2); // Upcast

      for (WiredDevice wiredDevice : wiredDevices) {
         wiredDevice.plugIn(); // Dynamic Polymorphism
         if (wiredDevice instanceof TableLight tableLight) { // Downcast
            tableLight.changeLightBulb(new LightBulb("red"));
            System.out.println(tableLight);
         }
      }
   }

}
