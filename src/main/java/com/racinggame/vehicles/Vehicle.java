/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.vehicles;

import com.racinggame.players.InputHandler;
/**
 *
 * @author hp
 */
public abstract class Vehicle {
    
    
    private String name;
    private double maxSpeed;
    private double acceleration;
    private double handling;
    
    private double speed;
    private double x;
    private double y;
    private double heading;


    public Vehicle(String name, double maxSpeed,
                   double acceleration, double handling) {

        this.name = name;
        this.maxSpeed = maxSpeed;
        this.acceleration = acceleration;
        this.handling = handling;
        
        this.speed = 0;
        this.x = 0;
        this.y = 0;
        this.heading = 0;
    }


    
    public String getName() {
        return name;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getSpeed() {
        return speed;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getHeading() {
        return heading;
    }


    public void accelerate(double dt) {
        validateDeltaTime(dt);

        speed = Math.min(maxSpeed, speed + acceleration * dt);
    } 
    
    private void validateDeltaTime(double dt) {
    if (dt < 0) {
        throw new IllegalArgumentException("dt cannot be negative");
    }
     }

    
    
    
    
    public void brake(double dt) {
        validateDeltaTime(dt);

        speed = Math.max(0, speed - acceleration * dt);
    }

    
    
    
    
    public void steer(double direction, double dt) {
        validateDeltaTime(dt);

        direction = Math.max(-1, Math.min(1, direction));

        heading += direction * (handling / 100.0) * dt;
    }

    
    
    public void update(double dt, InputHandler input) {
        validateDeltaTime(dt);

        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }

        if (input.isAccelerating()) {
            accelerate(dt);
        }

        if (input.isBraking()) {
            brake(dt);
        }

        
        double direction = 0;

        
        if (input.isLeft()) {
            direction -= 1;
        }

        if (input.isRight()) {
            direction += 1;
        }

        steer(direction, dt);

        x += speed * Math.cos(heading) * dt;
        y += speed * Math.sin(heading) * dt;
    }

    
    
    protected void applySpeedPenalty(double penalty) {
        speed = Math.max(0, speed - Math.max(0, penalty));
    }

    public abstract void onCollision(double penalty);
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

