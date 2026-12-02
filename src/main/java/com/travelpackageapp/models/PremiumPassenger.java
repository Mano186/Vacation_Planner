package com.travelpackageapp.models;

public class PremiumPassenger extends Passenger {

    public PremiumPassenger(String name, int passengerNumber) {
        super(name, passengerNumber, 1000);
    }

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
