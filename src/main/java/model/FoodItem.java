package model;

public class FoodItem {
    private int id;
    private String name;
    private double caloriesPerServing;

    public FoodItem(int id, String name, double caloriesPerServing){
        this.id = id;
        this.name = name;
        this.caloriesPerServing = caloriesPerServing;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public double getCaloriesPerServing(){ return caloriesPerServing; }
}
