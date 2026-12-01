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
public class OilSpill extends TrackObject {

    private double duration;

    public OilSpill(double x, double y, double width,double height, double duration) {

        super(x, y, width, height);
        this.duration = duration;
    }

    @Override
    public void applyEffect(Vehicle vehicle) {
        vehicle.applyOilSpill(duration);
        deactivate();
    }
}
