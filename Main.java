package Task1_OnlineReservationSystem;
import java.util.*;
public class Main{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        String username="admin";
        String password="1234";

        System.out.println("Enter Username : ");
        String user=in.nextLine();

        System.out.println("Enter Password");
        String pass=in.nextLine();

        if(user.equals(username)&&pass.equals(password)){
            System.out.println("Login Successfull");
        }
        else{
            System.out.println("Login Failed");
        }

        ArrayList<Reservation>list=new ArrayList<>();
        int pnrCounter=1000;

        int choice;
        do{
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.println("3. Exit");
            System.out.println("Enter Your Choice");

            choice=in.nextInt();
            in.nextLine();

            switch(choice){
                case 1:
                    Reservation r =new Reservation();
                    System.out.println("Enter Passenger Name : ");
                    r.name=in.nextLine();
                   
                    System.out.println("Enter Train Number : ");
                    r.trainNumber=in.nextInt();
                    in.nextLine();

                    if(r.trainNumber==12345){
                        r.trainName="Chennai Express";
                    }
                    else if(r.trainNumber==54321){
                        r.trainName="Banglore Express";
                    }
                    else{
                        r.trainName="Unknown Train";
                    }


                    System.out.println("Enter Class Type : ");
                    r.classType=in.nextLine();

                    System.out.println("Enter Journey Date : ");
                    r.date=in.nextLine();

                    System.out.println("From : ");
                    r.from=in.nextLine();

                    System.out.println("To : ");
                    r.to=in.nextLine();

                    r.pnr=pnrCounter;
                    pnrCounter++;

                    list.add(r);
                    System.out.println("Registrarion Successful !");
                    System.out.println("Your PNR Number is : "+r.pnr);

                    break;
                case 2:
                    System.out.println("Enter PNR Number to cancel : ");
                    int enteredPNR=in.nextInt();
                    in.nextLine();

                    boolean found=false;
                    for(int i=0;i<list.size();i++){
                        if(list.get(i).pnr==enteredPNR){

                            Reservation temp=list.get(i);
                            System.out.println("\nTicket Details:");
                            System.out.println("Passenger Name : " + temp.name);
                            System.out.println("Train Name : " + temp.trainName);
                            System.out.println("From : " + temp.from + " To : " + temp.to);
                            System.out.println("Journey Date : " + temp.date);
                            System.out.println("Class Type : " + temp.classType);
                            System.out.println("PNR : " + temp.pnr);

                            System.out.println("\nConfirm Cancellation (Y/N): ");
                            String confirm = in.nextLine();

                            if(confirm.equalsIgnoreCase("Y")){
                                list.remove(i);
                                System.out.println("Ticket Cancelled Successfully");
                            }
                            else{
                                System.out.println("Cancellation Aborted");
                            }
                            found=true;
                            break;

                        }
                    }
                    if(!found){
                        System.out.println("PNR not found");
                    }
                    break;
                case 3:
                    System.out.println("Thank You !");
                    break;
                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
        while (choice!=3);

    }
}