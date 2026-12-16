import java.util.Random;

// Target interface
interface BeatModelInterface {
    void initialize();
    void on();
    void off();
    void setBPM(int bpm);
    int getBPM();
}

// Adaptee interface
interface HeartModelInterface {
    int getHeartRate();
}

// Adaptee
class HeartModel implements HeartModelInterface {
    private final Random random = new Random();

    public int getHeartRate() {
        return 60 + random.nextInt(40);   // simulated heart rate 60..99
    }
}

// Adapter: Heart Model -> Beat Model
class HeartAdapter implements BeatModelInterface {
    private final HeartModelInterface heart;

    HeartAdapter(HeartModelInterface heart) { this.heart = heart; }

    public void initialize() { System.out.println("Heart adapter initialized"); }
    public void on()         { System.out.println("Heart monitor started"); }
    public void off()        { System.out.println("Heart monitor stopped"); }

    public void setBPM(int bpm) {
        System.out.println("A heart rate cannot be set directly, ignoring setBPM(" + bpm + ")");
    }

    public int getBPM() { return heart.getHeartRate(); }
}

public class HeartToBeatAdapter {
    public static void main(String[] args) {
        HeartModelInterface heart = new HeartModel();
        BeatModelInterface model = new HeartAdapter(heart);

        model.initialize();
        model.on();
        for (int i = 1; i <= 5; i++) {
            System.out.println("Reading " + i + ": BPM = " + model.getBPM());
        }
        model.setBPM(120);
        model.off();
    }
}
