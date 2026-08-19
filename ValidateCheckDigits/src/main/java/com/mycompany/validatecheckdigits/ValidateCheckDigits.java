/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.validatecheckdigits;

/**
 *
 * @author Solo
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ValidateCheckDigits {

    public static void main(String[] args) {


        String inputFile = "accounts.txt";
        String outputFile = "validAccounts.txt";

        try {

            PrintWriter output;

            try (Scanner fileInput = new Scanner(new File(inputFile))) {
                output = new PrintWriter(outputFile);
                System.out.println("Account Number Validation");
                System.out.println("-------------------------");
                
                while (fileInput.hasNextLine()) {
                    String accountNumber = fileInput.nextLine().trim();
                    
                    if (accountNumber.length() != 6) {
                        System.out.println(accountNumber + " - INVALID");
                        continue;
                    }
                    
                    if (!accountNumber.matches("\\d{6}")) {
                        System.out.println(accountNumber + " - INVALID");
                        continue;
                    }
                    
                    int sum = 0;
                    
                    for (int i = 0; i < 5; i++) {
                        sum += Character.getNumericValue(accountNumber.charAt(i));
                    }
                    
                    int lastDigit = Character.getNumericValue(accountNumber.charAt(5));
                    
                    int remainder = sum % 10;
                    
                    if (remainder == lastDigit) {
                        
                        System.out.println(accountNumber + " - VALID");
                        
                        output.println(accountNumber);
                        
                    } else {
                        
                        System.out.println(accountNumber + " - INVALID");
                    }
                }
            }
            output.close();

            System.out.println();
            System.out.println("Validation complete.");
            System.out.println("Valid account numbers were written to: "
                    + outputFile);

        } catch (FileNotFoundException e) {

            System.out.println("Error: Input file could not be found.");
            System.out.println("Make sure accounts.txt is in the correct folder.");
        }
    }
}
