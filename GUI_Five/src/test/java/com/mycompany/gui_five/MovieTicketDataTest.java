/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.gui_five;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author kiara
 */
public class MovieTicketDataTest {


    //failed
    @Test
    public void testCalculateTotalTicketPrice() {
         // Arrange
        MovieTicketData mtd = new MovieTicketData("Inception", 2, 100.0);

        // Act
        double result = mtd.CalculateTotalTicketPrice(2, 100.0);

        // The expected total = (2 * 100) * 1.14 = 228.0
        double expected = 228.0;

        // Assert
        assertEquals(expected, result, 0.001, 
            "The total ticket price should include 14% VAT and match the expected value.");
    }

    // Passed
    @Test
    public void testValidateData_False() {
        // Arrange - invalid number of tickets (0)
        MovieTicketData mtdInvalid = new MovieTicketData("Avatar", 0, 120.0);

        // Act
        boolean result = mtdInvalid.ValidateData(mtdInvalid);

        // Assert
        assertFalse(result, "Validation should fail when number of tickets is 0 or less.");
    }
  }

