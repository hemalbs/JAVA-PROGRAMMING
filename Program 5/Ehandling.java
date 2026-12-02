import java.util.*;

class SeatAlreadyBookedException extends Exception
{
    SeatAlreadyBookedException(String msg)
    {
        super(msg);
    }
}

class Reservation
{
    boolean seats[] = new boolean[5];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException
    {
        if(seatNo < 1 || seatNo > 5)
            throw new ArrayIndexOutOfBoundsException("Invalid seat number!");

        if(seats[seatNo - 1])
            throw new SeatAlreadyBookedException("Seat already booked!");

        seats[seatNo - 1] = true;

        System.out.println("Seat reserved successfully!");
    }
}

public class Ehandling
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        int choice, n;

        while(true)
        {
            System.out.println("\n--- Railway Reservation System ---");
            System.out.println("1. Reserve Seat");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            try
            {
                choice = Integer.parseInt(sc.nextLine());

                if(choice == 0)
                {
                    System.out.println("Exiting system...");
                    break;
                }

                if(choice != 1)
                {
                    System.out.println("Invalid choice!");
                    continue;
                }

                System.out.print("Enter seat number (1-5): ");
                n = Integer.parseInt(sc.nextLine());

                r.reserveSeat(n);
            }
            catch(NumberFormatException e)
            {
                System.out.println("Incorrect input! Enter a number.");
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println(e.getMessage());
            }
            catch(SeatAlreadyBookedException e)
            {
                System.out.println(e.getMessage());
            }
            finally
            {
                System.out.println("Transaction completed.");
            }
        }

        System.out.println("\nHEMAL");
        System.out.println("1WN25CS091");
        sc.close();
    }
}