package model;

import java.util.ArrayList;
import java.util.List;

/**
 * A backpack that can hold a limited number of tools.
 */
public class Backpack implements Equippable {

   private final List<String> tools;
   private final int maxSize;

   /**
    * Creates an empty backpack with the given capacity.
    *
    * @param maxSize the maximum number of tools the backpack can hold
    */
   public Backpack(int maxSize) {
      tools = new ArrayList<>();
      this.maxSize = maxSize;
   }

   public List<String> getTools() {
      return tools;
   }

   /**
    * Adds the given tool to the backpack unless it is already full.
    *
    * @param tool the tool identifier
    */
   @Override
   public void equip(String tool) {
      if (isFullyEquipped()) {
         return;
      }

      tools.add(tool);
   }

   /**
    * Checks whether the backpack has reached its capacity.
    *
    * @return {@code true} if the backpack holds {@code maxSize} tools
    */
   @Override
   public boolean isFullyEquipped() {
      return tools.size() == maxSize;
   }

   @Override
   public String toString() {
      return "Backpack [tools=" + tools + ", maxSize=" + maxSize + "]";
   }

}
