/*
  Sense (scan) the available Wi-Fi networks using Arduino
  Board   : NodeMCU / ESP8266 (default) or ESP32  - Arduino Uno has no Wi-Fi
  Setup   : Tools > Board > "NodeMCU 1.0 (ESP-12E Module)" (or ESP32 Dev Module)
  Monitor : Serial Monitor at 115200 baud
*/
#if defined(ESP32)
  #include <WiFi.h>
  #define OPEN_AUTH WIFI_AUTH_OPEN
#else
  #include <ESP8266WiFi.h>
  #define OPEN_AUTH ENC_TYPE_NONE
#endif

void setup() {
  Serial.begin(115200);
  delay(1000);
  WiFi.mode(WIFI_STA);      // station mode
  WiFi.disconnect();        // disconnect from any previous network
  delay(100);
  Serial.println();
  Serial.println("Wi-Fi network scanner ready");
}

void loop() {
  Serial.println("\nScanning for networks...");
  int n = WiFi.scanNetworks();          // returns number of networks found

  if (n <= 0) {
    Serial.println("No networks found");
  } else {
    Serial.print(n);
    Serial.println(" network(s) found");
    Serial.println("No | SSID                             | RSSI (dBm) | Security");
    for (int i = 0; i < n; i++) {
      Serial.print(i + 1);
      Serial.print(" | ");
      Serial.print(WiFi.SSID(i));
      Serial.print(" | ");
      Serial.print(WiFi.RSSI(i));
      Serial.print(" | ");
      Serial.println(WiFi.encryptionType(i) == OPEN_AUTH ? "Open" : "Secured");
      delay(10);
    }
  }
  delay(5000);              // scan again after 5 seconds
}
