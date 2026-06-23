package Weather;

public class WeatherStats {

    Integer[] temperatures;

    public WeatherStats(Integer[] temperatures) {

        for (Integer temperature : temperatures) {
            if (temperature < -30 || temperature > 50) {
                System.out.println("ტემპერატურის მნიშვნელობა ცდება ზღვრულს: " + temperature);
            }
        }

        this.temperatures = temperatures;
    }

    public void printStats() {

        Integer min = Integer.MAX_VALUE;
        Integer max = Integer.MIN_VALUE;
        Integer sum = 0;

        for (Integer temperature : temperatures) {
            sum += temperature;
            min = Math.min(min, temperature);
            max = Math.max(max, temperature);
        }

        System.out.println("მაქსიმუმი: " + max);
        System.out.println("მინიმუმი: " + min);
        System.out.println("საშუალო: " + (double) sum / temperatures.length);
    }

    public static void main(String[] args) {

        Integer[] monthlyTemps = {43, -10, 39, 13, 18};

        WeatherStats stats = new WeatherStats(monthlyTemps);
        stats.printStats();
    }
}