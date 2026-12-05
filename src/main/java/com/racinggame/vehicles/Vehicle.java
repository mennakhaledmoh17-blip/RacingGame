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
    
    private double boostMultiplier = 1.0;
    private double boostRemainingTime = 0;
    private double oilSpillRemainingTime = 0;
    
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
    public double getAcceleration() {
    return acceleration;
    }

    public double getHandling() {
        return handling;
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
    
    public void setPosition(double x, double y) {
    this.x = x;
    this.y = y;
    }

    public void setHeading(double heading) {
        this.heading = heading;
    }
    public void reset(double x, double y, double heading) {
    this.x = x;
    this.y = y;
    this.heading = heading;

    speed = 0;

    boostMultiplier = 1.0;
    boostRemainingTime = 0;
    oilSpillRemainingTime = 0;
    }


    public void accelerate(double dt) {
        validateDeltaTime(dt);

        speed = Math.min(maxSpeed, speed + acceleration * dt);
    }
    
    /**public void accelerate(double dt) {
    validateDeltaTime(dt);

    double currentMaxSpeed = maxSpeed * boostMultiplier;

    speed = Math.min(currentMaxSpeed,speed + acceleration * dt);
   }**/
    
   private void validateDeltaTime(double dt) {
    if (!Double.isFinite(dt) || dt < 0) {
        throw new IllegalArgumentException("Invalid dt");
    }
   }

    
    public void brake(double dt) {
        validateDeltaTime(dt);

        speed = Math.max(0, speed - acceleration * dt);
    }

    
    
    public void steer(double direction, double dt) {
        validateDeltaTime(dt);

        if (oilSpillRemainingTime > 0) {
        return;
    }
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
        updateTemporaryEffects(dt);
    }

    
    
    protected void applySpeedPenalty(double penalty) {
        speed = Math.max(0, speed - Math.max(0, penalty));
    }
    
    
    public void applyBoost(double multiplier, double duration) {

    if (!Double.isFinite(multiplier) || multiplier <= 1 ||
        !Double.isFinite(duration) || duration <= 0) {
        throw new IllegalArgumentException("Invalid boost values");
    }

    double newMultiplier = Math.max(boostMultiplier, multiplier);

    speed *= newMultiplier / boostMultiplier;

    boostMultiplier = newMultiplier;
    boostRemainingTime = Math.max(boostRemainingTime, duration);

    speed = Math.min(speed, maxSpeed * boostMultiplier);
    }
    
    
    public void applyOilSpill(double duration) {

    if (!Double.isFinite(duration) || duration <= 0) {
        throw new IllegalArgumentException("Invalid oil spill duration");
    }

    oilSpillRemainingTime = Math.max(oilSpillRemainingTime, duration);
    }
    
    
    private void updateTemporaryEffects(double dt) {

    if (boostRemainingTime > 0) {

        boostRemainingTime -= dt;

        if (boostRemainingTime <= 0) {

            boostRemainingTime = 0;
            boostMultiplier = 1.0;

            speed = Math.min(speed, maxSpeed);
        }
    }

    if (oilSpillRemainingTime > 0) {

        oilSpillRemainingTime -= dt;

        if (oilSpillRemainingTime < 0) {
            oilSpillRemainingTime = 0;
        }
    }
   }

    public abstract void onCollision(double penalty);
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

