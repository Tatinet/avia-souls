import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AviaSoulsTest {
    @Test
    void shouldCompareTicketsByPrice() {
        Ticket cheap = new Ticket("Moscow", "London", 10_000, 10, 13);
        Ticket expensive = new Ticket("Moscow", "London", 15_000, 10, 14);
        Ticket samePrice = new Ticket("Moscow", "Paris", 10_000, 11, 15);

        assertTrue(cheap.compareTo(expensive) < 0);
        assertTrue(expensive.compareTo(cheap) > 0);
        assertEquals(0, cheap.compareTo(samePrice));
    }

    @Test
    void shouldSearchTicketsAndSortThemByPrice() {
        AviaSouls manager = new AviaSouls();

        Ticket expensive = new Ticket("Moscow", "London", 15_000, 10, 14);
        Ticket cheap = new Ticket("Moscow", "London", 10_000, 10, 13);
        Ticket anotherRoute = new Ticket("Moscow", "Paris", 12_000, 10, 12);

        manager.add(expensive);
        manager.add(cheap);
        manager.add(anotherRoute);

        Ticket[] expected = {cheap, expensive};
        Ticket[] actual = manager.search("Moscow", "London");

        assertArrayEquals(expected, actual);
    }

    @Test
    void shouldCompareTicketsByFlightDuration() {
        Ticket shortFlight = new Ticket("Moscow", "London", 20_000, 10, 13);
        Ticket longFlight = new Ticket("Moscow", "London", 10_000, 10, 16);

        TicketTimeComparator comparator = new TicketTimeComparator();

        assertTrue(comparator.compare(shortFlight, longFlight) < 0);
        assertTrue(comparator.compare(longFlight, shortFlight) > 0);
        assertEquals(0, comparator.compare(shortFlight, shortFlight));
    }

    @Test
    void shouldSearchAndSortTicketsUsingProvidedComparator() {
        AviaSouls manager = new AviaSouls();

        Ticket longFlight = new Ticket("Moscow", "London", 10_000, 10, 16);
        Ticket shortFlight = new Ticket("Moscow", "London", 20_000, 10, 13);
        Ticket anotherRoute = new Ticket("Moscow", "Paris", 5_000, 10, 11);

        manager.add(longFlight);
        manager.add(shortFlight);
        manager.add(anotherRoute);

        Ticket[] expected = {shortFlight, longFlight};
        Ticket[] actual = manager.searchAndSortBy(
                "Moscow",
                "London",
                new TicketTimeComparator()
        );

        assertArrayEquals(expected, actual);
    }
}
