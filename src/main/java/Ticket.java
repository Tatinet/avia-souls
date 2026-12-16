import java.util.Objects;

public class Ticket implements Comparable<Ticket> {
    private final String from; // аэропорт вылета
    private final String to; // аэропорт прилёта
    private final int price; // цена
    private final int timeFrom; // время вылета по Москве
    private final int timeTo; // время прилёта по Москве

    public Ticket(String from, String to, int price, int timeFrom, int timeTo) {
        this.from = from;
        this.to = to;
        this.price = price;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public int getTimeFrom() {
        return timeFrom;
    }

    public int getTimeTo() {
        return timeTo;
    }

    @Override
    public int compareTo(Ticket other) {
        return Integer.compare(price, other.price);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Ticket ticket = (Ticket) o;
        return price == ticket.price
                && timeFrom == ticket.timeFrom
                && timeTo == ticket.timeTo
                && Objects.equals(from, ticket.from)
                && Objects.equals(to, ticket.to);
    }

    @Override
    public int hashCode() {
        return Objects.hash(from, to, price, timeFrom, timeTo);
    }
}
