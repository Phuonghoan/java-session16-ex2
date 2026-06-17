import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getStatus() {
        LocalDateTime now = LocalDateTime.now();

        if (now.isBefore(startDate)) {
            return "Sắp tới";
        } else if (now.isAfter(endDate)) {
            return "Đã qua";
        } else {
            return "Đang diễn ra";
        }
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        return "Event{name='" + name + '\'' +
                ", startDate=" + startDate.format(formatter) +
                ", endDate=" + endDate.format(formatter) +
                ", status=" + getStatus() +
                '}';
    }
}

public class EventManagement {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Event> events = new ArrayList<>();
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {
        while (true) {
            System.out.print("Nhập tên sự kiện hoặc 'exit' để thoát: ");
            String name = scanner.nextLine();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (name.trim().isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            LocalDateTime startDate = inputDateTime("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm): ");
            LocalDateTime endDate = inputDateTime("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm): ");

            if (endDate.isBefore(startDate)) {
                System.out.println("Thời gian kết thúc không được trước thời gian bắt đầu.");
                continue;
            }

            Event event = new Event(name, startDate, endDate);
            events.add(event);
        }

        System.out.println();
        System.out.println("Danh sách sự kiện:");

        if (events.isEmpty()) {
            System.out.println("Chưa có sự kiện nào.");
        } else {
            for (Event event : events) {
                System.out.println(event);
            }
        }

        scanner.close();
    }

    public static LocalDateTime inputDateTime(String message) {
        while (true) {
            try {
                System.out.print(message);
                String input = scanner.nextLine();

                return LocalDateTime.parse(input, formatter);

            } catch (DateTimeParseException e) {
                System.out.println("Enter not valid date");
            }
        }
    }
}