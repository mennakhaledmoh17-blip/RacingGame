/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.game;
import com.racinggame.players.Player;
import com.racinggame.vehicles.Vehicle;
import com.racinggame.track.Track;
import com.racinggame.objects.TrackObject;


/**
 *
 * @author hp
 */

public class CollisionHandler {

    public void checkCollisions(Player player, Track track) {

        if (player == null || track == null) {
            return;
        }

        Vehicle vehicle = player.getVehicle();

        if (vehicle == null) {
            return;
        }

        double vehicleX = vehicle.getX();
        double vehicleY = vehicle.getY();

        for (TrackObject object : track.getObjects()) {

            if (object.isActive()
                    && vehicleX >= object.getX()
                    && vehicleX <= object.getX() + object.getWidth()
                    && vehicleY >= object.getY()
                    && vehicleY <= object.getY() + object.getHeight()) {

                object.applyEffect(vehicle);
            }
        }
    }

    public void checkTrackBounds(Player player, Track track) {

        if (player == null || track == null) {
            return;
        }

        Vehicle vehicle = player.getVehicle();

        if (vehicle == null) {
            return;
        }

        if (!track.isOnRoad(vehicle.getX(), vehicle.getY())) {

            double penalty = vehicle.getSpeed() * 0.1;

            vehicle.onCollision(penalty);
        }
    }
}
