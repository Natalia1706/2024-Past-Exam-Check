/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.movie_ticket_array;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author kiara
 */
public class MovieTicketsTest {
    MovieTickets movie = new MovieTickets(); 
    
    // Passed
    @Test
    public void CalculateTotalSales_ReturnsExpectedTotalSales() {
        int[] sales = {100, 200, 300};
        int result = movie.TotalMovieSales(sales);
        assertEquals(600, result, "Total sales should be 600");
    }

    //passed
    @Test
    public void TopMovieSales_ReturnsTopMovie() {
        String[] movies = {"Avatar", "Titanic", "Inception"};
        int[] totalSales = {500, 700, 600};
        String result = movie.TopMovie(movies, totalSales);
        assertEquals("Titanic", result, "Top movie should be Titanic");
    }
}
