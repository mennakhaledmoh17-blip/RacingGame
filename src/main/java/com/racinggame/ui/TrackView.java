/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.ui;
import com.racinggame.track.Track;
import com.racinggame.track.Checkpoint;
import com.racinggame.track.FinishLine;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Ellipse;
import javafx.scene.paint.Color;


/**
 *
 * @author Acer
 */

public class TrackView extends Pane {

    public TrackView(Track track) {

        setPrefSize(1000, 700);

    
        Rectangle background=new Rectangle(0, 0, 1000, 700);
        background.setFill(Color.FORESTGREEN);

        
        Ellipse outerRoad=new Ellipse(500, 350, 420, 260);
        outerRoad.setFill(Color.GRAY);
        outerRoad.setStroke(Color.WHITE);
        outerRoad.setStrokeWidth(3);

        
        Ellipse innerGrass=new Ellipse(500, 350, 230, 110);
        innerGrass.setFill(Color.FORESTGREEN);
        innerGrass.setStroke(Color.WHITE);
        innerGrass.setStrokeWidth(3);

        getChildren().addAll(
                background,
                outerRoad,
                innerGrass
        );

      
        for (Checkpoint checkpoint : track.getCheckpoints()) {

            Rectangle checkpointView=new Rectangle(
                    checkpoint.getX(),
                    checkpoint.getY(),
                    checkpoint.getWidth(),
                    checkpoint.getHeight()
            );

            checkpointView.setFill(Color.rgb(0, 150, 255, 0.5));
            checkpointView.setStroke(Color.BLUE);

            getChildren().add(checkpointView);
        }

        
        FinishLine finishLine=track.getFinishLine();

        Rectangle finishLineView=new Rectangle(
                finishLine.getX(),
                finishLine.getY(),
                finishLine.getWidth(),
                finishLine.getHeight()
        );

        finishLineView.setFill(Color.WHITE);
        finishLineView.setStroke(Color.BLACK);

        getChildren().add(finishLineView);
    }
}

