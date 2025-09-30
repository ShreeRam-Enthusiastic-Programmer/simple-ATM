import java.util.*;


public class Main {
    public static void main(String[] args)  {
        Maintwo atm=new Maintwo();
        int pass101=1234;
        int pass102=1235;
        int pass103=1236;
        int pass104=1237;
        int pass105=1238;
        int pass;
        int passosdofo=0;
        System.out.println(passosdofo);



        System.out.println("Enter user id :");
        Scanner sc=new Scanner(System.in);
        int id= sc.nextInt();
        switch (id){
            case 101:
                System.out.println("enter pass code :");
                pass= sc.nextInt();
                if(pass==pass101){
                    System.out.println("welcome shreeram");
                    atm.atmm();

                }else {
                    System.out.println("invalid pass code or user id!");
                }
                break;

            case 102:
                System.out.println("enter pass code :");
                pass= sc.nextInt();
                if(pass==pass102){
                    System.out.println("welcome shreeram");
                    atm.atmm();

                }else {
                    System.out.println("invalid pass code or user id!");
                }
                break;

            case 103:
                System.out.println("enter pass code :");
                pass= sc.nextInt();
                if(pass==pass103){
                    System.out.println("welcome shreeram");
                    atm.atmm();

                }else {
                    System.out.println("invalid pass code or user id!");
                }
                break;

            case 104:
                System.out.println("enter pass code :");
                pass= sc.nextInt();
                if(pass==pass104){
                    System.out.println("welcome shreeram");
                    atm.atmm();


                }else {
                    System.out.println("invalid pass code !");
                }
                break;

            case 105:
                System.out.println("enter pass code :");
                pass= sc.nextInt();
                if(pass==pass105){
                    System.out.println("welcome shreeram");
                    atm.atmm();
                }else {
                    System.out.println("invalid pass code or user id!");
                }
                break;
            default:
                System.out.println("invalid user id!");

        }
    }
}