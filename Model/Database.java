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
    }

    public boolean checkFoodIdHaveIn(String id) {
        for (Food food : foods) {
            if (id.equals(food.getId())){ 
                return true;
            }
        }
        return false;
    }

    public ArrayList<Food> getFoods() {
        return foods;
    }

    @Override
    public String toString() {
        return "Database [foods=" + foods + "]";
    }
    
}
