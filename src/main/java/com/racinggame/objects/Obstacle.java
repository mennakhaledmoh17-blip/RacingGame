/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.objects;
import com.racinggame.vehicles.Vehicle;

/**
 *
 * @author hp
 */
public class Obstacle extends TrackObject {

    private double speedPenalty;

    public Obstacle(double x, double y, double width,double height, double speedPenalty) {
        super(x, y, width, height);
         if (!Double.isFinite(speedPenalty) || speedPenalty < 0) {
        throw new IllegalArgumentException("Invalid speed penalty");
    }
        this.speedPenalty = speedPenalty;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.onCollision(speedPenalty);
         deactivate();
    }
}
