package com.concrete;

import com.interfaces.Spray;
import com.interfaces.SprayFactory;

/**
 *  ConcreteFactory class.
 */
public class ConcreteFactory implements SprayFactory {

    // Implementation of a method to create a Spray type of product.
    @Override
    public Spray createSpray(Spray sp) {

        // Creating a spray.
        Spray spray;

        // Checking type of product to create.
        if (sp instanceof HairSpray) {

            // Creating HairSpray.
            spray = new HairSpray(((HairSpray) sp).name);
            System.out.println("Hair Spray Created.");

        } else {

            // Creating BodySpray.
            spray = new BodySpray(((BodySpray)sp).name);
            System.out.println("Body Spray Created.");

        }

        // Return statement.
        return spray;

    }
}
