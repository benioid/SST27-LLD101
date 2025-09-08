package com.example.game;

/**
 * Starter demo using only the base character.
 * TODOs guide you to implement decorators and compose them.
 */
public class GameDemo {
    public static void main(String[] args) {
        Character base = new BaseCharacter();

        System.out.println("--- Base ---");
        base.move();
        base.attack();

        System.out.println("\n--- Using Adapter Pattern ---");
        
        // Adapting Old Game Character System
        OldGameCharacter oldChar = new OldGameCharacter(8, 15, "warrior.png");
        Character adaptedOldChar = new OldGameCharacterAdapter(oldChar);
        System.out.println("Adapted Old Character:");
        adaptedOldChar.move();
        adaptedOldChar.attack();
        
        // Adapting External Character System
        ExternalCharacterSystem externalChar = new ExternalCharacterSystem("Mage", 6, 20, "mage_staff.png");
        Character adaptedExternalChar = new ExternalCharacterAdapter(externalChar);
        System.out.println("\nAdapted External Character:");
        adaptedExternalChar.move();
        adaptedExternalChar.attack();
        
        // Show compatibility - all implement Character interface
        System.out.println("\n--- Demonstrating Interface Compatibility ---");
        Character[] characters = {base, adaptedOldChar, adaptedExternalChar};
        for (int i = 0; i < characters.length; i++) {
            System.out.println("Character " + (i+1) + " - Speed: " + characters[i].getSpeed() + 
                             ", Damage: " + characters[i].getDamage() + 
                             ", Sprite: " + characters[i].getSprite());
        }
    }
}
