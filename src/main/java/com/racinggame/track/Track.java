/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.track;

import com.racinggame.objects.TrackObject;
import com.racinggame.objects.Obstacle;
import com.racinggame.objects.Boost;
import com.racinggame.objects.OilSpill;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Acer
 */

public class Track {
    private List<Checkpoint> checkpoints;
    private List<TrackObject> objects;
    private FinishLine finishLine;

    public Track() {
        checkpoints=new ArrayList<>();
        objects=new ArrayList<>();
        
        checkpoints.add(new Checkpoint(760, 460, 40, 40));
        checkpoints.add(new Checkpoint(800, 200, 40, 40));
        checkpoints.add(new Checkpoint(480, 95, 40, 40));
        checkpoints.add(new Checkpoint(100, 310, 40, 40));

        finishLine = new FinishLine(490, 460, 20, 150);
    
    
        // Obstacles
    objects.add(new Obstacle(500, 130, 35, 35, 10));
    objects.add(new Obstacle(870, 350, 35, 35, 10));

    // Boosts
    objects.add(new Boost(500, 570, 35, 35, 1.5, 2));

    // Oil Spill
    objects.add(new OilSpill(130, 350, 35, 35, 1));
    }
    
    public List<Checkpoint> getCheckpoints() 
    {
        return checkpoints;
    }

    public List<TrackObject> getObjects()
    {
        return objects;
    }

    public FinishLine getFinishLine()
    {
        return finishLine;
    }

    public boolean isOnRoad(double x, double y) {
        
        double outerX=(x-500) / 420;
        double outerY=(y-350) / 260;

        boolean insideOuter = (outerX * outerX + outerY * outerY) <= 1;

        double innerX=(x-500) / 230;
        double innerY=(y-350) / 110;

        boolean insideInner=(innerX * innerX + innerY * innerY) < 1;

        return insideOuter && !insideInner;
    }
}
