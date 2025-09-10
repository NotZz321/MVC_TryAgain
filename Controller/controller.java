package Controller;

import Model.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class controller {
    private Database data;
    private int countFresh, countPickled, countCanned;
    private int countExpired, countNonExpired;

    public controller(Database data) {
        this.data = data;
        ArrayList<Food> foods = data.getFoods();

        for (Food food : foods) {
            boolean expired = isExpired(food);
            countFoodType(food);
            countExpiredOrNonExpired(expired);
        }

    }

    public String checkFood(Food food) {
        if (food.getId().indexOf(1) == '0') {
            return "Error id is undefine";
        }

        if (data.checkFoodIdHaveIn(food.getId())) {
            return "Have Id in data, Try Again";
        }

        boolean expired = isExpired(food);
        countFoodType(food);
        countExpiredOrNonExpired(expired);

        return "Food Added";
    }

    private void countExpiredOrNonExpired(boolean expired) {
        if (expired) {
            countExpired++;
        } else {
            countNonExpired++;
        }
    }

    private void countFoodType(Food food) {
        if (food.getType() == FoodType.FRESH) { countFresh++; }
        else if (food.getType() == FoodType.PICKLED) { countPickled++; }
        else if (food.getType() == FoodType.CANNED) { countCanned++; }
    }

    public boolean isExpired(Food food) {
        if (food.getType() == FoodType.FRESH) {
            if (food.getExpirDate().isAfter(LocalDate.now())) {
                return true;
            }

        } else if (food.getType() == FoodType.PICKLED) {
            if (food.getExpirDate().getYear() < LocalDate.now().getYear() ||
                    (food.getExpirDate().getYear() == LocalDate.now().getYear() &&
                     food.getExpirDate().getMonthValue() < LocalDate.now().getMonthValue())) {
                        return true;
                    }
        } else if (food.getType() == FoodType.CANNED) {
            if (LocalDate.of(food.getExpirDate().getYear(), 12, 31).plusMonths(9).isAfter(LocalDate.now())) {
                return true;
            }
        } 

        return false;
    }
}
