package smartcoaching.logic;

import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class HintText {
    private static final Color HINT_COLOR = new Color(102, 102, 102);
    private static final Color TEXT_COLOR = Color.BLACK;

    public static void install(JTextField field, String hint) {
        field.putClientProperty("hint", hint);
        if (field instanceof JPasswordField) {
            field.putClientProperty("echo", ((JPasswordField) field).getEchoChar());
        }
        showHint(field);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (isShowingHint(field)) {
                    field.putClientProperty("showing", Boolean.FALSE);
                    field.setText("");
                    field.setForeground(TEXT_COLOR);
                    if (field instanceof JPasswordField) {
                        ((JPasswordField) field).setEchoChar((Character) field.getClientProperty("echo"));
                    }
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    showHint(field);
                }
            }
        });
    }

    /** What the user typed, without spaces at the ends. "" if only the hint is showing. */
    public static String value(JTextField field) {
        return rawValue(field).trim();
    }

    /** What the user typed, exactly as typed. Use this for passwords. */
    public static String rawValue(JTextField field) {
        if (isShowingHint(field)) return "";
        if (field instanceof JPasswordField) {
            return new String(((JPasswordField) field).getPassword());
        }
        return field.getText();
    }

    private static void showHint(JTextField field) {
        field.putClientProperty("showing", Boolean.TRUE);
        field.setText((String) field.getClientProperty("hint"));
        field.setForeground(HINT_COLOR);
        if (field instanceof JPasswordField) {
            ((JPasswordField) field).setEchoChar((char) 0);
        }
    }

    private static boolean isShowingHint(JTextField field) {
        return Boolean.TRUE.equals(field.getClientProperty("showing"));
    }
}
