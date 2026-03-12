import java.util.*;

class Flight {
    String flightNo;
    String destination;
    String time;
    String status;

    Flight(String f,String d,String t,String s){
        flightNo=f;
        destination=d;
        time=t;
        status=s;
    }
}

public class AirportDSA {

    static Scanner sc=new Scanner(System.in);

    static List<Flight> todayFlights=new ArrayList<>();

    static void loadFlights(){
        todayFlights.add(new Flight("AI245","Delhi","10:30","On Time"));
        todayFlights.add(new Flight("6E302","Mumbai","11:10","Last Call"));
        todayFlights.add(new Flight("SG455","Bangalore","12:00","On Time"));
        todayFlights.add(new Flight("UK778","Chennai","13:20","Delayed"));
    }

    static void showStores(){
        Scanner sc=new Scanner(System.in);

        Map<Integer,String> shopping=new LinkedHashMap<>();
        shopping.put(1,"Fashion Hub");
        shopping.put(2,"Tech World");
        shopping.put(3,"Book Planet");
        shopping.put(4,"Travel Essentials");
        shopping.put(5,"Luxury Perfumes");
        shopping.put(6,"Toy Galaxy");
        shopping.put(7,"Handloom India");
        shopping.put(8,"Sports Zone");
        shopping.put(9,"Gift World");
        shopping.put(10,"Electronics Zone");

        Map<Integer,String> food=new LinkedHashMap<>();
        food.put(1,"Spice Kitchen");
        food.put(2,"Global Bites");
        food.put(3,"Coffee Corner");
        food.put(4,"Hyderabad Biryani House");
        food.put(5,"South Indian Express");
        food.put(6,"Pizza Spot");
        food.put(7,"Juice & Smoothie Bar");
        food.put(8,"Ice Cream World");
        food.put(9,"Snack Station");
        food.put(10,"Bakery Delight");

        System.out.println("\n--- Airport Stores ---");
        System.out.println("1. Shopping Stores");
        System.out.println("2. Food Stores");
        System.out.println("3. Search Store By Name");

        int type=sc.nextInt();

        if(type==1){
            System.out.println("\nShopping Stores Available:");
            for(int k:shopping.keySet()){
                System.out.println(k+". "+shopping.get(k));
            }

            System.out.println("Select store:");
            int s=sc.nextInt();

            switch(s){
                case 1:
                    System.out.println("Fashion Hub - Terminal 1 Gate 12");
                    System.out.println("Items: T-Shirts, Jackets, Hoodies, Jeans, Caps, Shoes, Sunglasses, Watches, Belts, Handbags, Travel Bags, Scarves, Socks, Accessories, Perfumes");
                    break;
                case 2:
                    System.out.println("Tech World - Gate 8");
                    System.out.println("Items: Headphones, Chargers, Powerbanks, Smart Watches, Tablets, Keyboards, Mouse, Gaming Gear, USB Drives, Phone Cases, Adapters, Cameras, Speakers, VR Gear, Drones");
                    break;
                case 3:
                    System.out.println("Book Planet - Lounge A");
                    System.out.println("Items: Novels, Comics, Travel Guides, Magazines, Kids Books, Stationery, Diaries, Pens, Maps, Educational Books, Language Guides, Puzzles, Sudoku Books, Journals, Notebooks");
                    break;
                case 4:
                    System.out.println("Travel Essentials - Near Security Check");
                    System.out.println("Items: Neck Pillows, Travel Bags, Luggage Locks, Passport Covers, Travel Adapters, Eye Masks, Sanitizers, Wet Wipes, Power Banks, Travel Blankets, Ear Plugs, Organizers, Mini First Aid Kits, Umbrellas, Travel Bottles");
                    break;
                case 5:
                    System.out.println("Luxury Perfumes - Gate 5");
                    System.out.println("Items: Designer Perfumes, Body Sprays, Gift Sets, Aftershaves, Skincare Kits, Travel Size Perfumes, Deodorants, Fragrance Oils, Cosmetics, Makeup Kits, Lipsticks, Foundations, Creams, Lotions, Gift Boxes");
                    break;
                default:
                    System.out.println("Store details coming soon.");
            }
        }

        else if(type==2){
            System.out.println("\nFood Stores Available:");
            for(int k:food.keySet()){
                System.out.println(k+". "+food.get(k));
            }

            System.out.println("Select food store:");
            int f=sc.nextInt();

            switch(f){
                case 1:
                    System.out.println("Spice Kitchen - Food Court Level 1");
                    System.out.println("Menu: Biryani, Fried Rice, Noodles, Paneer Curry, Butter Chicken, Naan, Paratha, Samosa, Chaat, Idli, Dosa, Vada, Lassi, Gulab Jamun, Ice Cream");
                    break;
                case 2:
                    System.out.println("Global Bites - Gate 5");
                    System.out.println("Menu: Pizza, Burgers, Pasta, Sandwiches, Tacos, Nachos, Fries, Hot Dogs, Wraps, Salads, Pancakes, Donuts, Milkshakes, Smoothies, Brownies");
                    break;
                case 3:
                    System.out.println("Coffee Corner - Gate 2");
                    System.out.println("Menu: Espresso, Cappuccino, Latte, Mocha, Cold Coffee, Green Tea, Black Tea, Muffins, Croissants, Cookies, Brownies, Bagels, Sandwiches, Protein Bars, Juice");
                    break;
                case 4:
                    System.out.println("Hyderabad Biryani House - Food Court");
                    System.out.println("Menu: Chicken Biryani, Mutton Biryani, Veg Biryani, Paneer Biryani, Chicken 65, Kebabs, Haleem, Butter Chicken, Naan, Raita, Double Ka Meetha, Falooda, Lassi, Soft Drinks, Ice Cream");
                    break;
                default:
                    System.out.println("More menu details available at the counter.");
            }
        }

        else if(type==3){
            sc.nextLine();
            System.out.println("Enter store name to search:");
            String name=sc.nextLine().toLowerCase();

            for(String s:shopping.values()){
                if(s.toLowerCase().contains(name)){
                    System.out.println("Found shopping store: "+s);
                }
            }

            for(String s:food.values()){
                if(s.toLowerCase().contains(name)){
                    System.out.println("Found food store: "+s);
                }
            }
        }
    }

