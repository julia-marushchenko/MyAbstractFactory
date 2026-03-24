/**
 *  Java program with Abstract Factory pattern realization. Contains abstract interfaces of factory and product with
 *  their concrete classes. In Main class are instances of the products with their usage by ConcreteFactory class.
 */

package com;

import com.concrete.BodySpray;
import com.concrete.ConcreteFactory;
import com.concrete.HairSpray;
import com.interfaces.Spray;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating products to produce with their names.
        Spray hs = new HairSpray("Hair Spray");
        Spray bs = new BodySpray("Body Spray");

        // Creating a factory instance.
        ConcreteFactory factory = new ConcreteFactory();

        // Calling method createSpray() to produce sprays.
        factory.createSpray(hs);
        factory.createSpray(bs);

    }
}