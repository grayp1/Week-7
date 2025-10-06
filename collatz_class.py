"""
    Name: collatz_class.py
    Author: Paul Gray
    Created: 10/4/2025
    Purpose: A class program for collatz_main.py
"""


class CollatzSequence:


    def calculate_sequence(self, num):


        sequence = []


        if num <= 0:
            return sequence


        while num != 1:
            sequence.append(num)

            if num % 2 == 0:
                num = num // 2
            
            else: num = (3 * num) + 1


        sequence.append(1)


        return sequence