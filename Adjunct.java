/**
 * Lab 10 Adjunct class.
 *
 * @author Michael Rappaport
 * @version 05/17/2026
 */
public class Adjunct extends Employee
{
    private double hours;
    private double hrRate;

    /**
     * No-argument constructor.
     */
    public Adjunct()
    {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    /**
     * Constructor that sets name, hire year, ID number, hours, and hourly rate.
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate)
    {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Sets the hours and hourly rate.
     */
    public void setAdjunctInfo(double hours, double hrRate)
    {
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /**
     * Gets the hours.
     */
    public double getHours()
    {
        return hours;
    }

    /**
     * Gets the hourly rate.
     */
    public double getHrRate()
    {
        return hrRate;
    }

    /**
     * Gets the salary.
     */
    public double getSalary()
    {
        return hours * hrRate;
    }

    /**
     * Returns the adjunct employee as a String.
     */
    public String toString()
    {
        return super.toString()
            + "\nHours: " + hours
            + ", Hourly Rate: " + hrRate
            + ", Salary: " + String.format("$%,.2f", getSalary());
    }
}