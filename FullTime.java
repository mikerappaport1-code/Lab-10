/**
 * Lab 10 FullTime class.
 *
 * @author Michael Rappaport
 * @version 05/17/2026
 */
public class FullTime extends Employee
{
    private double salary;

    /**
     * No-argument constructor.
     */
    public FullTime()
    {
        super();
        salary = 0.0;
    }

    /**
     * Constructor that sets name, hire year, ID number, and salary.
     */
    public FullTime(String name, int hireYear, String idNum, double salary)
    {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /**
     * Sets the salary.
     */
    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    /**
     * Gets the salary.
     */
    public double getSalary()
    {
        return salary;
    }

    /**
     * Returns the full-time employee as a String.
     */
    public String toString()
    {
        return super.toString()
            + "\nSalary: " + String.format("$%,.2f", salary);
    }
}