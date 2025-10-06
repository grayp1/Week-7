"""
    Name: collatz_main.py
    Author: Paul Gray
    Created: 10/4/2025
    Purpose: A program running numbers in a sequence list.
"""


from collatz_class import CollatzSequence


def main():

    keep_going = True

    collatz_calculator = CollatzSequence()


    while keep_going:

        valid_input = False

        while not valid_input:
            try:
                user_input_str = input("Enter a natural number (must be > 0): ")
                start_number = int(user_input_str)


                if start_number > 0:
                    valid_input = True
                else:
                    print("Error: Please enter a number greater than 0.")
            
            except ValueError:
                print("Error: Invalid input. Please enter a whole number.")
        

        sequence_list = collatz_calculator.calculate_sequence(start_number)


        print("\n--- Collatz Conjecture Sequence ---")
        print(f"Starting Number: {start_number}")
        print(f"Chain Length: {len(sequence_list)} steps")
        print("Sequence:")
        print(*sequence_list, sep=', ')
        print("-------------------------------------")


        continue_check = input("\nDo you want to continue (y/n)? ").strip().lower()

        if continue_check in ('n', 'no'):
            keep_going = False
        
    print("\nThanks for exploring the Collatz Conjecture!")


if __name__ == "__main__":
    main()