// Name: [Your Name Here]
// Student Number: [Your Student Number Here]

/**
 * The BMI class stores the user's details and performs the BMI calculation.
 * It is completely separated from the GUI logic.
 */
public class BMI {
    // 1.1 - 1.3: Fields to store name, height, and weight
    private String name;
    private double height;
    private double weight;

    // 1.4: A parameterised constructor to set the user's name, height, and weight
    public BMI(String name, double height, double weight) {
        this.name = name;
        this.height = height;
        this.weight = weight;
    }

    // 1.5: Separate setter and getter methods for each field
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    // 1.6: A method called calculateBMI() that calculates and returns the user's BMI as a float value
    public float calculateBMI() {
        // Calculation: weight (kg) / (height (m) * height (m))
        return (float) (this.weight / (this.height * this.height));
    }
}
