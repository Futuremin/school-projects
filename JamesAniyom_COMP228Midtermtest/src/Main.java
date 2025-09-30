import java.util.ArrayList;

public interface IWeatherReport {
    void printLine();
    void printWeatherDetails();
}

public abstract class ProvincialWeather implements IWeatherReport {
    protected String province;
    protected String date;
    protected int noOfDistricts;

    public ProvincialWeather(String province, String date, int noOfDistricts) {
        this.province = province;
        this.date = date;
        this.noOfDistricts = noOfDistricts;
    }

    @Override
    public void printLine() {
        System.out.println("Province: " + province + ", Date: " + date + ", No of Districts: " + noOfDistricts);
    }

    @Override
    public void printWeatherDetails() {
        System.out.println("Province: " + province);
        System.out.println("Date: " + date);
        System.out.println("No of Districts: " + noOfDistricts);
    }
}

public class RainForecast extends ProvincialWeather {
    private String location;
    private double longitude;
    private double latitude;
    private double rainfall;

    public RainForecast(String province, String date, int noOfDistricts, String location, double longitude, double latitude, double rainfall) {
        super(province, date, noOfDistricts);
        this.location = location;
        this.longitude = longitude;
        this.latitude = latitude;
        this.rainfall = rainfall;
    }

    @Override
    public void printLine() {
        System.out.println("Rain Forecast - Location: " + location + ", Longitude: " + longitude + ", Latitude: " + latitude + ", Rainfall: " + rainfall);
    }

    @Override
    public void printWeatherDetails() {
        super.printWeatherDetails();
        System.out.println("Location: " + location);
        System.out.println("Longitude: " + longitude);
        System.out.println("Latitude: " + latitude);
        System.out.println("Rainfall: " + rainfall);
    }
}

public class WeatherForecast extends ProvincialWeather {
    private String location;
    private double longitude;
    private double latitude;
    private double temperature;
    private double humidity;

    public WeatherForecast(String province, String date, int noOfDistricts, String location, double longitude, double latitude, double temperature, double humidity) {
        super(province, date, noOfDistricts);
        this.location = location;
        this.longitude = longitude;
        this.latitude = latitude;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    @Override
    public void printLine() {
        System.out.println("Weather Forecast - Location: " + location + ", Longitude: " + longitude + ", Latitude: " + latitude + ", Temperature: " + temperature + ", Humidity: " + humidity);
    }

    @Override
    public void printWeatherDetails() {
        super.printWeatherDetails();
        System.out.println("Location: " + location);
        System.out.println("Longitude: " + longitude);
        System.out.println("Latitude: " + latitude);
        System.out.println("Temperature: " + temperature);
        System.out.println("Humidity: " + humidity);
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<IWeatherReport> weatherReports = new ArrayList<>();

        RainForecast rain1 = new RainForecast("Ontario", "2024-10-20", 5, "Toronto", -79.3832, 43.6532, 10.0);
        RainForecast rain2 = new RainForecast("Quebec", "2024-10-21", 7, "Montreal", -73.5673, 45.5017, 20.0);

        WeatherForecast weather1 = new WeatherForecast("Alberta", "2024-10-22", 10, "Calgary", -114.0719, 51.0447, 15.0, 60.0);
        WeatherForecast weather2 = new WeatherForecast("British Columbia", "2024-10-23", 8, "Vancouver", -123.1216, 49.2827, 18.0, 70.0);

        weatherReports.add(rain1);
        weatherReports.add(rain2);
        weatherReports.add(weather1);
        weatherReports.add(weather2);

        for (IWeatherReport report : weatherReports) {
            report.printLine();
            report.printWeatherDetails();
            System.out.println();
        }
    }
}

