package Producers;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    String name;
    List<Dish> dishes;

    public Restaurant(String name) {
        this.name = name;
        this.dishes = new ArrayList<>();
    }

    public void addDishes(Dish dish) {
        this.dishes.add(dish);
    }

    public void removeDish(String name) {
        // I have to study this stream
        this.dishes = this.dishes.stream().filter(x -> x.name.equals(name)).toList();
    }
}
