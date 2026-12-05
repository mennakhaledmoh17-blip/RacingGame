/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.track;

/**
 *
 * @author Acer
 */
public class FinishLine {
    private double x;
    private double y;
    private double width;
    private double height;

    public FinishLine(double x, double y, double width, double height){
         if (!Double.isFinite(x) || !Double.isFinite(y)
            || !Double.isFinite(width) || !Double.isFinite(height)
            || width <= 0 || height <= 0) {

        throw new IllegalArgumentException("Invalid FinishLine values");
        }

        
        this.x=x;
        this.y=y;
        this.width=width;
        this.height=height;
    }

    public boolean contains(double x, double y) 
    {
        return x >= this.x &&
               x <= this.x + width &&
               y >= this.y &&
               y <= this.y + height;
    }

    public double getX()
    {
        return x;
    }

    public double getY()
    {
        return y;
    }

    public double getWidth()
    {
        return width;
    }

    public double getHeight() 
    {
        return height;
    }
}

