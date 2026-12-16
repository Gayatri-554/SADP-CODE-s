/*
  Connect with the available Wi-Fi using Arduino
  Board   : NodeMCU / ESP8266 (default) or ESP32  - Arduino Uno has no Wi-Fi
  Monitor : Serial Monitor at 115200 baud
  CHANGE the SSID and PASSWORD below to your own Wi-Fi network / mobile hotspot.
*/
#if defined(ESP32)
  #include <WiFi.h>
#else
  #include <ESP8266WiFi.h>
#endif

const char* ssid     = "YOUR_WIFI_NAME";
const char* password = "YOUR_WIFI_PASSWORD";

void connectToWiFi() {
  Serial.print("\nConnecting to ");
  Serial.println(ssid);

  WiFi.mode(WIFI_STA);
  WiFi.begin(ssid, password);

  unsigned long start = millis();
  while (WiFi.status() != WL_CONNECTED && millis() - start < 20000) {   // 20 s timeout
    delay(500);
    Serial.print(".");
  }

  if (WiFi.status() == WL_CONNECTED) {
    Serial.println("\nWi-Fi connected!");
    Serial.print("IP address : ");
    Serial.println(WiFi.localIP());
    Serial.print("Signal     : ");
    Serial.print(WiFi.RSSI());
    Serial.println(" dBm");
  } else {
    Serial.println("\nConnection failed. Check SSID / password.");
  }
}

void setup() {
  Serial.begin(115200);
  delay(1000);
  connectToWiFi();
}

void loop() {
  if (WiFi.status() != WL_CONNECTED) {
    Serial.println("Wi-Fi connection lost, reconnecting...");
    connectToWiFi();
  }
  delay(5000);
}
