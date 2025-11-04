import java.util.*;

class Login 
{
    private String mobileNumber;
    private String aadharNumber;
    private String drivingLicense;

    void setMobile(String mobileNumber) 
    {
        this.mobileNumber = mobileNumber;    
    }

    String getMobileNumber() 
    {
        return mobileNumber;
    }

    void setAadhar(String aadharNumber)
    {
        this.aadharNumber = aadharNumber;    
    }

    String getAadharNumber()
    {
        return aadharNumber;
    }

    void setLicense(String drivingLicense)
    {
        this.drivingLicense = drivingLicense;    
    }

    String getLicense()
    {
        return drivingLicense;
    }
}
interface Bill
{
	public abstract double Bill(int n, int m);	
}
interface Vehicle
{
	Scanner sc=new Scanner(System.in);
	static final String def = "\u001b[0;1m";
    static final String blink = "\u001b[5m";
    static final String red =  "\u001b[31;1m";
    static final String green = "\u001b[32;1m";
    static final String yellow = "\u001b[33;1m";
    static final String blue = "\u001b[34;1m";
    static final String purpe = "\u001b[35;1m";
    static final String skblue = "\u001b[36;1m";
    static final String bgred =  "\u001b[101;1m";
    static final String bggreen = "\u001b[102;1m";
    static final String bgyellow = "\u001b[103;1m";
    static final String bgblue = "\u001b[104;1m";
    static final String bgpurpe = "\u001b[105;1m";
    static final String bgskblue = "\u001b[106;1m";
	static int selectbike()
	{
		boolean bike=false;
		while(!bike)
		{
			System.out.println();
			System.out.println(purpe+blink+"        ******  select your prefered bike from the below list  ******"+def);
			System.out.println("Enter Preferred model no metioned below");
			System.out.println();
			System.out.println(skblue+"1) TVS IQUBE \n   -> Max Range - 75km(on full charge) \n   -> Top Speed - 78km/h \n   -> Price for 1-hour = 100"+def);
			System.out.println();
			System.out.println(skblue+"2) OLA S1 pro Gen 2  \n   -> Max Range - 195km(on full charge in Eco mode) \n   -> Top Speed - 120km/h \n   -> Price for 1-hour = 150"+def);
			System.out.println();
			System.out.println(skblue+"3) OLA S1 pro \n   -> Max Range - 180km(on full charge in Eco mode & 140 in normal mode) \n   -> Top Speed - 120km/h \n   -> Price for 1-hour = 150"+def);
			System.out.println();
			System.out.println(skblue+"4) Ather 450X \n   -> Max Range - 111km(on full charge) \n   -> Top Speed - 90km/h \n   -> Price for 1-hour = 120"+def);
			System.out.println();
			System.out.print("Enter your Input : ");
			int n=sc.nextInt();
			System.out.println();
			if(n==1)
			{
				
				bike=true;
				return 1;
			}
			else if(n==2)
			{
				bike=true;
				return 2;
			}
			else if(n==3)
			{
				bike=true;
				return 3;
			}
			else if(n==4)
			{
				bike=true;
				return 4;
			}
			else
			{
				System.out.println();
				System.out.println(red+"Enter a valid model Number"+def);
				System.out.println();	
			}

		}
		return 0;	
	}
	static int selectcar()
	{
		boolean car=false;
		while(!car)
		{
			System.out.println();
			System.out.println(purpe+"      ******  select your prefered car from the below list  ******"+def);
			System.out.println();
			System.out.println(skblue+"1) Model: 2024 TATA Tiago EV"+def);
			System.out.println(skblue+"   -> Horsepower: 45 kW"+def); 
			System.out.println(skblue+"   -> Engine: Electric"+def); 
			System.out.println(skblue+"   -> Curb weight: 1,084 kg"+def);			
			System.out.println(skblue+"   -> Range: 250 km battery-only"+def);
			System.out.println(skblue+"   -> Transmission: 1-speed automatic"+def);
			System.out.println(skblue+"   -> Top Speed - 110km/h"+def); 
			System.out.println(skblue+"   -> Price for 1-hour = 250"+def);
			System.out.println();
			System.out.println(skblue+"2) Model: 2024 TATA Punch EV Standard"+def);
			System.out.println(skblue+"   -> Horsepower: 82 hp"+def); 
			System.out.println(skblue+"   -> Engine: Electric(25Kwh)"+def); 
			System.out.println(skblue+"   -> Curb weight: 1,084 kg"+def);			
			System.out.println(skblue+"   -> Range: 315 km battery-only"+def);
			System.out.println(skblue+"   -> Transmission: 1-speed automatic"+def);
			System.out.println(skblue+"   -> Top Speed - 130km/h"+def); 
			System.out.println(skblue+"   -> Price for 1-hour = 300"+def);
			System.out.println();
			int n=sc.nextInt();
			if(n==1)
			{
				
				car=true;
				return 1;
			}
			else if(n==2)
			{
				car=true;
				return 2;
			}
			else
			{
				System.out.println();
				System.out.println(red+"Enter a valid model Number"+def);
				System.out.println();
			}
		}
		return 0;
	}
}
class User extends Login implements Vehicle,Bill
{
    static Scanner sc = new Scanner(System.in);
	static final String def = "\u001b[0;1m";
    static final String blink = "\u001b[5m";
    static final String red =  "\u001b[31;1m";
    static final String green = "\u001b[32;1m";
    static final String yellow = "\u001b[33;1m";
    static final String blue = "\u001b[34;1m";
    static final String purpe = "\u001b[35;1m";
    static final String skblue = "\u001b[36;1m";
    static final String bgred =  "\u001b[101;1m";
    static final String bggreen = "\u001b[102;1m";
    static final String bgyellow = "\u001b[103;1m";
    static final String bgblue = "\u001b[104;1m";
    static final String bgpurpe = "\u001b[105;1m";
    static final String bgskblue = "\u001b[106;1m";
	static int billhours=0;
	double discount(int n,int price,int hours)
	{
		double amount=0;
		if(n==1)
		{
		if(hours>=5)
		{
			amount=((price*hours)/100)*30;
			return amount;
		}
		else
		{
			return 0;	
		}
		}
		else if(n==2)
		{
			if(hours>=3)
			{
			amount=((price*hours)/100)*40;
			return amount;
			}
			else
			{
			return 0;	
			}	
		}
		return 0;		
	}
	public double Bill(int n, int m)
	{	
		int price=0;
		if(n==1)
		{
			int hours;
			switch(m)
			{
				case 1: System.out.println(purpe+"To get 30% discount no of rental hours should be gerater or equals to 5"+def);
					System.out.println();
					System.out.print("Enter number of hours: ");
					price=100;
					hours=sc.nextInt();
					billhours=hours;
					if(hours>=5)
					{
					System.out.println();
					System.out.println(green+"     ********  30% discount applied successfully  ********"+def);
					}
					return (price*hours)-(discount(n,price,hours));
				case 2: System.out.println(purpe+"To get 30% discount no of rental hours should be gerater or equals to 5"+def);
					System.out.println();
					System.out.print("Enter number of hours: ");
					price=150;
					hours=sc.nextInt();
					billhours=hours;
					if(hours>=5)
					{
					System.out.println();
					System.out.println(green+"     ********  30% discount applied successfully  ********"+def);
					}
					return (price*hours)-(discount(n,price,hours));
				case 3: System.out.println(purpe+"To get 30% discount no of rental hours should be gerater or equals to 5"+def);
					System.out.println();
					System.out.print("Enter number of hours: ");
					price=150;
					hours=sc.nextInt();
					billhours=hours;
					if(hours>=5)
					{
					System.out.println();
					System.out.println(green+"     ********  30% discount applied successfully  ********"+def);
					}
					return (price*hours)-(discount(n,price,hours));
				case 4: System.out.println(purpe+"To get 30% discount no of rental hours should be gerater or equals to 5"+def);
					System.out.println();
					System.out.print("Enter number of hours: ");
					price=120;
					hours=sc.nextInt();
					billhours=hours;
					if(hours>=5)
					{
					System.out.println();
					System.out.println(green+"     ********  30% discount applied successfully  ********"+def);
					}
					return (price*hours)-(discount(n,price,hours));
			}
		}
		else if(n==2)
		{
			int hours;
			switch(m)
			{
				case 1: System.out.println(purpe+"To get 40% discount no of rental hours should be gerater or equals to 3"+def);
					System.out.println();
					System.out.print("Enter number of hours: ");
					price=250;
					hours=sc.nextInt();
					billhours=hours;
					if(hours>=3)
					{
						System.out.println();
						System.out.println(green+"     ********  40% discount applied successfully  ********"+def);
					}
					return (price*hours)-(discount(n,price,hours));
				case 2: System.out.println(purpe+"To get 40% discount no of rental hours should be gerater or equals to 3"+def);
					System.out.println();
					System.out.print("Enter number of hours: ");
					price=300;
					hours=sc.nextInt();
					billhours=hours;
					if(hours>=3)
					{
						System.out.println();
						System.out.println(green+"     ********  40% discount applied successfully  ********"+def);
					}
					return (price*hours)-(discount(n,price,hours));
			}
		}
		return 0.00;
	}
	static int selectlocation(int a)
	{
		boolean location=false;
		while(!location)
		{
			System.out.println();
		System.out.println(blue+"           *****   Select prefered location   *****"+def);
		System.out.println();
		System.out.println("We are available at below metro stations");
		System.out.println(skblue+" 1. Ameerpet \n 2. parade grounds \n 3. RTC X Roads \n 4. MGBS \n 5. Raidurg \n 6. Madhapur \n 7. Durgam cheruvu"+def);
		System.out.println();
		System.out.print("Enter your Input : ");
		int n=sc.nextInt();
		int billno=0;
		switch(n)
		{
			case 1: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			case 2: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			case 3: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			case 4: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			case 5: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			case 6: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			case 7: 
				if(a==1)
				{
					billno=Vehicle.selectbike();
					location=true;
					return billno;
				}
				else if(a==2)
				{
					billno=Vehicle.selectcar();
					location=true;
					return billno;
				}
				break;
			default:
				System.out.println("Enter valid Input");
				
		}
		}
		return -1;
	}

