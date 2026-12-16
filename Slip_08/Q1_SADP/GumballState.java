interface State {
    void insertQuarter();
    void ejectQuarter();
    void turnCrank();
    void dispense();
}

class NoQuarterState implements State {
    private final GumballMachine machine;
    NoQuarterState(GumballMachine machine) { this.machine = machine; }

    public void insertQuarter() {
        System.out.println("You inserted a quarter");
        machine.setState(machine.getHasQuarterState());
    }
    public void ejectQuarter() { System.out.println("You haven't inserted a quarter"); }
    public void turnCrank()    { System.out.println("You turned, but there's no quarter"); }
    public void dispense()     { System.out.println("You need to pay first"); }
    public String toString()   { return "waiting for quarter"; }
}

class HasQuarterState implements State {
    private final GumballMachine machine;
    HasQuarterState(GumballMachine machine) { this.machine = machine; }

    public void insertQuarter() { System.out.println("You can't insert another quarter"); }
    public void ejectQuarter() {
        System.out.println("Quarter returned");
        machine.setState(machine.getNoQuarterState());
    }
    public void turnCrank() {
        System.out.println("You turned...");
        machine.setState(machine.getSoldState());
    }
    public void dispense()   { System.out.println("No gumball dispensed"); }
    public String toString() { return "waiting for turn of crank"; }
}

class SoldState implements State {
    private final GumballMachine machine;
    SoldState(GumballMachine machine) { this.machine = machine; }

    public void insertQuarter() { System.out.println("Please wait, we're already giving you a gumball"); }
    public void ejectQuarter()  { System.out.println("Sorry, you already turned the crank"); }
    public void turnCrank()     { System.out.println("Turning twice doesn't get you another gumball!"); }
    public void dispense() {
        machine.releaseBall();
        if (machine.getCount() > 0) {
            machine.setState(machine.getNoQuarterState());
        } else {
            System.out.println("Oops, out of gumballs!");
            machine.setState(machine.getSoldOutState());
        }
    }
    public String toString() { return "dispensing a gumball"; }
}

class SoldOutState implements State {
    private final GumballMachine machine;
    SoldOutState(GumballMachine machine) { this.machine = machine; }

    public void insertQuarter() { System.out.println("You can't insert a quarter, the machine is sold out"); }
    public void ejectQuarter()  { System.out.println("You can't eject, you haven't inserted a quarter yet"); }
    public void turnCrank()     { System.out.println("You turned, but there are no gumballs"); }
    public void dispense()      { System.out.println("No gumball dispensed"); }
    public String toString()    { return "sold out"; }
}

class GumballMachine {
    private final State soldOutState;
    private final State noQuarterState;
    private final State hasQuarterState;
    private final State soldState;

    private State state;      // instance variable that holds the current state
    private int count;

    GumballMachine(int numberGumballs) {
        soldOutState = new SoldOutState(this);
        noQuarterState = new NoQuarterState(this);
        hasQuarterState = new HasQuarterState(this);
        soldState = new SoldState(this);
        this.count = numberGumballs;
        state = (numberGumballs > 0) ? noQuarterState : soldOutState;
    }

    void insertQuarter() { state.insertQuarter(); }
    void ejectQuarter()  { state.ejectQuarter(); }
    void turnCrank()     { state.turnCrank(); state.dispense(); }

    void releaseBall() {
        System.out.println("A gumball comes rolling out the slot...");
        if (count != 0) count--;
    }

    void setState(State state) { this.state = state; }
    int getCount() { return count; }
    State getSoldOutState()    { return soldOutState; }
    State getNoQuarterState()  { return noQuarterState; }
    State getHasQuarterState() { return hasQuarterState; }
    State getSoldState()       { return soldState; }

    public String toString() {
        return "\nMighty Gumball, Inc.\nInventory: " + count + " gumball" + (count != 1 ? "s" : "")
                + "\nMachine is " + state + "\n";
    }
}

public class GumballState {
    public static void main(String[] args) {
        GumballMachine machine = new GumballMachine(2);
        System.out.println(machine);

        machine.insertQuarter();
        machine.turnCrank();
        System.out.println(machine);

        machine.insertQuarter();
        machine.ejectQuarter();
        machine.turnCrank();
        System.out.println(machine);

        machine.insertQuarter();
        machine.turnCrank();
        machine.insertQuarter();
        machine.turnCrank();
        System.out.println(machine);
    }
}
