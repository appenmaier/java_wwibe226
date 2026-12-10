package model;

/**
 * Describes something that can be equipped with tools and has a limited capacity for them.
 */
public interface Equippable {

   /**
    * Equips this object with the given tool unless it is already fully equipped.
    *
    * @param tool the tool identifier
    */
   void equip(String tool);

   /**
    * Checks whether this object cannot take any further tools.
    *
    * @return {@code true} if no more tools fit
    */
   boolean isFullyEquipped();

}
