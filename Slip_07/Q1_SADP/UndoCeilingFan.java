interface Command {
    void execute();
    void undo();
}

class CeilingFan {
    static final int HIGH = 3;
    static final int MEDIUM = 2;
    static final int LOW = 1;
    static final int OFF = 0;
    private final String location;
    private int speed;

    CeilingFan(String location) {
        this.location = location;
        speed = OFF;
    }

    void high()   { speed = HIGH;   System.out.println(location + " ceiling fan is on high"); }
    void medium() { speed = MEDIUM; System.out.println(location + " ceiling fan is on medium"); }
    void low()    { speed = LOW;    System.out.println(location + " ceiling fan is on low"); }
    void off()    { speed = OFF;    System.out.println(location + " ceiling fan is off"); }
    int getSpeed() { return speed; }
}

// Base class: remembers previous speed so that undo() can restore it
abstract class CeilingFanCommand implements Command {
    protected final CeilingFan fan;
    private int prevSpeed;

    CeilingFanCommand(CeilingFan fan) { this.fan = fan; }

    protected abstract void apply();

    public void execute() {
        prevSpeed = fan.getSpeed();
        apply();
    }

    public void undo() {
        switch (prevSpeed) {
            case CeilingFan.HIGH:   fan.high();   break;
            case CeilingFan.MEDIUM: fan.medium(); break;
            case CeilingFan.LOW:    fan.low();    break;
            default:                fan.off();    break;
        }
    }
}

class CeilingFanHighCommand extends CeilingFanCommand {
    CeilingFanHighCommand(CeilingFan fan) { super(fan); }
    protected void apply() { fan.high(); }
}

class CeilingFanMediumCommand extends CeilingFanCommand {
    CeilingFanMediumCommand(CeilingFan fan) { super(fan); }
    protected void apply() { fan.medium(); }
}

class CeilingFanLowCommand extends CeilingFanCommand {
    CeilingFanLowCommand(CeilingFan fan) { super(fan); }
    protected void apply() { fan.low(); }
}

class CeilingFanOffCommand extends CeilingFanCommand {
    CeilingFanOffCommand(CeilingFan fan) { super(fan); }
    protected void apply() { fan.off(); }
}

class NoCommand implements Command {
    public void execute() { }
    public void undo() { }
}

class RemoteControlWithUndo {
    private final Command[] onCommands = new Command[7];
    private final Command[] offCommands = new Command[7];
    private Command undoCommand;

    RemoteControlWithUndo() {
        Command noCommand = new NoCommand();
        for (int i = 0; i < 7; i++) {
            onCommands[i] = noCommand;
            offCommands[i] = noCommand;
        }
        undoCommand = noCommand;
    }

    void setCommand(int slot, Command on, Command off) {
        onCommands[slot] = on;
        offCommands[slot] = off;
    }

    void onButtonWasPushed(int slot) {
        onCommands[slot].execute();
        undoCommand = onCommands[slot];
    }

    void offButtonWasPushed(int slot) {
        offCommands[slot].execute();
        undoCommand = offCommands[slot];
    }

    void undoButtonWasPushed() {
        System.out.println("[UNDO]");
        undoCommand.undo();
    }
}

public class UndoCeilingFan {
    public static void main(String[] args) {
        RemoteControlWithUndo remote = new RemoteControlWithUndo();
        CeilingFan fan = new CeilingFan("Living Room");

        remote.setCommand(0, new CeilingFanMediumCommand(fan), new CeilingFanOffCommand(fan));
        remote.setCommand(1, new CeilingFanHighCommand(fan), new CeilingFanOffCommand(fan));

        System.out.println("Test 1: medium, off, then undo (should return to medium)");
        remote.onButtonWasPushed(0);
        remote.offButtonWasPushed(0);
        remote.undoButtonWasPushed();

        System.out.println("\nTest 2: medium, high, then undo (should return to medium)");
        remote.onButtonWasPushed(0);
        remote.onButtonWasPushed(1);
        remote.undoButtonWasPushed();
    }
}
