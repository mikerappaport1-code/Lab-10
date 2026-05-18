/**
 * Lab 10 Employee class.
 *
 * @author Michael Rappaport
 * @version 05/17/2026
 */
public class Employee extends Person
{
    private int hireYear;
    private String idNum;

    /**
     * No-argument constructor.
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }

    /**
     * Constructor that sets name, hire year, and ID number.
     */
    public Employee(String name, int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Sets the hire year.
     */
    public void setHireYear(int hireYear)
    {
        this.hireYear = hireYear;
    }

    /**
     * Gets the hire year.
     */
    public int getHireYear()
    {
        return hireYear;
    }

    /**
     * Sets the ID number.
     */
    public void setIdNum(String idNum)
    {
        this.idNum = idNum;
    }

    /**
     * Gets the ID number.
     */
    public String getIdNum()
    {
        return idNum;
    }

    /**
     * Gets years of service.
     */
    public int getServiceYears()
    {
        return CURRENT_YEAR - hireYear;
    }

    /**
     * Compares employees by ID number.
     */
    public boolean equals(Object o)
    {
        boolean isEqual = false;

        if (o != null && getClass() == o.getClass())
        {
            Employee copy = (Employee)o;

            if (idNum.equalsIgnoreCase(copy.idNum))
            {
                isEqual = true;
            }
        }

        return isEqual;
    }

    /**
     * Returns the employee as a String.
     */
    public String toString()
    {
        return super.toString()
            + "\nID Number: " + idNum
            + "\nYear Hired: " + hireYear
            + ", Years Of Service: " + getServiceYears();
    }
}