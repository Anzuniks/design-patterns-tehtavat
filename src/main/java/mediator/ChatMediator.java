package mediator;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Central communication hub. Clients never send messages directly to each other.
 */
public final class ChatMediator {
    private final Map<String, ChatClientController> clients = new LinkedHashMap<>();

    public void register(ChatClientController client) {
        Objects.requireNonNull(client, "client");
        if (clients.putIfAbsent(client.getUsername(), client) != null) {
            throw new IllegalArgumentException("Username already exists: " + client.getUsername());
        }
    }

    public void send(String sender, String recipient, String message) {
        ChatClientController target = clients.get(recipient);
        if (target == null) {
            throw new IllegalArgumentException("Unknown recipient: " + recipient);
        }
        target.receive(sender, message);
    }

    public String[] usernamesExcept(String username) {
        return clients.keySet().stream()
                .filter(name -> !name.equals(username))
                .toArray(String[]::new);
    }
}
