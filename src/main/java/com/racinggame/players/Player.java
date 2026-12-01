/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.players;

import com.racinggame.vehicles.Vehicle;
/**
 *
 * @author hp
 */
public class Player {
    private String name;
    private Vehicle vehicle;
    private InputHandler inputHandler;
    private int lapCount;
    private int currentCheckpointIndex;

    
    
    public Player(String name, Vehicle vehicle) {
        this.name = name;
        this.vehicle = vehicle;
        this.inputHandler = new InputHandler();

        this.lapCount = 0;
        this.currentCheckpointIndex = 0;
    }

    
    public String getName() {
          return name;
}
    
    public Vehicle getVehicle() {
        return vehicle;
    }

    public InputHandler getInputHandler() {
        return inputHandler;
    }

    public int getLapCount() {
        return lapCount;
    }

    public int getCurrentCheckpointIndex() {
        return currentCheckpointIndex;
    } 
    
 
}
