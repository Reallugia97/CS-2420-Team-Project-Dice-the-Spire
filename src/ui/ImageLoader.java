package ui;

import java.util.HashMap;
import java.util.Map;

import javafx.scene.image.Image;
/**
 * Allows ability to load and cache images into different events
 * 
 * @team_Name Dice the Spire
 * @team_Members SterlingTurner, BraydenBigelow
 * @course_and_Section CS-2420, section 001
 * @project_Name Team Project - Fall 2026
 * @author sterling + Brayden
 */
public final class ImageLoader {
	
	private static final Map<String, Image> CACHE = new HashMap<>();
	
	private ImageLoader() {}
	
	public static Image load(String path) {
		if (CACHE.containsKey(path)) {
			return CACHE.get(path);
		}
		var url = ImageLoader.class.getResource(path);
		Image image = null;
		if (url == null) {
			System.err.println("Missing image: " + path);
		} else {
			image = new Image(url.toExternalForm());
		}
		CACHE.put(path, image);
		return image;
	}
}
