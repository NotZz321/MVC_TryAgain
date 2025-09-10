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

    public String checkFood(String id) {
        if (id.indexOf(1) == '0') {
            return "Error ID is undefine";
        }

        Food food = data.findById(id);
        if (food == null) return "Food not found.";

        return "Food Founded";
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

    public String getReport() {
        return String.format("--- Report ---\n"
            + "Fresh checked: %d\n"
            + "Pickled checked: %d\n"
            + "Canned checked: %d\n"
            + "Valid: %d, Expired: %d\n",
            countFresh, countPickled, countCanned, countNonExpired, countExpired);
    }
}
