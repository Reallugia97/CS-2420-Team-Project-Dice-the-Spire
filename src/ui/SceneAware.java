package ui;

import application.SceneManager;

/**
 * Implemented by FXML controllers that need to switch screens. Allows the scene
 * manager to be passed in.
 * 
 * @author Sterling + Brayden
 */
public interface SceneAware {
	void setSceneManager(SceneManager sceneManager);
}
