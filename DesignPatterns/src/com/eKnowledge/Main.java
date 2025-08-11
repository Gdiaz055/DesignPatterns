package com.eKnowledge;

import static com.eKnowledge.TaxCalculator.*;

public class Main {

    public static void main(String[] args) {
	// write your code here
        User user = new User("Cludia MM");
        user.sayHello();
        TaxCalculator txc = new TaxCalculator2020();
        System.out.println("calculateTax is: " + txc.calculateTax());
    }
}
