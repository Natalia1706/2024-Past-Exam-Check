/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gui_five;

/**
 *
 * @author kiara
 */
public class MovieTicketData extends MovieTickets implements IMovies_Interface{

    public MovieTicketData(String movieName, int numberOfTickets, double ticketPrice) {
        super(movieName, numberOfTickets, ticketPrice);
    }
    
     @Override
    public double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice) {
         // Validate input
    if (numberOfTickets <= 0 || ticketPrice <= 0) {
        System.out.println("Cannot be less than or equal to zero");
        return 0.0; // return 0 since invalid values can't produce a valid total
    }

    // Calculate total
    double Price = numberOfTickets * ticketPrice;
    double VATIncl = Price * 1.14;
    double totalPrice = Price + VATIncl;
    return totalPrice;
    }

     @Override
    public boolean ValidateData(MovieTicketData movieTicketData) {
        if (movieTicketData.getMovieName() == null || movieTicketData.getMovieName().isEmpty()) 
            return false;
        if (movieTicketData.getTicketPrice() <= 0) 
            return false;
        if (movieTicketData.getNumberOfTickets() <= 0) 
            return false;

        return true;
    }
}

