public class Square {
    private char value; // symbols will be 'X', 'O', or ' '

    public Square() {
        value = ' ';
    }

    public boolean isEmpty() {
        return value == ' ';
    }

    public void setValue(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }
}
