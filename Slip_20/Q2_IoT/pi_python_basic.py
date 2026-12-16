#!/usr/bin/env python3
"""
Python programs on Raspberry Pi
 a) Read your name and print Hello message with name
 b) Read two numbers and print their sum, difference, product and division
 c) Word and character count of a given string
 d) Area of a given shape (rectangle, triangle and circle)
Run:  python3 pi_python_basic.py
"""
import math


def hello():
    name = input("Enter your name: ")
    print("Hello, " + name + "!")


def arithmetic():
    a = float(input("Enter first number : "))
    b = float(input("Enter second number: "))
    print("Sum        =", a + b)
    print("Difference =", a - b)
    print("Product    =", a * b)
    if b != 0:
        print("Division   =", a / b)
    else:
        print("Division   = not possible (division by zero)")


def count_words_chars():
    text = input("Enter a string: ")
    words = len(text.split())
    chars = len(text)
    chars_no_space = len(text.replace(" ", ""))
    print("Word count                 :", words)
    print("Character count            :", chars)
    print("Character count (no spaces):", chars_no_space)


def area_of_shape():
    shape = input("Enter shape (rectangle / triangle / circle): ").strip().lower()
    if shape == "rectangle":
        length = float(input("Enter length : "))
        breadth = float(input("Enter breadth: "))
        print("Area of rectangle =", length * breadth)
    elif shape == "triangle":
        base = float(input("Enter base  : "))
        height = float(input("Enter height: "))
        print("Area of triangle =", 0.5 * base * height)
    elif shape == "circle":
        radius = float(input("Enter radius: "))
        print("Area of circle =", round(math.pi * radius * radius, 2))
    else:
        print("Unknown shape")


def main():
    menu = {
        "1": ("Hello message", hello),
        "2": ("Arithmetic operations", arithmetic),
        "3": ("Word and character count", count_words_chars),
        "4": ("Area of a shape", area_of_shape),
    }
    while True:
        print("\n===== MENU =====")
        for key, (title, _) in menu.items():
            print(key + ". " + title)
        print("0. Exit")
        choice = input("Enter your choice: ").strip()
        if choice == "0":
            print("Bye!")
            break
        if choice in menu:
            try:
                menu[choice][1]()
            except ValueError:
                print("Invalid number entered, please try again.")
        else:
            print("Invalid choice")


if __name__ == "__main__":
    main()
