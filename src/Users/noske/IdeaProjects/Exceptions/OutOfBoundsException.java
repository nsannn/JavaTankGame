package Users.noske.IdeaProjects.Exceptions;

public class OutOfBoundsException extends BaseException {
    public int xPos;
    public int yPos;
    public OutOfBoundsException(String message, int xPos, int yPos) {
        super(message);
        this.xPos = xPos;
        this.yPos = yPos;
    }

    public String getBounds() {
        return "x: " + xPos + " y: " + yPos;
    }
}
