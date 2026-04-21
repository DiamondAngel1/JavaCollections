package org.example;

import lombok.Data;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Data
public class ClientRequest implements Comparable<ClientRequest> {
    private String name;
    private int priority;
    private LocalDateTime time;

    public ClientRequest(String clientName, int priority) {
        this.name = clientName;
        this.priority = priority;
        this.time = LocalDateTime.now();
    }

    @Override
    public int compareTo(ClientRequest other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "Запит від " + name + " (пріоритет " + priority + ", час " + time + ")";
    }
}
