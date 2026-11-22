package mediator;

import javafx.application.Application;
import javafx.stage.Stage;

import java.util.List;

/**
 * Starts three local chat clients connected through one mediator.
 */
public final class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        ChatMediator mediator = new ChatMediator();
        List<ChatClientController> clients = List.of(
                new ChatClientController("Alice", mediator),
                new ChatClientController("Bob", mediator),
                new ChatClientController("Charlie", mediator));
        for (ChatClientController client : clients) {
            Stage stage = client.getUsername().equals("Charlie") ? primaryStage : new Stage();
            createClientView(client, mediator, stage);
        }
    }

    private void createClientView(ChatClientController controller, ChatMediator mediator, Stage stage) {
        ChatClientView view = new ChatClientView(stage, controller,
                mediator.usernamesExcept(controller.getUsername()));
        controller.setView(view);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
