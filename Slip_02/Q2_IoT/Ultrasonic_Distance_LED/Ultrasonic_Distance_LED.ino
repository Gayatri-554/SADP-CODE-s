/*
  Measure distance using HC-SR04 ultrasonic sensor and blink an LED
  The nearer the object, the faster the LED blinks.
  Board : Arduino Uno / Nano / Mega

  Connections:
    HC-SR04 VCC  -> 5V          HC-SR04 GND  -> GND
    HC-SR04 TRIG -> pin 9       HC-SR04 ECHO -> pin 10
    LED (+) -> pin 13 (through 220 ohm resistor), LED (-) -> GND
*/
const int trigPin = 9;
const int echoPin = 10;
const int ledPin  = 13;

void setup() {
  Serial.begin(9600);
  pinMode(trigPin, OUTPUT);
  pinMode(echoPin, INPUT);
  pinMode(ledPin, OUTPUT);
}

void loop() {
  // send a 10 microsecond pulse on TRIG
  digitalWrite(trigPin, LOW);
  delayMicroseconds(2);
  digitalWrite(trigPin, HIGH);
  delayMicroseconds(10);
  digitalWrite(trigPin, LOW);

  // measure the time of the echo pulse (timeout 30 ms ~ 5 m)
  long duration = pulseIn(echoPin, HIGH, 30000);

  if (duration == 0) {
    Serial.println("Out of range / no echo");
    digitalWrite(ledPin, LOW);
    delay(300);
    return;
  }

  float distance = duration * 0.0343 / 2.0;     // distance in cm

  Serial.print("Distance: ");
  Serial.print(distance);
  Serial.println(" cm");

  // blink delay depends on distance: 50 ms (very near) ... 1000 ms (far)
  int blinkDelay = constrain((int)(distance * 10), 50, 1000);
  digitalWrite(ledPin, HIGH);
  delay(blinkDelay);
  digitalWrite(ledPin, LOW);
  delay(blinkDelay);
}
