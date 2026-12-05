package ui;

import application.GameController;

/**
 * Implemented by FXML controllers that need to switch screens. Allows the gameController
 *  to be passed in.
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author Sterling + Brayden
 */
public interface GameAware {
	void setGame(GameController game);
}
