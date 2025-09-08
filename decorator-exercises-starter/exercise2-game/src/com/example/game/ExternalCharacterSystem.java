package com.example.game;

public class ExternalCharacterSystem {
    private String characterName;
    private int movementSpeed;
    private int attackDamage;
    private String skinFile;
    
    public ExternalCharacterSystem(String name, int movement, int attack, String skin) {
        this.characterName = name;
        this.movementSpeed = movement;
        this.attackDamage = attack;
        this.skinFile = skin;
    }
    
    public void performMovement() {
        System.out.println(characterName + " moves at speed " + movementSpeed + " with skin " + skinFile);
    }
    
    public void executeAttack() {
        System.out.println(characterName + " attacks for " + attackDamage + " damage with skin " + skinFile);
    }
    
    public int getMovement() { return movementSpeed; }
    public int getAttack() { return attackDamage; }
    public String getSkin() { return skinFile; }
    public String getName() { return characterName; }
}