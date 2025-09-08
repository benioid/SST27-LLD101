package com.example.game;

public class ExternalCharacterAdapter implements Character {
    private ExternalCharacterSystem externalSystem;
    
    public ExternalCharacterAdapter(ExternalCharacterSystem externalSystem) {
        this.externalSystem = externalSystem;
    }
    
    @Override
    public void move() {
        externalSystem.performMovement();
    }
    
    @Override
    public void attack() {
        externalSystem.executeAttack();
    }
    
    @Override
    public int getSpeed() {
        return externalSystem.getMovement();
    }
    
    @Override
    public int getDamage() {
        return externalSystem.getAttack();
    }
    
    @Override
    public String getSprite() {
        return externalSystem.getSkin();
    }
}