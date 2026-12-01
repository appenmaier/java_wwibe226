package model;

/**
 * A device that can be connected to and disconnected from a power supply.
 */
public interface WiredDevice {

   /** Connects the device to the power supply. */
   void plugIn();

   /** Disconnects the device from the power supply. */
   void pullThePlug();

}