    boolean verifyMobileNumber(String number) 
    {
        if (number.length() == 10) 
	{
            for (int i = 0; i < 10; i++)
	    {
                char ch = number.charAt(i);
                if (ch < '0' || ch > '9')
		{
                    return false;
                }
            }
            return true;
        } 
	else 
	{
            return false;
        }
    }
    boolean verifyaadharNumber(String number) {
        if (number.length() == 12) 
	{
            for (int i = 0; i < 12; i++)
	    {
                char ch = number.charAt(i);
                if (ch < '0' || ch > '9') 
		{
                    return false;
                }
            }
            return true;
        } 
	else 
	{
            return false;
        }
    }
	boolean verifylicenseNumber(String number) {
        if (number.length() == 16) 
	{
            for (int i = 0; i < 16; i++)
	    {
                char ch = number.charAt(i);
                if ((ch >= 32 && ch <= 47)||(ch >= 58 && ch <= 64)||(ch >=91  && ch <= 96)||(ch >= 123 && ch <= 126)) 
		{
                    return false;
                }
            }
            return true;
        } 
	else 
	{
            return false;
        }
    }
	static String vehicleModel(int n,int m)
	{
		if(n==1)
		{
			switch(m)
			{
				case 1: return "TVS IQUBE";
				case 2: return "OLA S1 pro Gen 2";
				case 3: return "OLA S1 pro";
				case 4: return "Ather 450X";
			}
		}
		else if(n==2)
		{
			switch(m)
			{
				case 1: return "TATA Tiago";
				case 2: return "TATA Punch";
			}
		}
		return "";
	}
    int Payment(double price)
    {
        int walletChoice,f=0;
			boolean paymentSuccessful = false;
			while (!paymentSuccessful) 
			{
				int c=0;
				System.out.println(purpe+"*************** Choose Your Payment Option ***************"+def);
				System.out.println("1. Paytm");
				System.out.println("2. Gpay");
				System.out.println("3. PhonePe");
				System.out.println("4. Exit Payment");
				System.out.println();
				System.out.print("Enter your choice : ");

				walletChoice = sc.nextInt();
				String walletName = "";

				switch (walletChoice) {
					case 1: walletName = "Paytm"; 
						break;
					case 2: walletName = "Gpay"; 
						break;
					case 3: walletName = "PhonePe"; 
						break;
					case 4:
						System.out.println();
						System.out.println(red+"Payment process exited. Thank you"+def);
						System.out.println();
						c++;
						f++;
						paymentSuccessful = true;
						break; 
					default:
						System.out.println(red+"Invalid choice. Please select a valid wallet option."+def);
						System.out.println();
						continue; 
				}
				if(c==0)
				{
				boolean mobileNumberValid1= false;
      			 	while (!mobileNumberValid1)
				{
                		System.out.print("Please enter your " + walletName + " wallet number: ");
				String walletNumber = sc.next();
				if (verifyMobileNumber(walletNumber))
				{
					mobileNumberValid1 = true;
					System.out.print("Please enter your " + walletName + " Pin number: ");
					int pin=sc.nextInt();
					System.out.println();
					System.out.println(green+"You are about to pay an amount of " + price + " using " + walletName+def);
					System.out.println();
					System.out.println(yellow+"Press 1 to confirm payment\nPress 2 to cancel"+def);
					System.out.print("Enter your choice : ");
					int proceed = sc.nextInt();
					if (proceed == 1) 
					{
					    System.out.print("confirm your pin: ");
						boolean confirmpin=true;
						while(confirmpin)
						{
						int spin=sc.nextInt();
						System.out.println();
						if(spin==pin)
						{
							System.out.print(green+"Processing your payment"+def);
							for (int i = 0; i < 3; i++) 
							{
								System.out.print(green+"."+def);
								try 
								{ 
									Thread.sleep(500);
								} 
								catch (InterruptedException e)
								{ 
								}
							}
							System.out.println();
							System.out.println(green+"Payment Successful! Thank you for using " + walletName+def);
							System.out.println();
							paymentSuccessful = false;
							confirmpin=false;
						}
						else
						{
							System.out.println();
							System.out.println(red+"Invalid pin try again"+def);
						}
						}
					} 
					else 
					{
						f++;
						System.out.println(red+"Payment Cancelled."+def);
						
					}
				} 
				else 
				{
					System.out.println();
					System.out.println(red+"Invalid " + walletName + " wallet number. Please try again."+def);
				}
				}

				if (!paymentSuccessful) 
				{
					//selection = true;
					break; 
				} 
				else 
				{
					System.out.println(red+"Payment Failed. Please try again."+def);
					System.out.println();
				}
				}	
			}
        return f;
    }
    int Key()
    {
        int key = 1001 + (int)(Math.random() * 899999);
        return key;
    }
    public static void main(String[] args) 
    {
	
        System.out.println(green + "          ********************  Welcome to EV AT METRO  ********************          " +def);
		System.out.println();
        User obj = new User();
        boolean mobileNumberValid = false;

        while (!mobileNumberValid)
	{
            System.out.print("Enter your mobile number : ");
            String mNumber = sc.next();
            
            if (obj.verifyMobileNumber(mNumber)) 
	    {
                obj.setMobile(mNumber);
                mobileNumberValid = true;
            } 
	    else 
	    {
				System.out.println();
                System.out.println(red+"Please Enter a valid mobile number."+def);
				System.out.println();
            }
        }
	boolean rotp=false;
	while(!rotp)
	{
		System.out.print("Enter Generated OTP: ");
		int randomotp = 1001 + (int)(Math.random() * 8999);
		System.out.println(randomotp);
		int eotp=sc.nextInt();
		if(eotp==randomotp)
		{
			System.out.println();
			System.out.println(green+"          ******  mobile number verified successfully  ******"+def);
			System.out.println();
			rotp=true;
		}
		else
		{
			System.out.println(red+"Entered Invalid OTP. Please Enter new OTP sent"+def);
		}
	}
	boolean aadhar=false;
	while(!aadhar)
	{
		System.out.print("Enter your Aadhar Number : ");
		String aadharnumber=sc.next();
		if(obj.verifyaadharNumber(aadharnumber))
		{
			obj.setAadhar(aadharnumber);
			System.out.println();
			System.out.println(green+"          ******  Thank you for providing Aadhar Number  ******"+def);
			System.out.println();
			aadhar=true;
		}
		else
		{
			System.out.println();
			System.out.println(red+"Enter a valid Aadhar Number"+def);
			System.out.println();
		}
	}
	boolean license=false;
	while(!license)
	{
		System.out.print("Enter your Driving License Number (16 characters) : ");
		String licensenumber=sc.next();
		if(obj.verifylicenseNumber(licensenumber))
		{
			obj.setLicense(licensenumber);
			System.out.println();
			System.out.println(green+"          ******  Thank you for providing Driving License  ******"+def);
			System.out.println();
			license=true;
		}
		else
		{
			System.out.println();
			System.out.println(red+"Please Enter a valid Driving License Number"+def);
			System.out.println();
		}
	
	}
	boolean selection=false;
	int In=0;
	while(!selection)
	{
		if(In==0)
		{
			System.out.println(yellow+"Enter 1.Bike 2.Car"+def);
			In++;
		}
		else
		{
			System.out.println(yellow+"Enter 1.Bike 2.Car 3.Exit"+def);
		}
		System.out.println();
		System.out.print("Enter your choice : ");
		int n=sc.nextInt();
		double price=0;
		if(n==1)
		{
			int modelnumber=selectlocation(n);
			price=obj.Bill(n,modelnumber);
			System.out.println();
			System.out.println(green+"------------------------------------------------------"+def);
			System.out.println(green+"*                                                    *"+def);
			System.out.println(green+"* Vehicle Name             : "+vehicleModel(n,modelnumber)+"               *"+def);
			System.out.println(green+"* Amount to be Pay         : "+price+"                   *"+def);
			System.out.println(green+"* Number of hours          : "+billhours+"                       *"+def);
			System.out.println(green+"*                                                    *"+def);
			System.out.println(green+"------------------------------------------------------"+def);
			System.out.println();
            int f=obj.Payment(price);
			
			if(f==0)
			{
			System.out.println(yellow+"          <<<<<<<<<<  Instructions  >>>>>>>>>>"+def);
			System.out.println();
			System.out.println(yellow+"1.Use below code to unclock the bike."+def);
			System.out.println();
			System.out.println(green+"<<<<<<<<<<  "+obj.Key()+"  >>>>>>>>>>"+def);
			System.out.println();
			System.out.println(yellow+"2.You can drop your vehicle at any metro station where we are available"+def);
			System.out.println(yellow+"3.If you not returned vehicle we will be take a legal action"+def);
			System.out.println();
			}
			//selection=true;
		}
		else if(n==2)
		{
			int modelnumber=selectlocation(n);
			price=obj.Bill(n,modelnumber);
			System.out.println();
			System.out.println(green+"------------------------------------------------------"+def);
			System.out.println(green+"*                                                    *"+def);
			System.out.println(green+"* Vehicle Name             : "+vehicleModel(n,modelnumber)+"               *"+def);
			System.out.println(green+"* Amount to be Pay         : "+price+"                   *"+def);
			System.out.println(green+"* Number of hours          : "+billhours+"                       *"+def);
			System.out.println(green+"*                                                    *"+def);
			System.out.println(green+"------------------------------------------------------"+def);
			System.out.println();
			int f=obj.Payment(price);
			if(f==0)
			{
				System.out.println(yellow+"          <<<<<<<<<<  Instructions  >>>>>>>>>>"+def);
				System.out.println();
				System.out.println(yellow+"1.Use below code to unclock the car."+def);
				System.out.println();
				System.out.println(green+"<<<<<<<<<<  "+obj.Key()+"  >>>>>>>>>>"+def);
				System.out.println();
				System.out.println(yellow+"2.You can drop your vehicle at any metro station whee we are available"+def);
				System.out.println(yellow+"3.If you not returned vehicle we will be take a legal action"+def);
				System.out.println();
			}
			//selection=true;
		}
		else if(n==3)
		{
			System.out.println();
			System.out.println(green+"**********  THANK YOU VISIT AGAIN  **********"+def);
			selection=true;
		}
		else
		{
			System.out.println(red+"please enter valid input"+def);
		}
		if(n!=3)
		{
		System.out.println("1.Continue 2.Exit");
		System.out.print("Enter your choice : "); 
		int m=sc.nextInt();
		if(m==2)
		{
			System.out.println();
			System.out.println(green+"**********  THANK YOU VISIT AGAIN  **********"+def);
			selection=true;
		}
		}
	}
    }
}