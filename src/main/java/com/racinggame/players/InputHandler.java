/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.players;

/**
 *
 * @author hp
 */
public class InputHandler {
    
   private boolean accelerating;
    private boolean braking;
    private boolean left;
    private boolean right;

    public void setAccelerating(boolean value) {
        accelerating = value;
    }

    public void setBraking(boolean value) {
        braking = value;
    }

    public void setLeft(boolean value) {
        left = value;
    }

    public void setRight(boolean value) {
        right = value;
    }

    public boolean isAccelerating() {
        return accelerating;
    }

    public boolean isBraking() {
        return braking;
    }

    public boolean isLeft() {
        return left;
    }

    public boolean isRight() {
        return right;
    } 
    
   
    
}
