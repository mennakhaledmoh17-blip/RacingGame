/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.racinggame.game;

import com.racinggame.players.Player;
import com.racinggame.vehicles.Vehicle;
import com.racinggame.track.Track;
import com.racinggame.track.Checkpoint;
import com.racinggame.track.FinishLine;

import java.util.List;

public class RaceManager {

    private Player player1;
    private Player player2;

    private Track track;
    private CollisionHandler collisionHandler;

    private int requiredLaps;

    private Player winner;

    private double raceTime;
    private boolean raceStarted;

    // Previous positions, used to detect entering a checkpoint or finish line
    private double player1PreviousX;
    private double player1PreviousY;

    private double player2PreviousX;
    private double player2PreviousY;


    // Constructor
    public RaceManager(Player player1, Player player2,
                       Track track, int requiredLaps) {

        if (player1 == null || player2 == null || track == null) {
            throw new IllegalArgumentException(
                    "Players and track cannot be null."
            );
        }

        if (requiredLaps <= 0) {
            throw new IllegalArgumentException(
                    "Required laps must be greater than zero."
            );
        }

        this.player1 = player1;
        this.player2 = player2;
        this.track = track;

        this.requiredLaps = requiredLaps;

        this.collisionHandler = new CollisionHandler();

        this.winner = null;
        this.raceTime = 0;
        this.raceStarted = false;

        savePreviousPositions();
    }


    // Start or restart the race
    public void startRace() {

        player1.resetRaceProgress();
        player2.resetRaceProgress();

        winner = null;
        raceTime = 0;

        savePreviousPositions();

        raceStarted = true;
    }


    // Update the race during each game-loop frame
    public void update(double dt) {

        if (!raceStarted || dt <= 0) {
            return;
        }

        // Update race timer
        raceTime += dt;

        // Check track boundaries
        collisionHandler.checkTrackBounds(player1, track);
        collisionHandler.checkTrackBounds(player2, track);

        // Check obstacles and other track objects
        collisionHandler.checkCollisions(player1, track);
        collisionHandler.checkCollisions(player2, track);

        // Update checkpoint and lap progress
        updatePlayerProgress(player1);
        updatePlayerProgress(player2);

        // Check if someone has won
        checkWinner();

        // Save positions for the next frame
        savePreviousPositions();
    }


    // Update one player's checkpoint and lap progress
    public void updatePlayerProgress(Player player) {

        if (!raceStarted || player == null) {
            return;
        }

        Vehicle vehicle = player.getVehicle();

        double currentX = vehicle.getX();
        double currentY = vehicle.getY();

        double previousX;
        double previousY;

        if (player == player1) {
            previousX = player1PreviousX;
            previousY = player1PreviousY;
        } else if (player == player2) {
            previousX = player2PreviousX;
            previousY = player2PreviousY;
        } else {
            return;
        }

        List<Checkpoint> checkpoints = track.getCheckpoints();

        int currentIndex = player.getCurrentCheckpointIndex();

        // Check the next required checkpoint
        if (currentIndex < checkpoints.size()) {

            Checkpoint nextCheckpoint = checkpoints.get(currentIndex);

            boolean wasInside =
                    nextCheckpoint.contains(previousX, previousY);

            boolean isInside =
                    nextCheckpoint.contains(currentX, currentY);

            // Count only when the vehicle enters the checkpoint
            if (!wasInside && isInside) {
                player.advanceCheckpoint();
            }
        }

        // All checkpoints have been passed in order
        else {

            FinishLine finishLine = track.getFinishLine();

            boolean wasInside =
                    finishLine.contains(previousX, previousY);

            boolean isInside =
                    finishLine.contains(currentX, currentY);

            // Count a lap only when entering the finish line
            if (!wasInside && isInside) {

                player.incrementLapCount();

                // Start checking checkpoints again for the next lap
                player.resetCheckpointIndex();
            }
        }
    }


    // Check whether one of the players has completed the required laps
    public void checkWinner() {

        if (!raceStarted) {
            return;
        }

        if (player1.getLapCount() >= requiredLaps) {

            winner = player1;
            raceStarted = false;

        } else if (player2.getLapCount() >= requiredLaps) {

            winner = player2;
            raceStarted = false;
        }
    }


    // Save both vehicles' current positions
    private void savePreviousPositions() {

        player1PreviousX = player1.getVehicle().getX();
        player1PreviousY = player1.getVehicle().getY();

        player2PreviousX = player2.getVehicle().getX();
        player2PreviousY = player2.getVehicle().getY();
    }


    // Getters
    public Player getWinner() {
        return winner;
    }

    public double getRaceTime() {
        return raceTime;
    }
}

