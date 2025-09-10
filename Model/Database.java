package Model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Database {
    private ArrayList<Food> foods = new ArrayList<>();

    public Database() {
        createData();
    }

    private void createData() {
        foods.add(new Food("100001", FoodType.CANNED, LocalDate.of(2015,02,01)));
        foods.add(new Food("100002", FoodType.FRESH, LocalDate.of(2025, 9, 10)));
        foods.add(new Food("100003", FoodType.PICKLED, LocalDate.of(2026, 3, 15)));
        foods.add(new Food("100004", FoodType.CANNED, LocalDate.of(2024, 12, 31)));
        foods.add(new Food("100005", FoodType.FRESH, LocalDate.of(2023, 5, 20)));
        foods.add(new Food("100006", FoodType.PICKLED, LocalDate.of(2027, 7, 1)));
        foods.add(new Food("100007", FoodType.CANNED, LocalDate.of(2028, 12, 31)));
    }

    public Food findById(String id) {
        for (Food food : foods) {
            if (food.getId().equals(id)) return food;
        }
        return null;
    }

    public ArrayList<Food> getFoods() {
        return foods;
    }

    @Override
    public String toString() {
        return "Database [foods=" + foods + "]";
    }
    
}
