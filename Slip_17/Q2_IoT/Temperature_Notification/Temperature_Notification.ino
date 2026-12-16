/*
  Get temperature notification using Arduino and LM35 temperature sensor
  Board : Arduino Uno / Nano / Mega

  Connections:
    LM35 pin 1 (+Vs) -> 5V     LM35 pin 2 (Vout) -> A0     LM35 pin 3 -> GND
    Buzzer (+) -> pin 8, Buzzer (-) -> GND   (optional)
    LED (+) -> pin 13 through 220 ohm resistor, LED (-) -> GND
*/
const int sensorPin = A0;
const int ledPin    = 13;
const int buzzerPin = 8;
const float THRESHOLD = 35.0;      // notification limit in degree Celsius

void setup() {
  Serial.begin(9600);
  pinMode(ledPin, OUTPUT);
  pinMode(buzzerPin, OUTPUT);
  Serial.println("Temperature monitor started");
}

void loop() {
  int reading = analogRead(sensorPin);
  float voltage = reading * 5.0 / 1023.0;      // ADC value -> volts
  float tempC = voltage * 100.0;               // LM35: 10 mV per degree C

  Serial.print("Temperature: ");
  Serial.print(tempC);
  Serial.println(" C");

  if (tempC > THRESHOLD) {
    Serial.println("NOTIFICATION: Temperature is HIGH!");
    digitalWrite(ledPin, HIGH);
    digitalWrite(buzzerPin, HIGH);
  } else {
    digitalWrite(ledPin, LOW);
    digitalWrite(buzzerPin, LOW);
  }
  delay(1000);
}
