package entity;

import entity.Player.Stat;

/**
 * Stores the information for a reward item with a name, a stat to buff, and an ammount to buff that stat.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public record RewardItem(String name, Stat buffType, int buffAmount){

}