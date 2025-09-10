package Model;

import java.time.LocalDate;

public class Food {
    private String id;
    private FoodType foodType;
    private LocalDate expirDate;

    public Food(String id,FoodType type,LocalDate expirDate) {
        this.id = id;
        this.foodType = type;
        this.expirDate = expirDate;
    }

    public String getId() {
        return this.id;
    }

    public FoodType getType() {
        return this.foodType;
    }

    public LocalDate getExpirDate() {
        return this.expirDate;
    }
    
}


