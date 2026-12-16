import java.io.*;
import java.util.Scanner;

// Concrete Decorator: converts every upper case letter to lower case while reading
class LowerCaseInputStream extends FilterInputStream {
    public LowerCaseInputStream(InputStream in) {
        super(in);
    }

    @Override
    public int read() throws IOException {
        int c = super.read();
        return (c == -1 ? c : Character.toLowerCase((char) c));
    }

    @Override
    public int read(byte[] b, int offset, int len) throws IOException {
        int result = super.read(b, offset, len);
        for (int i = offset; i < offset + result; i++) {
            b[i] = (byte) Character.toLowerCase((char) b[i]);
        }
        return result;
    }
}

public class IODecorator {
    static void convert(String text) throws IOException {
        try (InputStream in = new LowerCaseInputStream(
                new BufferedInputStream(new ByteArrayInputStream(text.getBytes())))) {
            int c;
            while ((c = in.read()) >= 0) {
                System.out.print((char) c);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("--- Sample text ---");
        convert("I KNOW THE DECORATOR PATTERN THEREFORE I RULE!");

        System.out.print("Enter text in UPPER CASE (press Enter to skip): ");
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.isEmpty()) {
                System.out.print("Converted: ");
                convert(line);
            }
        }
    }
}
