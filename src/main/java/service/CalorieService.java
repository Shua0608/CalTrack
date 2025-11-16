package service;

import model.FoodLog;

import java.util.List;

public class CalorieService {
    public double calculateDailyTotal(List<FoodLog> logs){
        return logs.stream().mapToDouble(FoodLog::getTotalCalories).sum();
    }
}
