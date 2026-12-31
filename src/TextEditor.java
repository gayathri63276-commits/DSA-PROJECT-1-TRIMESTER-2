public class TextEditor {
    private StringBuilder text = new StringBuilder();

    // Insert text
    public void insertText(String input) {
        text.append(input);
    }

    // Display text
    public void displayText() {
        System.out.println(text.toString());
    }

    // Clear text
    public void clearText() {
        text.setLength(0);
    }
    public boolean searchText(String word) {
    return text.toString().contains(word);
}
    public int getTextLength() {
    return text.length();
}
    public void setText(String newText) {
    text.setLength(0);
    text.append(newText);
}
    public String getText() {
    return text.toString();
}
}
