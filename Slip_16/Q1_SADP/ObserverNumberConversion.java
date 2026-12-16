import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface NumberObserver {
    void update(int decimal);
}

// Subject
class NumberSubject {
    private final List<NumberObserver> observers = new ArrayList<>();
    private int number;

    void registerObserver(NumberObserver o) { observers.add(o); }
    void removeObserver(NumberObserver o)   { observers.remove(o); }

    void setNumber(int number) {
        this.number = number;
        notifyObservers();
    }

    int getNumber() { return number; }

    void notifyObservers() {
        for (NumberObserver o : observers) o.update(number);
    }
}

class HexObserver implements NumberObserver {
    public void update(int d) { System.out.println("Hexadecimal : " + Integer.toHexString(d).toUpperCase()); }
}

class OctalObserver implements NumberObserver {
    public void update(int d) { System.out.println("Octal       : " + Integer.toOctalString(d)); }
}

class BinaryObserver implements NumberObserver {
    public void update(int d) { System.out.println("Binary      : " + Integer.toBinaryString(d)); }
}

public class ObserverNumberConversion {
    public static void main(String[] args) {
        NumberSubject subject = new NumberSubject();
        subject.registerObserver(new HexObserver());
        subject.registerObserver(new OctalObserver());
        subject.registerObserver(new BinaryObserver());

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("\nEnter a decimal number (or q to quit): ");
            if (!sc.hasNextLine()) break;
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("q")) break;
            try {
                subject.setNumber(Integer.parseInt(line));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
        System.out.println("Bye!");
    }
}
