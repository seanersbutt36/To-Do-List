import java.util.Scanner;

public class Task {
    private String description = "";
    private String date = "";

    // Constructor
    public Task(Scanner _input) {

        SetDescription(_input);
        SetDate(_input);
    }

    public Task(String _savedDescription, String _savedDate) {
        description = _savedDescription;
        date = _savedDate;
    }

    public String GetDescription() { return description; }
    public String GetDate() { return date; }

    public void SetDescription(Scanner _input) {
        System.out.println("Enter your task:");
        description = _input.nextLine();
    }

    public void SetDate(Scanner _input) {
        boolean goodDate = false;
        String newDate = "";

        System.out.println("Enter the due date. Format (MMDDYYYY):");
        while (!goodDate) {
            if (!_input.hasNextInt()) {
                System.out.println("Please follow the format.");
                _input.next();
                continue;
            }
            int inputDate = _input.nextInt();

            if (inputDate < 12320000 && inputDate > 1000000) {
                int month = inputDate / 1000000;
                inputDate = inputDate % 1000000;
                int day = inputDate / 10000;
                int year = inputDate % 10000;
            
                newDate = month + "/" + day + "/" + year;

                goodDate = true;
            }
            else System.out.println("Please put in the full date.");
        }

        date = newDate;
    }

    int IntLength(int num) {
        int i = 0;

        while(num > 0) {
            num /= 10;
            i++;
        }

        return i;
    }



    public void Edit(Scanner _input) {
        System.out.println("1. Description   2. Due Date");
        System.out.print("Choose an information to edit: ");
        
        if (!_input.hasNextInt()) {
            System.out.println("Please enter a number.");
            _input.next();
        }

        int choice = _input.nextInt();
        _input.nextLine();

        switch (choice) {
            case 1:
                SetDescription(_input);
                break;
            case 2:
                SetDate(_input);
                break;
            default:
                System.out.println("Please enter a number from the options.");
                break;
        }
    }

    public void Display() {
        System.out.println(description + "\n" + date);
    }
}
