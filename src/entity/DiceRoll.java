package entity;

import java.util.List;

public record DiceRoll(boolean byPlayer, int sides, List<Integer> values, int bonus) {}
