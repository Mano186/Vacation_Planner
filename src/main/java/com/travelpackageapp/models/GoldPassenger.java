package com.travelpackageapp.models;

public class GoldPassenger extends Passenger {

    public GoldPassenger(String name, int passengerNumber, double balance) {
        super(name, passengerNumber, balance);
    }

    @Override
    public boolean signUpForActivity(Activity activity) {

        double discountedCost = activity.getCost() * 0.9;

        if (getBalance() >= discountedCost && activity.signUp()) {
            deductBalance(discountedCost);
            addActivity(activity);
            return true;
        }

        return false;
    }
}