package com.example.game;

public class OldGameCharacter {
    private int velocity;
    private int power;
    private String texture;
    
    public OldGameCharacter(int velocity, int power, String texture) {
        this.velocity = velocity;
        this.power = power;
        this.texture = texture;
    }
    
    public void walk() {
        System.out.println("Walking with velocity " + velocity + " using texture " + texture);
    }
    
    public void strike() {
        System.out.println("Striking with power " + power + " using texture " + texture);
    }
    
    public int getVelocity() { return velocity; }
    public int getPower() { return power; }
    public String getTexture() { return texture; }
}