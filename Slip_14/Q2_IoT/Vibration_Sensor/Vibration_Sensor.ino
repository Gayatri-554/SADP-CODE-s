/*
  Detect vibration of an object using a vibration sensor module (SW-420)
  Board : Arduino Uno / Nano / Mega

  Connections:
    Sensor VCC -> 5V      Sensor GND -> GND      Sensor DO -> pin 7
    LED (+) -> pin 13 (through 220 ohm resistor), LED (-) -> GND (pin 13 also has onboard LED)
  Note: adjust the blue potentiometer on the module to change the sensitivity.
        If your module gives LOW on vibration, change ACTIVE_STATE to LOW.
*/
const int sensorPin = 7;
const int ledPin    = 13;
const int ACTIVE_STATE = HIGH;     // sensor output level when vibration is detected

void setup() {
  Serial.begin(9600);
  pinMode(sensorPin, INPUT);
  pinMode(ledPin, OUTPUT);
  Serial.println("Vibration sensor ready...");
}

void loop() {
  if (digitalRead(sensorPin) == ACTIVE_STATE) {
    digitalWrite(ledPin, HIGH);
    Serial.println("Vibration detected!");
    delay(300);                    // keep LED on briefly
  } else {
    digitalWrite(ledPin, LOW);
  }
}
