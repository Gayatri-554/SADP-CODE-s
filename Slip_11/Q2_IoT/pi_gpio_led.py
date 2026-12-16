#!/usr/bin/env python3
"""
Python programs on Raspberry Pi using GPIO (RPi.GPIO library - pre-installed on Raspberry Pi OS)
 a) Light an LED through Python program
 b) Get input from two switches and switch on corresponding LEDs
 c) Flash an LED at a given on-time and off-time cycle, where the two times are taken from a file

Connections (BCM numbering):
    LED1 anode -> GPIO17 (pin 11) via 330 ohm resistor, cathode -> GND
    LED2 anode -> GPIO27 (pin 13) via 330 ohm resistor, cathode -> GND
    Switch1 one side -> GPIO22 (pin 15), other side -> GND
    Switch2 one side -> GPIO23 (pin 16), other side -> GND
    (internal pull-up resistors are used, so pressed switch = LOW)
Run:  python3 pi_gpio_led.py        (press Ctrl+C to stop a running option)
"""
import os
import time

import RPi.GPIO as GPIO

LED1 = 17
LED2 = 27
SWITCH1 = 22
SWITCH2 = 23
TIMING_FILE = "timing.txt"      # contains on-time and off-time in seconds, e.g.  "1 0.5"


def setup():
    GPIO.setwarnings(False)
    GPIO.setmode(GPIO.BCM)
    GPIO.setup(LED1, GPIO.OUT)
    GPIO.setup(LED2, GPIO.OUT)
    GPIO.setup(SWITCH1, GPIO.IN, pull_up_down=GPIO.PUD_UP)
    GPIO.setup(SWITCH2, GPIO.IN, pull_up_down=GPIO.PUD_UP)


def light_led():
    GPIO.output(LED1, GPIO.HIGH)
    print("LED is ON for 5 seconds")
    time.sleep(5)
    GPIO.output(LED1, GPIO.LOW)
    print("LED is OFF")


def switches_to_leds():
    print("Press switch 1 -> LED1, switch 2 -> LED2  (Ctrl+C to stop)")
    try:
        while True:
            GPIO.output(LED1, GPIO.LOW if GPIO.input(SWITCH1) else GPIO.HIGH)
            GPIO.output(LED2, GPIO.LOW if GPIO.input(SWITCH2) else GPIO.HIGH)
            time.sleep(0.05)
    except KeyboardInterrupt:
        print("\nStopped")
    finally:
        GPIO.output(LED1, GPIO.LOW)
        GPIO.output(LED2, GPIO.LOW)


def flash_from_file():
    if not os.path.exists(TIMING_FILE):
        with open(TIMING_FILE, "w") as f:
            f.write("1 0.5\n")
        print("Created sample", TIMING_FILE, "(on-time=1 s, off-time=0.5 s)")

    with open(TIMING_FILE) as f:
        values = f.read().split()
    on_time, off_time = float(values[0]), float(values[1])
    print("On time =", on_time, "s,  Off time =", off_time, "s  (Ctrl+C to stop)")

    try:
        for _ in range(10):
            GPIO.output(LED1, GPIO.HIGH)
            time.sleep(on_time)
            GPIO.output(LED1, GPIO.LOW)
            time.sleep(off_time)
    except KeyboardInterrupt:
        print("\nStopped")
    finally:
        GPIO.output(LED1, GPIO.LOW)


def main():
    setup()
    try:
        while True:
            print("\n===== MENU =====")
            print("1. Light an LED")
            print("2. Two switches -> two LEDs")
            print("3. Flash LED using on/off time from file")
            print("0. Exit")
            choice = input("Enter your choice: ").strip()
            if choice == "1":
                light_led()
            elif choice == "2":
                switches_to_leds()
            elif choice == "3":
                flash_from_file()
            elif choice == "0":
                break
            else:
                print("Invalid choice")
    finally:
        GPIO.cleanup()
        print("GPIO cleaned up. Bye!")


if __name__ == "__main__":
    main()
