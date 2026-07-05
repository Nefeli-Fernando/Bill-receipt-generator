import java.util.*;
class ICD122_Nefeli{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		
		//Item List and prices
		
		double b=250;
		double d=180;
		double s=150;
		double h=1200;
		double y=50;
		double f=120;
		double so=160;
	
		
        double a;
	    double i;
	    double c;
	    double o;
		double e;
		double j;
		double g;

		System.out.println("=================================================================================");
		  System.out.println(" ");
		System.out.println("__          __  _                            _          _ __  __            _     ");	
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | | ");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ ` _ \\ / _ \\ | __/ _ \\  | | |\\/| |/ _` | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || (_) | | | |  | | (_| | |  | |_");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___|  \\__\\___/  |_|_|  |_|\\__,_|_|   \\__|");
		  System.out.println(" ");
		System.out.println("=================================================================================");

			System.out.println(" ");
			System.out.println(" ");

		//Phone no and the Cust name

		System.out.print("Enter Your Phone Number - ");
		String Cust_no= input.nextLine();
			System.out.println(" ");
		System.out.print("Enter Customer Name - ");
		String Cust_name=input.nextLine();

			System.out.println(" ");
			System.out.println(" ");


		System.out.println("=================================================================================");
		
			System.out.println(" ");
	
		System.out.print("Basmathi Qty(Kg)    - ");
		int B_Qty=input.nextInt();
				
			System.out.println(" ");

		System.out.print("Dhal Qty(Kg)        - ");
		int D_Qty=input.nextInt();
			
			System.out.println(" ");		

		System.out.print("Sugar Qty(Kg)       - ");
		int S_Qty=input.nextInt();

			System.out.println(" ");
		
		System.out.print("Highland Qty(Kg)    - ");
		int H_Qty=input.nextInt();

			System.out.println(" ");
		
		System.out.print("Youghurt Qty(Kg)    - ");
		int Y_Qty=input.nextInt();
		
			System.out.println(" ");

		System.out.print("Flour Qty(Kg)       - ");
		int F_Qty=input.nextInt();
			
			System.out.println(" ");
		
		System.out.print("Soap Qty(Kg)        - ");
		int So_Qty=input.nextInt();

				    a=B_Qty*b;
				    i=D_Qty*d;
				    c=S_Qty*s;
				    o=H_Qty*h;
				    e=Y_Qty*y;
				    j=F_Qty*f;
				    g=So_Qty*so;

				   double tot = (a+i+c+o+e+j+g);
			       double dis = tot*10/100;
				   double price = tot-dis;	
		
			System.out.println(" ");
			
			System.out.println("+---------------------------------------------------------------+");
			System.out.println("|                 _   __  __          _____ _______             |");
			System.out.println("|                (_) |  \\/  |   /\\   |  __ \\__   __|            |");
			System.out.println("|                 _  | \\  / |  /  \\  | |__) | | |               |");
			System.out.println("|                | | | |\\/| | / /\\ \\ |  _  /  | |               |");
			System.out.println("|                | | | |  | |/ ____ \\| | \\ \\  | |               |");
			System.out.println("|                |_| |_|  |_/_/    \\_\\_|  \\_\\ |_|               |");
			System.out.println("|                     225,Galle Road,Panadura.                  |");
			System.out.println("|                                                               |");
			System.out.println("+---------------------------------------------------------------+");
			System.out.println("|                        # Tel    : "+Cust_no+"                  |");
			System.out.println("|                        # Name   : "+Cust_name+"                      |");
			System.out.println("+-------------------+-------------+--------------+--------------+");
			System.out.println("|                   |     Qty     |   unit price |     Price    |");
			System.out.println("+-------------------+-------------+--------------+--------------+");

			System.out.println("| # Basmathi        |     " +      B_Qty    +     "      |       " + b+  "  |     " + a +   "   |");
			System.out.println("|                   |             |              |              |");

			System.out.println("| # Dhal            |      " +      D_Qty    +     "      |       " + d+  "  |      " + i +   "   |");
			System.out.println("|                   |             |              |              |");

			System.out.println("| # Sugar           |      " +      S_Qty    +     "      |       " + s+  "  |      " + c +   "   |");
			System.out.println("|                   |             |              |              |");

			System.out.println("| # Highland        |      " +      H_Qty    +     "      |      " + h+  "  |     " + o +   "   |");
			System.out.println("|                   |             |              |              |");

			System.out.println("| # Yoghurt         |      " +      Y_Qty    +    "      |       "  + y+  "   |      " + e +   "   |");
			System.out.println("|                   |             |              |              |"); 

			System.out.println("| # flour           |      " +      F_Qty    +     "      |       " + f+  "  |      " + j +   "   |");
			System.out.println("|                   |             |              |              |");

			System.out.println("| # Soap            |      " +      So_Qty    +     "      |       " + so+  "  |      " + g +   "   |");
			System.out.println("|                   |             |              |              |");
			System.out.println("+-------------------+-------------+--------------+--------------+");
			
			System.out.println("|                                 | Total        |   "            +tot + "     |");
			System.out.println("|                                 +--------------+--------------+");
			System.out.println("|                                 | discount(10%)|   "            +dis + "      |");
			System.out.println("|                                 +--------------+--------------+");
			System.out.println("|                                 | Price        |   "            +price + "     |");
			System.out.println("|---------------------------------+--------------+--------------+");
			
			double Net= price;
			System.out.println(" ");
			System.out.print("Enter cash amount : ");
			double cash = input.nextDouble();
			
			int Change=(int)(cash-Net);
			
			System.out.println("+-----------------+-------------------+");
			System.out.println("|    Net Amount   |    "+  Net+"         |");
			System.out.println("+-----------------+-------------------+");
			System.out.println("|    Cash         |    "+cash+"        |");
			System.out.println("+-----------------+-------------------+");
			System.out.println("|    Change       |    "+Change+"           |");
			System.out.println("+-----------------+-------------------+"); 
			
			int amount=Change;
			System.out.println(" \n ");
			System.out.println("+-----------------+-------------+");
			System.out.println("|     Value       |     No      |");
			System.out.println("+-----------------+-------------+");
			
			//Rs.5000
			
			int AB=amount/5000;  //4843 is divided by 5000 and outputs 0
			
			System.out.println("|    Rs.5000      |    "+AB+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%5000; //The amount is divided by 5000 with remainder 4843
			int B=amount/2000; //4843 is divided by 2000 and outputs 2
			
			//Rs.2000
			
			System.out.println("|    Rs.2000      |    "+B+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%2000; //The amount is divided by 2000 with remainder 843
			int BC=amount/1000; //843 is divided by 1000 and output here will be 0
			
			//Rs.1000
			
			System.out.println("|    Rs.1000      |    "+BC+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%1000;
			int CD=amount/500;
			
			//Rs.500
			
			System.out.println("|    Rs.500       |    "+CD+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%500;
			int DE=amount/100;
			
			//Rs.100
			
			System.out.println("|    Rs.100       |    "+DE+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%100;
			int EF=amount/50;
			
			//Rs.50
			
			System.out.println("|    Rs.50        |    "+EF+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%50;
			int FG=amount/20;
			
			//Rs.20
			
			System.out.println("|    Rs.20        |    "+FG+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%20;
			int GH=amount/10;
			
			//Rs.10
			
			System.out.println("|    Rs.10        |    "+GH+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%10;
			int HI=amount/5;
			
			//Rs.5
			
			System.out.println("|    Rs.5         |    "+HI+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%5;
			int IJ=amount/2;
			
			//Rs.2
			
			System.out.println("|    Rs.2         |    "+IJ+"        |");
			System.out.println("|-----------------|-------------|");
			
			amount=amount%2;
			int JK=amount/1;
			
			//Rs.1
			
			System.out.println("|    Rs.1         |    "+JK+"        |");
			System.out.println("+-----------------+-------------+");
			
			int No=AB+B+BC+CD+DE+EF+FG;
			System.out.println("|   No of Notes   |    "+No+"        |");
			System.out.println("+-----------------+-------------+");
			
			int Coi=GH+HI+IJ+JK;
			System.out.println("|   No of Coins   |    "+Coi+"        |");
			System.out.println("+-----------------+-------------+");
			
			System.out.println(" ");
			System.out.println("----------------------------------------------");
			System.out.println("        THANK YOU FOR SHOPPING WITH US        ");
			System.out.println("----------------------------------------------");
	} 
}
	
