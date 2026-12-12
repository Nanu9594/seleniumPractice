package FactoryTest;

import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

/**
 * @Factory creates several instances of a test class, each with different data.
 */
public class FactoryDemo {

    private final String name;

    public FactoryDemo() {
        this("default");
    }

    public FactoryDemo(String name) {
        this.name = name;
    }

    @Factory
    public static Object[] createInstances() {
        return new Object[]{
                new FactoryDemo("instance-A"),
                new FactoryDemo("instance-B"),
                new FactoryDemo("instance-C")
        };
    }

    @Test
    public void factoryTest() {
        System.out.println("Running factoryTest for " + name);
        Assert.assertNotNull(name);
    }
}

