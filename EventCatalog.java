package model;

import java.util.ArrayList;

/** Stores and looks up events by their unique codes. */
public class EventCatalog {
    private final ArrayList<Event> events;

    public EventCatalog() {
        this.events = new ArrayList<Event>();
    }

    public void addEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event cannot be null.");
        }
        if (findByCode(event.getEventCode()) != null) {
            throw new IllegalArgumentException("Event code must be unique: " + event.getEventCode());
        }
        events.add(event);
    }

    public Event findByCode(String eventCode) {
        for (Event event : events) {
            if (event.getEventCode().equals(eventCode)) {
                return event;
            }
        }
        return null;
    }

    public ArrayList<Event> getAllEvents() {
        return new ArrayList<Event>(events);
    }
}
