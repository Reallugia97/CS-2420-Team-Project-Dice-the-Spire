package entity;

import java.util.List;

/**
 * Holds the information contained in a dice roll for visually representing the dice roll on screen
 * 
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Brayden
 */
public record DiceRoll(boolean byPlayer, int sides, List<Integer> values, int bonus) {}
