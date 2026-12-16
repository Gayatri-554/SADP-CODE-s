/*
  Sense a finger when it is placed on the board (TTP223 capacitive touch sensor)
  Board : Arduino Uno / Nano / Mega

  Connections:
    TTP223 VCC -> 5V     TTP223 GND -> GND     TTP223 I/O (OUT) -> pin 2
    LED (+) -> pin 13 (through 220 ohm resistor), LED (-) -> GND
*/
const int touchPin = 2;
const int ledPin   = 13;

int lastState = LOW;

void setup() {
  Serial.begin(9600);
  pinMode(touchPin, INPUT);
  pinMode(ledPin, OUTPUT);
  Serial.println("Place your finger on the touch sensor...");
}

void loop() {
  int state = digitalRead(touchPin);

  if (state != lastState) {          // print only when the state changes
    if (state == HIGH) {
      Serial.println("Finger detected on the board");
    } else {
      Serial.println("Finger removed");
    }
    lastState = state;
  }
  digitalWrite(ledPin, state);       // LED follows the sensor
  delay(50);
}
