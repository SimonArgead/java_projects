import java.util.*;
import java.util.stream.Collectors;

class Room {
    private int roomNumber;
    private String type;
    private String beds;
    private int pricePerNight;
    private boolean isBooked;

    public Room(int roomNumber, String type, String beds, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.beds = beds;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getType() {
        return type;
    }

    public String getBeds() {
        return beds;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}

public class HotelBookingSys {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Room> rooms = new ArrayList<>();
        int roomNumber = 1;

        // 10 rooms of each type
        for (int i = 0; i < 10; i++)
            rooms.add(new Room(roomNumber++, "1 person", "1 single bed", 400));

        for (int i = 0; i < 10; i++)
            rooms.add(new Room(roomNumber++, "2 person", "1 double bed", 800));

        for (int i = 0; i < 10; i++)
            rooms.add(new Room(roomNumber++, "3 person", "3 single beds or 1 double + 1 single", 1200));

        for (int i = 0; i < 10; i++)
            rooms.add(new Room(roomNumber++, "4 person", "2 double beds", 1600));

        while (true) {
            // Simulate clear screen
            System.out.println("\n\n\n\n\n=== Hotel Booking System ===\n");

            // Group rooms by type
            Map<String, List<Room>> grouped = rooms.stream()
                    .collect(Collectors.groupingBy(Room::getType));

            for (Map.Entry<String, List<Room>> entry : grouped.entrySet()) {
                String type = entry.getKey();
                List<Room> group = entry.getValue();

                long available = group.stream().filter(r -> !r.isBooked()).count();
                long booked = group.stream().filter(Room::isBooked).count();
                int price = group.get(0).getPricePerNight();
                int minNr = group.stream().mapToInt(Room::getRoomNumber).min().orElse(0);
                int maxNr = group.stream().mapToInt(Room::getRoomNumber).max().orElse(0);

                System.out.println(type + " (" + price + " kr/night) | Rooms: " +
                        minNr + "-" + maxNr + " | available: " + available + ", booked: " + booked);
            }

            System.out.println("\nType the room number you want to book (or type 0 to cancel): ");
            String input = scanner.nextLine();
            int selectNumber;
            try {
                selectNumber = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Press Enter to continue...");
                scanner.nextLine();
                continue;
            }

            if (selectNumber == 0) break;

            Room selectedRoom = rooms.stream()
                    .filter(r -> r.getRoomNumber() == selectNumber)
                    .findFirst()
                    .orElse(null);

            if (selectedRoom == null) {
                System.out.println("The room doesn't exist.");
            } else if (selectedRoom.isBooked()) {
                System.out.println("The room is already booked.");
            } else {
                System.out.print("How many days do you want to book? ");
                try {
                    int days = Integer.parseInt(scanner.nextLine());
                    if (days > 0) {
                        selectedRoom.setBooked(true);
                        int totalPrice = selectedRoom.getPricePerNight() * days;

                        System.out.println("\n=== Booking confirmation ===");
                        System.out.println("Room nr. " + selectedRoom.getRoomNumber() + " - " + selectedRoom.getType());
                        System.out.println("Beds: " + selectedRoom.getBeds());
                        System.out.println("Price per night: " + selectedRoom.getPricePerNight() + " kr");
                        System.out.println("Number of days: " + days);
                        System.out.println("Total price: " + totalPrice + " kr");
                    } else {
                        System.out.println("Invalid number of days.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number of days.");
                }
            }

            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }

        scanner.close();
    }
}
