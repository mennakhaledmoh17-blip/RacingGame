/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.game;
import com.racinggame.players.Player;
import com.racinggame.vehicles.Vehicle;
import com.racinggame.track.Track;

/**
 *
 * @author hp
 */

public class GameManager {

    private Player player1;
    private Player player2;
    private RaceManager raceManager;
    private boolean raceRunning;

    public GameManager(Player player1, Player player2,
                       Track track, int requiredLaps) {

        if (player1 == null || player2 == null || track == null) {
            throw new IllegalArgumentException(
                    "Players and track cannot be null."
            );
        }

        this.player1 = player1;
        this.player2 = player2;

        this.raceManager = new RaceManager(
                player1, player2, track, requiredLaps
        );

        this.raceRunning = false;
    }

    public void startRace() {

        raceManager.startRace();
        raceRunning = true;
    }

    public void update(double dt) {

        if (!Double.isFinite(dt) || dt < 0) {
            throw new IllegalArgumentException("Invalid dt.");
        }

        if (!raceRunning || dt == 0) {
            return;
        }

        Vehicle vehicle1 = player1.getVehicle();
        Vehicle vehicle2 = player2.getVehicle();

        vehicle1.update(dt, player1.getInputHandler());
        vehicle2.update(dt, player2.getInputHandler());

        raceManager.update(dt);

        if (raceManager.getWinner() != null) {
            raceRunning = false;
        }
    }

    public Player getWinner() {
        return raceManager.getWinner();
    }

    public double getRaceTime() {
        return raceManager.getRaceTime();
    }

    public boolean isRaceRunning() {
        return raceRunning;
    }
}
