/*
  Use an LDR to vary the light intensity of an LED (the darker it is, the brighter the LED)
  Board : Arduino Uno / Nano / Mega

  Connections (voltage divider):
    5V -> LDR -> A0 -> 10k ohm resistor -> GND
    LED (+) -> pin 9 (PWM pin) through 220 ohm resistor, LED (-) -> GND
*/
const int ldrPin = A0;
const int ledPin = 9;       // must be a PWM pin (~)

void setup() {
  Serial.begin(9600);
  pinMode(ledPin, OUTPUT);
}

void loop() {
  int ldrValue = analogRead(ldrPin);                  // 0 (dark) ... 1023 (bright)
  int brightness = map(ldrValue, 0, 1023, 255, 0);    // more light -> dimmer LED
  brightness = constrain(brightness, 0, 255);
  analogWrite(ledPin, brightness);

  Serial.print("LDR value: ");
  Serial.print(ldrValue);
  Serial.print("   LED brightness (0-255): ");
  Serial.println(brightness);
  delay(200);
}
