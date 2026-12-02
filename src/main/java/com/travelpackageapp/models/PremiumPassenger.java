package com.travelpackageapp.models;

public class PremiumPassenger extends Passenger {

    // Constructor required by the test
    public PremiumPassenger(String name, int passengerNumber) {
        super(name, passengerNumber, 0);
    }

    // Optional constructor if you also want to provide a balance
    public PremiumPassenger(String name, int passengerNumber, double balance) {
        super(name, passengerNumber, balance);
    }

    @Override
    public boolean signUpForActivity(Activity activity) {

        if (getBalance() >= activity.getCost() && activity.signUp()) {
            deductBalance(activity.getCost());
            addActivity(activity);
            return true;
        }

        return false;
    }
}
