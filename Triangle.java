import java.util.Scanner;
/**
 * TriangleClass:
 * 1) Create the instance variables: name, base, and height
 * 2) Create no-arg constructor that initializes the instance variables
 * 3) Cerate a constructor that passes the parameters for the variables
 * 4) Create writeOutput() to print the triangles name, base, and height
 * 5) Create readInput() to get the triangles name, base and height from the user
 * 6) Use setName(), setHeight(), and setBase() in order to update the variables based on the user
 * 7) Use the getArea() method in order to calculate the area based on the values
 * @author Sreeja Vadlamudi, svadlamudi@student.sdccd.edu
 * @version 1.1
 * @since 11/8/2025
 */
public class Triangle
{
    // instance variables - replace the example below with your own
    private String name;
    private double base;
    private double height;

    /**
     * Constructor for objects of class Triangle
     */
    public Triangle()
    {
        // initialise instance variables based on UML Diagram
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }
    
    /**
     * Constructor for objects of class Triangle that passes the name, base, and height.
     * @param inName The name of the triangle
     * @param inBase The length of the base of the triangle
     * @param inHeight The height of the triangle
     */
    public Triangle(String inName, double inBase, double inHeight)
    {
        // initialise instance variables based on UML Diagram
        name = inName;
        base = inBase;
        height = inHeight;
    }
    
    /**
     * Prints (prints) the triangle's name, base, height, and area.
     */
    public void writeOutput() {
        System.out.printf("Triangle name is: %s%n", name);
        System.out.printf("Triangle base is: %.1f%n", base);
        System.out.printf("Triangle height is: %.1f%n", height);
        System.out.printf("Triangle area is: %.1f%n", getArea());
    }

    /**
     * Gets input from the user for the triangle's name, base, and height, and reads it
     */
    public void readInput() {
        Scanner input = new Scanner(System.in);

        System.out.print("What is the triangle's name: ");
        name = input.nextLine();

        System.out.print("What is the triangle's base: ");
        base = input.nextDouble();

        System.out.print("What is the triangle's height: ");
        height = input.nextDouble();
    }
    
    /**
     * Sets the new name of the triangle.
     * @param newName The new name to set for the triangle
     */
    public void setName(String newName) 
    {
        name = newName;
    }
    
      /**
     * Sets the new base length of the triangle.
     * @param newBase The new base length to set
     */
    public void setBase(double newBase) 
    {
        base = newBase;
    }

    /**
     * Sets the height of the triangle.
     * @param newHeight The new height to set
     */
    public void setHeight(double newHeight) 
    {
        height = newHeight;
    }
    
    
    /**
     * Private method that will calculate the triangle’s area based on the user input.
     * @return The area of the triangle.
     */
    private double getArea() {
        return 0.5 * base * height;
    }
}