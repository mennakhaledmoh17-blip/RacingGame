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
public class Boost extends TrackObject {

    private double boostMultiplier;
    private double duration;

    public Boost(double x, double y, double width, double height,double boostMultiplier, double duration) {

        super(x, y, width, height);

         if (!Double.isFinite(boostMultiplier) || boostMultiplier <= 1
            || !Double.isFinite(duration) || duration <= 0) {
        throw new IllegalArgumentException("Invalid boost values");
        }
        
        this.boostMultiplier = boostMultiplier;
        this.duration = duration;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.applyBoost(boostMultiplier, duration);
        deactivate();
    }
}
