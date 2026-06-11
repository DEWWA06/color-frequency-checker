package code;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean done = false;

        while (!done) {
            System.out.println("\n-----------Color Analysis Tool----------");
            System.out.println(" 1. Frequency to Wavelength           ");
            System.out.println(" 2. Wavelength to Frequency           ");
            System.out.println(" 3. Check Frequency Range             ");
            System.out.println(" 4. Frequency Range of Color          ");
            System.out.println(" 5. Compare Two Frequencies           ");
            System.out.println(" 6. Color Fun Facts (Stone, Note...)  ");
            System.out.println(" 0. Exit");
            System.out.print("Choose option (0-6): ");

            try 
            {
                int option = Integer.parseInt(sc.nextLine());

                switch (option) 
                {
                    case 1:
                        System.out.print("Enter frequency (THz): ");
                        int freq1 = Integer.parseInt(sc.nextLine());
                        System.out.println("Wavelength (nm): " + FrequencyConverter.frequencyToWavelength(freq1));
                        break;

                    case 2:
                        System.out.print("Enter wavelength (nm): ");
                        int wavelength = Integer.parseInt(sc.nextLine());
                        System.out.println("Frequency (THz): " + FrequencyConverter.wavelengthToFrequency(wavelength));
                        break;

                    case 3:
                        System.out.print("Enter frequency (THz): ");
                        double freq2 = Double.parseDouble(sc.nextLine());
                        System.out.println("Range type: " + ColorRangeChecker.getSpectrumRange(freq2));
                        break;

                    case 4:
                        System.out.print("Enter color name: ");
                        String inputColor = sc.nextLine();
                        String freqRange = ColorRangeChecker.getFrequencyRangeFromColor(inputColor);
                        System.out.println("Frequency Range: " + freqRange);
                    break;

                    case 5:
                        System.out.print("Enter first frequency (THz): ");
                        double fw1 = Double.parseDouble(sc.nextLine());
                        System.out.print("Enter second frequency (THz): ");
                        double fw2 = Double.parseDouble(sc.nextLine());
                        System.out.println(Comparer.compareFrequencies(fw1, fw2));
                        break;

                    case 6:
                        System.out.print("Enter color name (red, blue, green, violet, cyan, yellow, orange): ");
                        String colorName = sc.nextLine().trim();
                        System.out.println(FunFacts.getFunFactsByColor(colorName));
                        break;

                    case 0:
                        done = true;
                        System.out.println("Exiting. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please select between 0 and 6.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers only where required.");
            } catch (IllegalArgumentException | NoSuchElementException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An unexpected error occurred.");
            }
        }

        sc.close();
    }
}

