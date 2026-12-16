// Subsystem classes
class Amplifier {
    void on()  { System.out.println("Amplifier on"); }
    void off() { System.out.println("Amplifier off"); }
    void setDvd() { System.out.println("Amplifier setting DVD player"); }
    void setSurroundSound() { System.out.println("Amplifier surround sound on"); }
    void setVolume(int level) { System.out.println("Amplifier setting volume to " + level); }
}

class Tuner {
    void on()  { System.out.println("Tuner on"); }
    void off() { System.out.println("Tuner off"); }
}

class DvdPlayer {
    void on()  { System.out.println("DVD Player on"); }
    void off() { System.out.println("DVD Player off"); }
    void play(String movie) { System.out.println("DVD Player playing \"" + movie + "\""); }
    void stop()  { System.out.println("DVD Player stopped"); }
    void eject() { System.out.println("DVD Player eject"); }
}

class Projector {
    void on()  { System.out.println("Projector on"); }
    void off() { System.out.println("Projector off"); }
    void wideScreenMode() { System.out.println("Projector in widescreen mode (16x9 aspect ratio)"); }
}

class Screen {
    void down() { System.out.println("Theater Screen going down"); }
    void up()   { System.out.println("Theater Screen going up"); }
}

class TheaterLights {
    void dim(int level) { System.out.println("Theater Ceiling Lights dimming to " + level + "%"); }
    void on() { System.out.println("Theater Ceiling Lights on"); }
}

class PopcornPopper {
    void on()  { System.out.println("Popcorn Popper on"); }
    void off() { System.out.println("Popcorn Popper off"); }
    void pop() { System.out.println("Popcorn Popper popping popcorn!"); }
}

// Facade
class HomeTheaterFacade {
    private final Amplifier amp;
    private final Tuner tuner;
    private final DvdPlayer dvd;
    private final Projector projector;
    private final TheaterLights lights;
    private final Screen screen;
    private final PopcornPopper popper;

    HomeTheaterFacade(Amplifier amp, Tuner tuner, DvdPlayer dvd, Projector projector,
                      Screen screen, TheaterLights lights, PopcornPopper popper) {
        this.amp = amp;
        this.tuner = tuner;
        this.dvd = dvd;
        this.projector = projector;
        this.screen = screen;
        this.lights = lights;
        this.popper = popper;
    }

    void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        popper.on();
        popper.pop();
        lights.dim(10);
        screen.down();
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setDvd();
        amp.setSurroundSound();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }

    void endMovie() {
        System.out.println("\nShutting movie theater down...");
        popper.off();
        lights.on();
        screen.up();
        projector.off();
        amp.off();
        dvd.stop();
        dvd.eject();
        dvd.off();
    }
}

public class FacadeHomeTheater {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
                new Amplifier(), new Tuner(), new DvdPlayer(), new Projector(),
                new Screen(), new TheaterLights(), new PopcornPopper());

        homeTheater.watchMovie("Raiders of the Lost Ark");
        homeTheater.endMovie();
    }
}
