package model;

public class GameConfig {
    public static final int MAX_STAT = 100;
    public static final int STARTING_COINS = 100;

    //How much gary loses each tick
    public static final int HUNGER_DECAY = 5;
    public static final int HAPPINESS_DECAY = 2;
    public static final int STAMINA_DECAY = 3;
    public static final int CLEAN_DECAY = 4;

    // how much the room actions give back
    public static final int PLAY_BONUS = 5;
    public static final int BATH_BONUS = 30;
    public static final int SLEEP_BONUS = 30;

    public static final int TICK_SECONDS = 5;

    // these are percentages on the screen for the x and y and the duration in ms
    // the reason for this is so the position stays consistent with when the screen moves
    // Gary action coordinates and durations (in milliseconds)
    public static final double EAT_X = 0.23;
    public static final double EAT_Y = 0.60;
    public static final int EAT_DURATION_MS = 2000;

    public static final double SLEEP_X = 0.21;
    public static final double SLEEP_Y = 0.72;
    public static final int SLEEP_DURATION_MS = 3000;

    public static final double BATH_X = 0.20;
    public static final double BATH_Y = 0.48;
    public static final int BATH_DURATION_MS = 2500;



}