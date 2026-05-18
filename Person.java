/**
 * Lab 10 Person class.
 *
 * @author Michael Rappaport
 * @version 05/17/2026
 */
public class Person
{
    private String name;
    public static final int CURRENT_YEAR = 2025;

    /**
     * No-argument constructor.
     */
    public Person()
    {
        name = "No name yet";
    }

    /**
     * Constructor that sets the person's name.
     */
    public Person(String name)
    {
        this.name = name;
    }

    /**
     * Sets the person's name.
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     * Gets the person's name.
     */
    public String getName()
    {
        return name;
    }

    /**
     * Returns the person as a String.
     */
    public String toString()
    {
        return "Name: " + name;
    }
}