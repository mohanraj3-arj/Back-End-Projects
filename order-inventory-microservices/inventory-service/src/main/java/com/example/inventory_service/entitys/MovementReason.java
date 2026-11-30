package com.example.inventory_service.entitys;

public enum MovementReason {
    INITIAL,      // first stock entry for a product
    ADJUSTMENT,   // manual correction by an admin
    RESERVE,      // stock held for an order
    RELEASE,      // held stock given back
    CONFIRM  

}
