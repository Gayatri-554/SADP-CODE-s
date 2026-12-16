interface Command {
    void execute();
}

// Receivers
class Light {
    private final String location;
    Light(String location) { this.location = location; }
    void on()  { System.out.println(location + " light is ON"); }
    void off() { System.out.println(location + " light is OFF"); }
}

class GarageDoor {
    void up()   { System.out.println("Garage Door is Open"); }
    void down() { System.out.println("Garage Door is Closed"); }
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

class GarageDoorOpenCommand implements Command {
    private final GarageDoor door;
    GarageDoorOpenCommand(GarageDoor door) { this.door = door; }
    public void execute() { door.up(); }
}

// Invoker
class SimpleRemoteControl {
    private Command slot;

    void setCommand(Command command) { slot = command; }

    void buttonWasPressed() {
        if (slot != null) slot.execute();
        else System.out.println("No command assigned");
    }
}

public class CommandRemoteControl {
    public static void main(String[] args) {
        SimpleRemoteControl remote = new SimpleRemoteControl();   // invoker
        Light light = new Light("Living Room");
        GarageDoor garageDoor = new GarageDoor();

        remote.setCommand(new LightOnCommand(light));
        remote.buttonWasPressed();

        remote.setCommand(new LightOffCommand(light));
        remote.buttonWasPressed();

        remote.setCommand(new GarageDoorOpenCommand(garageDoor));
        remote.buttonWasPressed();
    }
}
