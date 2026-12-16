class Volt {
    private int volts;
    Volt(int v) { this.volts = v; }
    int getVolts() { return volts; }
    void setVolts(int volts) { this.volts = volts; }
}

// Adaptee: socket producing constant 120 V
class Socket {
    Volt getVolt() { return new Volt(120); }
}

// Target interface
interface SocketAdapter {
    Volt get120Volt();
    Volt get12Volt();
    Volt get3Volt();
}

// Class Adapter: extends the adaptee and implements the target interface
class SocketClassAdapterImpl extends Socket implements SocketAdapter {
    public Volt get120Volt() { return getVolt(); }
    public Volt get12Volt()  { return convertVolt(getVolt(), 10); }
    public Volt get3Volt()   { return convertVolt(getVolt(), 40); }

    private Volt convertVolt(Volt v, int divisor) {
        return new Volt(v.getVolts() / divisor);
    }
}

public class ClassAdapterCharger {
    private static Volt getVolt(SocketAdapter adapter, int i) {
        switch (i) {
            case 3:  return adapter.get3Volt();
            case 12: return adapter.get12Volt();
            default: return adapter.get120Volt();
        }
    }

    public static void main(String[] args) {
        SocketAdapter adapter = new SocketClassAdapterImpl();
        Volt v3 = getVolt(adapter, 3);
        Volt v12 = getVolt(adapter, 12);
        Volt v120 = getVolt(adapter, 120);
        System.out.println("v3 volts using Class Adapter = " + v3.getVolts());
        System.out.println("v12 volts using Class Adapter = " + v12.getVolts());
        System.out.println("v120 volts using Class Adapter = " + v120.getVolts());
    }
}
