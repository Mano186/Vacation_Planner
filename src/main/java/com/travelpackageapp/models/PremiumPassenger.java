package com.travelpackageapp.models;

public class PremiumPassenger extends Passenger {

    // Constructor used by PassengerTest
    public PremiumPassenger(String name, int passengerNumber) {
        super(name, passengerNumber, 0);
    }

    // Keep this constructor if other parts of your application use it
    public PremiumPassenger(String name, int passengerNumber, double balance) {
        super(name, passengerNumber, balance);
    }

    @Override
    public boolean signUpForActivity(Activity activity) {

        // Premium passenger can sign up without consuming activity capacity
        addActivity(activity);

        return true;
    }
}