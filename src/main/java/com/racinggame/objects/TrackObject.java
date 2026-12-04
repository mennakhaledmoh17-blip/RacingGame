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
public abstract class TrackObject {
    private double x;
    private double y;
    private double width;
    private double height;
    private boolean active;

    public TrackObject(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.active = true;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
     public boolean isActive() {
        return active;
    }
     public void deactivate() {
        active = false;
    }
     
     public abstract void applyEffect(Vehicle vehicle);
    
}
