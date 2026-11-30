package com.example.inventory_service.entitys;

public enum ReservationStatus {

     RESERVED,    // stock is held for an order
    CONFIRMED,   // payment done, stock permanently deducted
    RELEASED,    // order cancelled or failed, stock given back
    EXPIRED 
} 
