package mediator;

import java.util.Objects;

/**
 * Application logic for one chat client. UI details stay in ChatClientView.
 */
public final class ChatClientController {
    private final String username;
    private final ChatMediator mediator;
    private ChatClientView view;

    public ChatClientController(String username, ChatMediator mediator) {
        this.username = Objects.requireNonNull(username);
        this.mediator = Objects.requireNonNull(mediator);
        mediator.register(this);
    }

    public void setView(ChatClientView view) {
        this.view = Objects.requireNonNull(view);
    }

    public String getUsername() {
        return username;
    }

    public void send(String recipient, String message) {
        if (message == null || message.isBlank() || recipient == null) {
            return;
        }
        mediator.send(username, recipient, message.trim());
        view.appendMessage("To " + recipient + ": " + message.trim());
    }

    void receive(String sender, String message) {
        view.appendMessage("From " + sender + ": " + message);
    }
}
