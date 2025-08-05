#include <WiFi.h>
#include <WebServer.h>

const char* ssid = "DIGI-j99d";
const char* password = "mGy6UDES";

const int ledPin = 15; 

WebServer server(80);

void handleLedControl() {
  String state = server.hasArg("state") ? server.arg("state") : "";

  if (state == "on") {
    digitalWrite(ledPin, HIGH);
    server.send(200, "text/plain", "LED aprins");
  } else if (state == "off") {
    digitalWrite(ledPin, LOW);
    server.send(200, "text/plain", "LED stins");
  } else {
    server.send(400, "text/plain", "Comanda invalida");
  }
}

void setup() {
  Serial.begin(115200);
  pinMode(ledPin, OUTPUT);
  digitalWrite(ledPin, LOW);

  WiFi.begin(ssid, password);
  Serial.print("Conectare la WiFi...");
  while (WiFi.status() != WL_CONNECTED) {
    delay(500);
    Serial.print(".");
  }

  Serial.println("\nConectat la WiFi!");
  Serial.print("Adresa IP: ");
  Serial.println(WiFi.localIP());

  server.on("/led", handleLedControl);
  server.begin();
  Serial.println("Server HTTP pornit.");
}

void loop() {
  server.handleClient();
}
