import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

// Adapter: makes an Enumeration look like an Iterator
class EnumerationIterator implements Iterator<Object> {
    private final Enumeration<?> enumeration;

    public EnumerationIterator(Enumeration<?> enumeration) {
        this.enumeration = enumeration;
    }

    @Override
    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    @Override
    public Object next() {
        return enumeration.nextElement();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Enumeration does not support remove()");
    }
}

public class AdapterEnumeration {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();
        v.add("Java");
        v.add("Python");
        v.add("Arduino");
        v.add("Raspberry Pi");

        Enumeration<String> enumeration = v.elements();      // old-style interface
        Iterator<Object> iterator = new EnumerationIterator(enumeration); // adapted

        System.out.println("Traversing Enumeration using Iterator methods:");
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        try {
            iterator.remove();
        } catch (UnsupportedOperationException e) {
            System.out.println("remove() -> " + e.getMessage());
        }
    }
}
