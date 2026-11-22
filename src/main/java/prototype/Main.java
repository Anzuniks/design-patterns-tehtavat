package prototype;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

/**
 * JavaFX UI for viewing, cloning, editing and saving recommendation lists.
 */
public final class Main extends Application {
    private final List<Recommendation> recommendations = new ArrayList<>();
    private final ListView<Recommendation> recommendationList = new ListView<>();
    private final ListView<Book> bookList = new ListView<>();
    private final TextField audienceField = new TextField();
    private final TextField titleField = new TextField();
    private final TextField authorField = new TextField();
    private final TextField genreField = new TextField();
    private final TextField yearField = new TextField();

    @Override
    public void start(Stage stage) {
        seedRecommendations();
        recommendationList.setItems(FXCollections.observableArrayList(recommendations));
        recommendationList.getSelectionModel().selectedItemProperty()
                .addListener((observable, oldValue, selected) -> showRecommendation(selected));

        Button cloneButton = new Button("Clone list");
        cloneButton.setOnAction(event -> cloneSelected());
        Button saveAudienceButton = new Button("Save audience");
        saveAudienceButton.setOnAction(event -> saveAudience());
        Button addBookButton = new Button("Add book");
        addBookButton.setOnAction(event -> addBook());
        Button removeBookButton = new Button("Remove book");
        removeBookButton.setOnAction(event -> removeBook());

        VBox editor = new VBox(8,
                new Label("Target audience"), audienceField, saveAudienceButton,
                new Label("Book title"), titleField,
                new Label("Author"), authorField,
                new Label("Genre"), genreField,
                new Label("Publication year"), yearField,
                addBookButton, removeBookButton);
        editor.setPrefWidth(240);
        BorderPane root = new BorderPane();
        root.setLeft(new VBox(8, new Label("Recommendations"), recommendationList, cloneButton));
        root.setCenter(new VBox(8, new Label("Books"), bookList));
        root.setRight(editor);
        BorderPane.setMargin(root.getLeft(), new javafx.geometry.Insets(10));
        BorderPane.setMargin(root.getCenter(), new javafx.geometry.Insets(10));
        BorderPane.setMargin(root.getRight(), new javafx.geometry.Insets(10));

        stage.setTitle("Prototype - Book Recommendations");
        stage.setScene(new Scene(root, 900, 500));
        stage.show();
        recommendationList.getSelectionModel().selectFirst();
    }

    private void seedRecommendations() {
        Recommendation fantasy = new Recommendation("Fantasy readers");
        fantasy.addBook(new Book("J. R. R. Tolkien", "The Hobbit", "Fantasy", 1937));
        fantasy.addBook(new Book("Ursula K. Le Guin", "A Wizard of Earthsea", "Fantasy", 1968));
        recommendations.add(fantasy);
    }

    private void showRecommendation(Recommendation recommendation) {
        if (recommendation == null) {
            return;
        }
        audienceField.setText(recommendation.getTargetAudience());
        bookList.setItems(FXCollections.observableArrayList(recommendation.getBooks()));
    }

    private void cloneSelected() {
        Recommendation selected = recommendationList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            return;
        }
        Recommendation clone = selected.clone();
        clone.setTargetAudience(selected.getTargetAudience() + " (copy)");
        recommendations.add(clone);
        recommendationList.setItems(FXCollections.observableArrayList(recommendations));
        recommendationList.getSelectionModel().select(clone);
    }

    private void saveAudience() {
        Recommendation selected = recommendationList.getSelectionModel().getSelectedItem();
        if (selected == null || audienceField.getText().isBlank()) {
            return;
        }
        selected.setTargetAudience(audienceField.getText());
        recommendationList.refresh();
    }

    private void addBook() {
        Recommendation selected = recommendationList.getSelectionModel().getSelectedItem();
        if (selected == null || titleField.getText().isBlank() || authorField.getText().isBlank()) {
            return;
        }
        try {
            selected.addBook(new Book(authorField.getText(), titleField.getText(),
                    genreField.getText().isBlank() ? "Other" : genreField.getText(),
                    Integer.parseInt(yearField.getText())));
            showRecommendation(selected);
            clearBookFields();
        } catch (NumberFormatException exception) {
            yearField.setPromptText("Enter a numeric year");
        }
    }

    private void removeBook() {
        Recommendation selected = recommendationList.getSelectionModel().getSelectedItem();
        Book book = bookList.getSelectionModel().getSelectedItem();
        if (selected != null && book != null) {
            selected.removeBook(book);
            showRecommendation(selected);
        }
    }

    private void clearBookFields() {
        titleField.clear();
        authorField.clear();
        genreField.clear();
        yearField.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
