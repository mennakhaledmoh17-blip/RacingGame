/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.vehicles;

/**
 *
 * @author hp
 */
public class Bike extends Vehicle {
    
    public Bike() {
        super("Bike", 230, 110, 150);
    }

    @Override
    public void onCollision(double penalty) {
        applySpeedPenalty(penalty * 1.5);
    }
    
    
    
}
