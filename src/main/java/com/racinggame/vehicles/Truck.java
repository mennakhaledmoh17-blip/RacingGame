/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.vehicles;

/**
 *
 * @author hp
 */
public class Truck extends Vehicle{
    
     public Truck() {
        super("Truck", 180, 70, 50);
    }

    @Override
    public void onCollision(double penalty) {
        applySpeedPenalty(penalty * 0.5);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
