package input;

public class InputValidator {
    public static final int MAX_VALUE = 999;
    public static final int MIN_ARRIVAL = 0;
    public static final int MIN_BURST = 1;
    public static final int MIN_PRIORITY = 0;

    public static String checkPid(String[] pids, int row) {
        if (pids[row].isEmpty()) {
            return "PID in row " + (row + 1) + " is empty.";
        }
        for (int j = 0; j < row; j++) {
            if (pids[j].equals(pids[row])) {
                return "PID " + pids[row] + " is used more than once.";
            }
        }
        return null;
    }

    public static String checkNumber(String text, String name, int row, int min) {
        String where = name + " in row " + (row + 1);

        if (text.isEmpty()) {
            return where + " is empty.";
        }

        int number;
        try {
            number = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            return where + " must be a whole number.";
        }

        if (number < min || number > MAX_VALUE) {
            return where + " must be from " + min + " to " + MAX_VALUE + ".";
        }

        return null;
    }
}
