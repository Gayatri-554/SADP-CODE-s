interface Command {
    void execute();
}

// Receivers
class Light {
    private final String name;
    Light(String name) { this.name = name; }
    void on()  { System.out.println(name + " Light is On"); }
    void off() { System.out.println(name + " Light is Off"); }
}

class GarageDoor {
    void up()   { System.out.println("Garage Door is Up (Open)"); }
    void down() { System.out.println("Garage Door is Down (Closed)"); }
}

class Stereo {
    void on()             { System.out.println("Stereo is On"); }
    void off()            { System.out.println("Stereo is Off"); }
    void setCD()          { System.out.println("Stereo is set for CD input"); }
    void setVolume(int v) { System.out.println("Stereo volume set to " + v); }
}

// Concrete commands
class LightOnCommand implements Command {
    private final Light light;
    LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
}

class LightOffCommand implements Command {
    private final Light light;
    LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
}

class GarageDoorUpCommand implements Command {
    private final GarageDoor door;
    GarageDoorUpCommand(GarageDoor door) { this.door = door; }
    public void execute() { door.up(); }
}

class GarageDoorDownCommand implements Command {
    private final GarageDoor door;
    GarageDoorDownCommand(GarageDoor door) { this.door = door; }
    public void execute() { door.down(); }
}

class StereoOnWithCDCommand implements Command {
    private final Stereo stereo;
    StereoOnWithCDCommand(Stereo stereo) { this.stereo = stereo; }
    public void execute() {
        stereo.on();
        stereo.setCD();
        stereo.setVolume(11);
    }
}

class StereoOffCommand implements Command {
    private final Stereo stereo;
    StereoOffCommand(Stereo stereo) { this.stereo = stereo; }
    public void execute() { stereo.off(); }
}

class NoCommand implements Command {
    public void execute() { }
}

// Invoker
class RemoteControl {
    private final Command[] onCommands = new Command[4];
    private final Command[] offCommands = new Command[4];

    RemoteControl() {
        Command no = new NoCommand();
        for (int i = 0; i < 4; i++) { onCommands[i] = no; offCommands[i] = no; }
    }

    void setCommand(int slot, Command on, Command off) {
        onCommands[slot] = on;
        offCommands[slot] = off;
    }

    void onButtonWasPushed(int slot)  { onCommands[slot].execute(); }
    void offButtonWasPushed(int slot) { offCommands[slot].execute(); }
}

public class CommandPatternHomeAutomation {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light("Living Room");
        GarageDoor garageDoor = new GarageDoor();
        Stereo stereo = new Stereo();

        remote.setCommand(0, new LightOnCommand(livingRoomLight), new LightOffCommand(livingRoomLight));
        remote.setCommand(1, new GarageDoorUpCommand(garageDoor), new GarageDoorDownCommand(garageDoor));
        remote.setCommand(2, new StereoOnWithCDCommand(stereo), new StereoOffCommand(stereo));

        System.out.println("--- Slot 0 : Light ---");
        remote.onButtonWasPushed(0);
        remote.offButtonWasPushed(0);
        System.out.println("--- Slot 1 : Garage Door ---");
        remote.onButtonWasPushed(1);
        remote.offButtonWasPushed(1);
        System.out.println("--- Slot 2 : Stereo ---");
        remote.onButtonWasPushed(2);
        remote.offButtonWasPushed(2);
    }
}
