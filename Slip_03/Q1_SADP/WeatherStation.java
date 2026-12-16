import java.util.Observable;
import java.util.Observer;

// Subject using Java built-in support (java.util.Observable)
@SuppressWarnings("deprecation")
class WeatherData extends Observable {
    private float temperature;
    private float humidity;
    private float pressure;

    public void measurementsChanged() {
        setChanged();
        notifyObservers();
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        measurementsChanged();
    }

    public float getTemperature() { return temperature; }
    public float getHumidity()    { return humidity; }
    public float getPressure()    { return pressure; }
}

interface DisplayElement {
    void display();
}

@SuppressWarnings("deprecation")
class CurrentConditionsDisplay implements Observer, DisplayElement {
    private float temperature;
    private float humidity;

    public CurrentConditionsDisplay(Observable observable) {
        observable.addObserver(this);
    }

    @Override
    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData) {
            WeatherData w = (WeatherData) obs;
            this.temperature = w.getTemperature();
            this.humidity = w.getHumidity();
            display();
        }
    }

    @Override
    public void display() {
        System.out.println("Current conditions: " + temperature + "C degrees and " + humidity + "% humidity");
    }
}

@SuppressWarnings("deprecation")
class StatisticsDisplay implements Observer, DisplayElement {
    private float maxTemp = Float.MIN_VALUE;
    private float minTemp = Float.MAX_VALUE;
    private float tempSum = 0.0f;
    private int numReadings;

    public StatisticsDisplay(Observable observable) {
        observable.addObserver(this);
    }

    @Override
    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData) {
            float t = ((WeatherData) obs).getTemperature();
            tempSum += t;
            numReadings++;
            if (t > maxTemp) maxTemp = t;
            if (t < minTemp) minTemp = t;
            display();
        }
    }

    @Override
    public void display() {
        System.out.println("Avg/Max/Min temperature = " + (tempSum / numReadings) + "/" + maxTemp + "/" + minTemp);
    }
}

@SuppressWarnings("deprecation")
class PressureDisplay implements Observer, DisplayElement {
    private float pressure;

    public PressureDisplay(Observable observable) {
        observable.addObserver(this);
    }

    @Override
    public void update(Observable obs, Object arg) {
        if (obs instanceof WeatherData) {
            pressure = ((WeatherData) obs).getPressure();
            display();
        }
    }

    @Override
    public void display() {
        System.out.println("Pressure: " + pressure + " hPa");
    }
}

public class WeatherStation {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();
        new CurrentConditionsDisplay(weatherData);
        new StatisticsDisplay(weatherData);
        new PressureDisplay(weatherData);

        System.out.println("--- Measurement 1 ---");
        weatherData.setMeasurements(80, 65, 1012.5f);
        System.out.println("--- Measurement 2 ---");
        weatherData.setMeasurements(82, 70, 1009.2f);
        System.out.println("--- Measurement 3 ---");
        weatherData.setMeasurements(78, 90, 1005.7f);
    }
}
