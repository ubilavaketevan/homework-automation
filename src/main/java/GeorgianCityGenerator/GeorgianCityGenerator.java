package GeorgianCityGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeorgianCityGenerator {

    private List<String> cities;
    private List<String> regions;
    private Random random;

    public GeorgianCityGenerator() {

        cities = new ArrayList<>();
        regions = new ArrayList<>();
        random = new Random();

        cities.add("თბილისი");
        cities.add("ქუთაისი");
        cities.add("ბათუმი");
        cities.add("რუსთავი");
        cities.add("ზუგდიდი");
        cities.add("გორი");

        regions.add("ქართლი");
        regions.add("იმერეთი");
        regions.add("აჭარა");
        regions.add("ქვემო ქართლი");
        regions.add("სამეგრელო-ზემო სვანეთი");
        regions.add("შიდა ქართლი");
    }

    public void getRandomCity() {

        int index = random.nextInt(cities.size());

        String city = cities.get(index);
        String region = regions.get(index);

        System.out.println("ქალაქი: " + city + ", რეგიონი არის: " + region);
    }

    public static void main(String[] args) {

        GeorgianCityGenerator generator = new GeorgianCityGenerator();

        generator.getRandomCity();
    }
}