package mediator;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX view for one client window.
 */
public final class ChatClientView {
    private final ChatClientController controller;
    private final TextArea messages = new TextArea();

    public ChatClientView(Stage stage, ChatClientController controller, String[] recipients) {
        this.controller = controller;
        ComboBox<String> recipient = new ComboBox<>(FXCollections.observableArrayList(recipients));
        TextField message = new TextField();
        message.setPromptText("Message");
        Button send = new Button("Send");
        send.setOnAction(event -> {
            controller.send(recipient.getValue(), message.getText());
            message.clear();
        });
        message.setOnAction(event -> send.fire());
        messages.setEditable(false);
        messages.setWrapText(true);
        stage.setTitle("Chat - " + controller.getUsername());
        stage.setScene(new Scene(new VBox(8, recipient, messages, message, send), 360, 300));
        stage.show();
    }

    public void appendMessage(String message) {
        messages.appendText(message + System.lineSeparator());
    }
}
