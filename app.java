import java.util.ArrayList;
//import java.util.Collections; // For sorting
import java.util.Scanner;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;

public class app {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        boolean quit = false;

        try (BufferedReader reader = new BufferedReader (new FileReader("output.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task savedTask = new Task(line, reader.readLine());
                tasks.add(savedTask);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        while (!quit) {

            if (!tasks.isEmpty()) {
                System.out.println();

                for (int i = 0; i < tasks.size(); i++) {
                    System.out.print(i + ". ");
                    tasks.get(i).Display();
                    System.out.println("---------------------------------");
                }

                try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
                    for (int i = 0; i < tasks.size(); i++) {
                        writer.write(tasks.get(i).GetDescription());
                        writer.newLine();
                        writer.write(tasks.get(i).GetDate());
                        writer.newLine();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                File file = new File("output.txt");
                file.delete();
            }

            System.out.println("1. Add   2. Remove   3. Edit   4. Complete   5. Quit\n");
            System.out.print("Choose an option: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number.");
                input.next();
                continue;
            }

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    /// Adding a new task
                    Task newTask = new Task(input);
                    tasks.add(newTask);
                    System.out.println();
                    break;
                case 2:
                    /// Remove a task
                    System.out.print("Choose a task to remove: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a number.");
                        input.next();
                        continue;
                    }

                    choice = input.nextInt();
                    input.nextLine();

                    if (choice > -1 && choice < tasks.size()) {
                        tasks.remove(choice);
                    } else {
                        System.out.println("Please enter a number from the task list.");
                    }

                    System.out.println();
                    break;
                case 3:
                    /// Edit an edit
                    System.out.print("Choose a task to edit: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a number.");
                    }
                    
                    choice = input.nextInt();
                    input.nextLine();

                    if (choice > -1 && choice < tasks.size()) {
                        tasks.get(choice).Edit(input);
                    } else {
                        System.out.println("Please enter a number from the task list.");
                    }

                    System.out.println();
                    break;
                case 4:
                    /// Complete a task
                    System.out.print("Choose a task that you want to complete: ");
                    if (!input.hasNextInt()) {
                        System.out.println("Please enter a number.");
                        input.next();
                        continue;
                    }

                    choice = input.nextInt();

                    if (choice > -1 && choice < tasks.size()) {
                        tasks.remove(choice);
                    } else {
                        System.out.println("Please enter a number from the task list.");
                    }

                    System.out.println();
                    break;
                case 5:
                    /// Quitting
                    quit = true;
                    break;
                default:
                    System.out.println("Please choose a number from the options.");
                    break;
            }
        }

        input.close();

        return;
    }
}