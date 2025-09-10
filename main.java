import Controller.*;
import Model.*;
import View.*;

public class main {
    public static void main(String[] args) {
        Database data = new Database();
        controller controller = new controller(data);
        new FoodView(controller);
    }   
}
