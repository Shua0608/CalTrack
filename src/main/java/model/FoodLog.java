package model;

import java.time.LocalDateTime;

public class FoodLog {
    private int id;
    private int userId;
    private FoodItem item;
    private double servings;
    private LocalDateTime loggedAt;

    public FoodLog(int id, int userId, FoodItem item, double servings) {
        this.id = id;
        this.userId = userId;
        this.item = item;
        this.servings = servings;
        this.loggedAt = LocalDateTime.now();
    }

    public double getTotalCalories(){
        return item.getCaloriesPerServing() * servings;
    }

    public FoodItem getItem(){ return item; }
    public double getServings(){ return servings; }
    public LocalDateTime getLoggedAt(){ return loggedAt; }
}
