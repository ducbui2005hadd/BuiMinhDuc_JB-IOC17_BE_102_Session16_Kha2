import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kha2 {

    static class Event {
        private String name;
        private LocalDateTime startDate;
        private LocalDateTime endDate;

        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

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
            return "Event{" +
                    "name='" + name + '\'' +
                    ", startDate=" + startDate.format(FORMATTER) +
                    ", endDate=" + endDate.format(FORMATTER) +
                    ", status='" + getStatus() + '\'' +
                    '}';
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Event> events = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        while (true) {
            System.out.println("Nhập tên sự kiện (hoặc 'exit' để thoát): ");
            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("exit")) {
                break;
            }

            if (name.isEmpty()) {
                System.out.println("Can not enter empty string");
                continue;
            }

            LocalDateTime startDate = null;
            while (startDate == null) {
                System.out.println("Nhập thời gian bắt đầu (dd/MM/yyyy HH:mm): ");
                String startStr = scanner.nextLine();
                try {
                    startDate = LocalDateTime.parse(startStr, formatter);
                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date. Vui lòng nhập đúng định dạng dd/MM/yyyy HH:mm");
                }
            }

            LocalDateTime endDate = null;
            while (endDate == null) {
                System.out.println("Nhập thời gian kết thúc (dd/MM/yyyy HH:mm): ");
                String endStr = scanner.nextLine();
                try {
                    endDate = LocalDateTime.parse(endStr, formatter);
                    // Kiem tra logic: ngay ket thuc phai sau ngay bat dau
                    if (endDate.isBefore(startDate)) {
                        System.out.println("Thời gian kết thúc phải sau thời gian bắt đầu.");
                        endDate = null;
                    }
                } catch (DateTimeParseException e) {
                    System.out.println("Enter not valid date. Vui lòng nhập đúng định dạng dd/MM/yyyy HH:mm");
                }
            }

            Event newEvent = new Event(name, startDate, endDate);
            events.add(newEvent);
            System.out.println("Đã thêm sự kiện thành công!\n");
        }

        System.out.println("\nDanh sách sự kiện:");
        if (events.isEmpty()) {
            System.out.println("Không có sự kiện nào.");
        } else {
            for (Event event : events) {
                System.out.println(event);
            }
        }

        scanner.close();
    }
}