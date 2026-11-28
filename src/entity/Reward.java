package entity;

import java.util.ArrayList;
import java.util.HashMap;

import event.EventType;

public class Reward {
	private HashMap<EventType, ArrayList<RewardItem>> lootPool;

	public Reward(HashMap<EventType, ArrayList<RewardItem>> lootPool) {
		super();
		this.lootPool = lootPool;
	}
	
	

}
