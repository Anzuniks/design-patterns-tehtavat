package pixelart.command;

import pixelart.PixelArtEditor;

public class GenerateCodeCommand implements Command {
    private final PixelArtEditor editor;

    public GenerateCodeCommand(PixelArtEditor editor) {
        this.editor = editor;
    }

    @Override
    public void execute() {
        System.out.println(editor.generateJavaCode());
    }
}
