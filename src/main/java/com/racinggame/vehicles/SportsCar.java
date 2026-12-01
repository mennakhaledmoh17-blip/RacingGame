/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.vehicles;

/**
 *
 * @author hp
 */
public class SportsCar extends Vehicle{
    
    
    public SportsCar() {
        super("SportsCar", 300, 150, 100);
    }

    @Override
    public void onCollision(double penalty) {
        applySpeedPenalty(penalty * 1);
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
