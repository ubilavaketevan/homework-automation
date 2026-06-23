package RestaurantMenu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RestaurantMenu {

    Map<String, List<String>> menu = new HashMap<>();

    public RestaurantMenu() {

        ArrayList<String> soups = new ArrayList<>();
        soups.add("ბროკოლის სუპი");
        soups.add("გოგრის სუპი");
        soups.add("სოკოს სუპი");

        ArrayList<String> desserts = new ArrayList<>();
        desserts.add("ნაპოლეონი");
        desserts.add("ბრაუნი");
        desserts.add("პანაკოტა");

        menu.put("სუპები", soups);
        menu.put("დესერტები", desserts);
    }

    public void printMenuForCategory(String category) {

        for (String dish : menu.get(category)) {
            System.out.println(dish);
        }
    }

    public static void main(String[] args) {

        RestaurantMenu restaurantMenu = new RestaurantMenu();

        System.out.println("სუპები:");
        restaurantMenu.printMenuForCategory("სუპები");

        System.out.println("\nდესერტები:");
        restaurantMenu.printMenuForCategory("დესერტები");
    }
}
