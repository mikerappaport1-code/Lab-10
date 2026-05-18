/**
 * Lab 10 HRDemo driver class.
 *
 * @author Michael Rappaport
 * @version 05/17/2026
 */
public class HRDemo
{
    /**
     * Main method that tests the Person, Employee, FullTime, and Adjunct classes.
     */
    public static void main(String[] args)
    {
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);

        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);

        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");

        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);

        Person[] staff = {fred, barney, wilma, betty, wilma2};

        printStaff(staff);

        System.out.println("wilma and wilma2 are the same person: " + wilma.equals(wilma2));
        System.out.println();

        if (wilma.equals(wilma2))
        {
            wilma.setName("Slate, Wilma");
        }

        Person[] staff2 = {fred, barney, wilma, betty};

        printStaff(staff2);
    }

    /**
     * Prints all staff members in the array.
     */
    public static void printStaff(Person[] staff)
    {
        for (int i = 0; i < staff.length; i++)
        {
            System.out.println("Employee" + (i + 1));
            System.out.println(staff[i]);
            System.out.println();
        }
    }
}