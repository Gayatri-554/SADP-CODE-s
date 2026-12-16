SADP & IoT Practical Slips  (SPPU S.Y.M.Sc Comp. Sci., CS-604-MJP)
=================================================================
Slip_01 ... Slip_20  ->  each slip has
    Q1_SADP   (Java design-pattern program, 15 M)
    Q2_IoT    (Arduino / Raspberry Pi program, 15 M)
    RUN.txt   (question text + how to run)

Java (Q1)          : JDK 11+.   javac Name.java   then   java Name      (tested on JDK 21)
                     Slip 9 (Spring) is a Maven project: mvn compile exec:java
Arduino (Q2)       : Arduino IDE. One folder per sketch (folder name = .ino name).
                     Wi-Fi sketches (Slips 1, 5, 12, 16) need ESP8266/NodeMCU or ESP32, NOT Arduino Uno.
                     Other sketches run on Arduino Uno (wiring is written in the comments at the top).
Raspberry Pi (Q2)  : python3 file.py  /  ./pi_linux_commands.sh   (GPIO program needs real Pi + LEDs)
