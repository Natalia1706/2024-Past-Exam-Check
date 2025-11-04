/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.movie_ticket_array;

/**
 *
 * @author kiara
 */
public class Movie_Ticket_Array {

    public static void main(String[] args) {
       
        // Create a two dimensionnal array
        int[][] numOfmovietickets = {{3000,1500,1700},
                                    {3500,1200,1600}};
        // Crreate two 1D arrays
        String[] Months = {"JAN" , "FEB" , "MAR"};
        String[] cinema = {"Napoleon", "Oppenheimer"};
        
        
       // Make an instance for the movie ticket class     
        MovieTickets mt = new MovieTickets();
        // make a total sales array equal to the 1d array for cinema
        int[] totalSales = new int[cinema.length];
        
        
        // Display title 
        System.out.println("MOVIE TICKETS SALE REPORT - 2024");
        // leave a line
        System.out.println("");
        
        // call the 1D array to display the months as headings 
        System.out.println("\t\t" + Months[0] + "\t\t" + Months[1] + "\t\t" + Months[2]);
        System.out.println("-".repeat(60));
        
        // use a for loop to display the number of movie tickets with relevant cinemas
        for (int i = 0; i < numOfmovietickets.length; i++) {
            // cinema names
            System.out.print(cinema[i] + "\t");
            for (int j = 0; j < numOfmovietickets[i].length; j++) {
                // display 2d array in table format
            System.out.print(numOfmovietickets[i][j] + "\t\t"); 
            }
            // leave a line
            System.out.println("");

         // Flatten the 2D row into a 1D array for total calculation
            totalSales[i] = mt.TotalMovieSales(numOfmovietickets[i]);
            System.out.println();
        }

        // Display
        System.out.println();
        for (int i = 0; i < cinema.length; i++) {
            System.out.println("Total movie ticket sales for " + cinema[i] + " = " + totalSales[i]);
        }

        String topMovie = mt.TopMovie(cinema, totalSales);
        System.out.println("\nTop performing movie: " + topMovie);
        }
        
         
        
    }
    



