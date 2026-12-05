package ui;

import application.GameController;
import entity.Player;
import event.RestEvent;
import event.EventType;



public class RestView implements GameAware{
	
	private GameController game;
	private Player player; 
	private RestEvent restEvent = new RestEvent(EventType.REST);

	@Override
	public void setGame(GameController game) {
		this.game = game;
		player = game.getPlayer();
		
	}
	
	public void upgradeAttack() {
		restEvent.upgradeAttack(player);
		game.showMap();
	}
	
	public void upgradeHeal() {
		restEvent.upgradeHeal(player);
		game.showMap();
	}
	
	public void upgradeDefence() {
		restEvent.upgradeDefence(player);
		game.showMap();
	}
	
	public void rest() {
		restEvent.rest(player);
		game.showMap();
	}

}
