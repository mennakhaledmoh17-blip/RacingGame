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

    private double player1PreviousX;
    private double player1PreviousY;
    private double player2PreviousX;
    private double player2PreviousY;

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

    public void startRace() {

        player1.resetRaceProgress();
        player2.resetRaceProgress();

        winner = null;
        raceTime = 0;

        savePreviousPositions();

        raceStarted = true;
    }

    public void update(double dt) {

        if (!Double.isFinite(dt) || dt < 0) {
            throw new IllegalArgumentException("Invalid dt.");
        }

        if (!raceStarted || dt == 0) {
            return;
        }

        raceTime += dt;

        collisionHandler.checkTrackBounds(player1, track);
        collisionHandler.checkTrackBounds(player2, track);

        collisionHandler.checkCollisions(player1, track);
        collisionHandler.checkCollisions(player2, track);

        updatePlayerProgress(player1);
        updatePlayerProgress(player2);

        checkWinner();

        savePreviousPositions();
    }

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

        while (currentIndex < checkpoints.size()) {

            Checkpoint nextCheckpoint = checkpoints.get(currentIndex);

            if (crossesRectangle(
                    previousX, previousY,
                    currentX, currentY,
                    nextCheckpoint.getX(),
                    nextCheckpoint.getY(),
                    nextCheckpoint.getWidth(),
                    nextCheckpoint.getHeight())) {

                player.advanceCheckpoint();
                currentIndex++;

            } else {
                break;
            }
        }

        if (currentIndex == checkpoints.size()) {

            FinishLine finishLine = track.getFinishLine();

            if (crossesRectangle(
                    previousX, previousY,
                    currentX, currentY,
                    finishLine.getX(),
                    finishLine.getY(),
                    finishLine.getWidth(),
                    finishLine.getHeight())) {

                player.incrementLapCount();
                player.resetCheckpointIndex();
            }
        }
    }

    private boolean crossesRectangle(
            double x1, double y1,
            double x2, double y2,
            double rectX, double rectY,
            double rectWidth, double rectHeight) {

        double dx = x2 - x1;
        double dy = y2 - y1;

        double tMin = 0.0;
        double tMax = 1.0;

        double[] p = {-dx, dx, -dy, dy};

        double[] q = {
            x1 - rectX,
            rectX + rectWidth - x1,
            y1 - rectY,
            rectY + rectHeight - y1
        };

        for (int i = 0; i < 4; i++) {

            if (p[i] == 0) {

                if (q[i] < 0) {
                    return false;
                }

            } else {

                double t = q[i] / p[i];

                if (p[i] < 0) {
                    tMin = Math.max(tMin, t);
                } else {
                    tMax = Math.min(tMax, t);
                }

                if (tMin > tMax) {
                    return false;
                }
            }
        }

        return true;
    }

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

    private void savePreviousPositions() {

        player1PreviousX = player1.getVehicle().getX();
        player1PreviousY = player1.getVehicle().getY();

        player2PreviousX = player2.getVehicle().getX();
        player2PreviousY = player2.getVehicle().getY();
    }

    public Player getWinner() {
        return winner;
    }

    public double getRaceTime() {
        return raceTime;
    }
}


