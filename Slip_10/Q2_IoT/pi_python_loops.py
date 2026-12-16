#!/usr/bin/env python3
"""
Python programs on Raspberry Pi
 a) Print a name 'n' times (name and n read from standard input) using for and while loops
 b) Handle Divide by Zero exception
 c) Print current time 10 times with an interval of 10 seconds
 d) Read a file line by line and print the word count of each line
Run:  python3 pi_python_loops.py
"""
import os
import time
from datetime import datetime


def print_name_n_times():
    name = input("Enter a name: ")
    n = int(input("Enter n: "))

    print("--- using for loop ---")
    for i in range(n):
        print(i + 1, name)

    print("--- using while loop ---")
    i = 0
    while i < n:
        print(i + 1, name)
        i += 1


def divide_by_zero():
    try:
        a = int(input("Enter numerator  : "))
        b = int(input("Enter denominator: "))
        print("Result =", a / b)
    except ZeroDivisionError:
        print("Error: division by zero is not allowed")
    except ValueError:
        print("Error: please enter whole numbers only")
    finally:
        print("Division program finished")


def print_time_10_times():
    for i in range(10):
        print(i + 1, "->", datetime.now().strftime("%d-%m-%Y %H:%M:%S"))
        if i < 9:
            time.sleep(10)       # 10 seconds interval


def word_count_per_line():
    filename = input("Enter file name (default sample.txt): ").strip() or "sample.txt"
    if not os.path.exists(filename):
        print("File not found:", filename)
        return
    with open(filename, "r") as f:
        for line_no, line in enumerate(f, start=1):
            print("Line", line_no, ": ", len(line.split()), "word(s)")


def main():
    menu = {
        "1": ("Print name n times", print_name_n_times),
        "2": ("Handle divide by zero", divide_by_zero),
        "3": ("Print current time 10 times (10 s interval)", print_time_10_times),
        "4": ("Word count of each line of a file", word_count_per_line),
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
