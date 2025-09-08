package com.example.game;

public class OldGameCharacterAdapter implements Character {
    private OldGameCharacter oldCharacter;
    
    public OldGameCharacterAdapter(OldGameCharacter oldCharacter) {
        this.oldCharacter = oldCharacter;
    }
    
    @Override
    public void move() {
        oldCharacter.walk();
    }
    
    @Override
    public void attack() {
        oldCharacter.strike();
    }
    
    @Override
    public int getSpeed() {
        return oldCharacter.getVelocity();
    }
    
    @Override
    public int getDamage() {
        return oldCharacter.getPower();
    }
    
    @Override
    public String getSprite() {
        return oldCharacter.getTexture();
    }
}