    static void washrooms(){
        System.out.println("\nWashroom Locations:");
        System.out.println("1. Near Gate 1");
        System.out.println("2. Near Gate 7");
        System.out.println("3. Near Food Court");
        System.out.println("4. Arrival Hall");
        System.out.println("Facilities: Disabled Access, Baby Care Room, Sanitizers, Drinking Water");
    }

    static void airportTransport(){
        System.out.println("\nAirport Transport Services:");
        System.out.println("Buggy Service");
        System.out.println("Shuttle Bus Between Terminals");
        System.out.println("Taxi Booking Counter");
        System.out.println("Metro Connectivity");
        System.out.println("Car Rental Services");
    }

    static void showFlights(){
        System.out.println("\nToday's Departures from Hyderabad:");
        for(int i=0;i<todayFlights.size();i++){
            Flight f=todayFlights.get(i);
            System.out.println((i+1)+". "+f.flightNo+" -> "+f.destination+" | "+f.time+" | "+f.status);
        }
    }

    static void arrivals(){
        System.out.println("\nToday's Arrivals:");
        System.out.println("AI120 - Delhi - 09:40 - Arrived");
        System.out.println("6E210 - Mumbai - 10:20 - On Time");
        System.out.println("SG331 - Bangalore - 11:00 - Delayed");
        System.out.println("UK550 - Chennai - 11:30 - Arrived");
    }

    static void boardingProcess(){
        showFlights();

        System.out.println("Select flight for boarding process:");
        int f=sc.nextInt();

        Flight fl=todayFlights.get(f-1);

        System.out.println("\nBoarding Steps for Flight "+fl.flightNo);
        System.out.println("1. Reach Airport 2 hours before departure");
        System.out.println("2. Enter Terminal and verify ticket + ID");
        System.out.println("3. Check-in baggage at airline counter");
        System.out.println("4. Receive boarding pass");
        System.out.println("5. Security Check");
        System.out.println("6. Immigration (for international)");
        System.out.println("7. Wait at boarding gate");
        System.out.println("8. Listen for boarding announcement");
        System.out.println("9. Scan boarding pass");
        System.out.println("10. Enter aircraft and find seat");
    }

    static void seatSelection(int seats){

        char[][] plane=new char[5][4];

        for(int i=0;i<5;i++)
            for(int j=0;j<4;j++)
                plane[i][j]='O';

        for(int k=0;k<seats;k++){
            System.out.println("Select row (1-5):");
            int r=sc.nextInt();
            System.out.println("Select column (1-4):");
            int c=sc.nextInt();

            if(plane[r-1][c-1]=='O'){
                plane[r-1][c-1]='X';
                System.out.println("Seat Booked");
            }
            else{
                System.out.println("Seat Taken Choose Another");
                k--;
            }
        }

        System.out.println("\nSeat Map (X=Booked):");
        for(int i=0;i<5;i++){
            for(int j=0;j<4;j++)
                System.out.print(plane[i][j]+" ");
            System.out.println();
        }
    }

    static void flightBooking(){

        System.out.println("Enter Passenger Name:");
        String name=sc.next();

        System.out.println("Age:");
        int age=sc.nextInt();

        System.out.println("Number of Passengers:");
        int p=sc.nextInt();

        System.out.println("Destination:");
        String dest=sc.next();

        System.out.println("Enter Travel Day:");
        int day=sc.nextInt();

        System.out.println("Enter Travel Month:");
        int month=sc.nextInt();

        System.out.println("Flights Available:");
        System.out.println("1. AI245 - 10:30");
        System.out.println("2. 6E302 - 11:10");
        System.out.println("3. SG455 - 12:00");

        int f=sc.nextInt();

        int price=5000;

        if(day<=2)
            price=9000;
        else if(day<=5)
            price=7000;

        System.out.println("Ticket Price per passenger: "+price);
        System.out.println("Total: "+(price*p));

        System.out.println("Seat Selection:");
        seatSelection(p);

        System.out.println("Booking Confirmed for "+name+" to "+dest);
    }

    public static void main(String[] args) {

        loadFlights();

        while(true){

            System.out.println("\n--- HYDERABAD AIRPORT SYSTEM ---");
            System.out.println("1. Airport Stores");
            System.out.println("2. Washrooms");
            System.out.println("3. Airport Transport");
            System.out.println("4. Flight Booking");
            System.out.println("5. Boarding Process");
            System.out.println("6. Departures");
            System.out.println("7. Arrivals");
            System.out.println("8. Exit");

            int ch=sc.nextInt();

            switch(ch){
                case 1: showStores(); break;
                case 2: washrooms(); break;
                case 3: airportTransport(); break;
                case 4: flightBooking(); break;
                case 5: boardingProcess(); break;
                case 6: showFlights(); break;
                case 7: arrivals(); break;
                case 8: System.exit(0);
                default: System.out.println("Invalid Choice");
            }
        }
    }
}

