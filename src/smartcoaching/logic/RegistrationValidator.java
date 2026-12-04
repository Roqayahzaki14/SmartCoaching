package smartcoaching.logic;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RegistrationValidator {
    private static final int MIN_AGE = 16;

    public static List<String> validateTrainee(String fullName, String nationalId, String email,
            String password, String confirmPassword,
            String day, String month, String year, String gender) {
        List<String> errors = commonErrors(fullName, nationalId, email, password, confirmPassword);
        errors.addAll(birthDateErrors(day, month, year));
        if (gender == null || gender.isBlank()) {
            errors.add("Gender: please choose Female or Male.");
        }
        return errors;
    }

    public static List<String> validateCoach(String fullName, String nationalId, String email,
            String phone, String password, String confirmPassword, String specialization) {
        List<String> errors = commonErrors(fullName, nationalId, email, password, confirmPassword);
        if (phone == null || phone.isBlank()) {
            errors.add("Phone number: please enter your phone number.");
        } else if (!phone.trim().matches("05\\d{8}")) {
            errors.add("Phone number: use 10 digits starting with 05, like 0501234567.");
        }
        if (specialization == null || specialization.isBlank()
                || specialization.equals("Specialization")) {
            errors.add("Specialization: please choose one.");
        }
        return errors;
    }

    private static List<String> commonErrors(String fullName, String nationalId, String email,
            String password, String confirmPassword) {
        List<String> errors = new ArrayList<>();
        if (fullName == null || fullName.isBlank()) {
            errors.add("Full name: please enter your name.");
        } else if (fullName.trim().length() < 2 || fullName.trim().length() > 50) {
            errors.add("Full name: use 2 to 50 characters.");
        } else if (!fullName.trim().matches("[\\p{L} .'-]+")) {
            errors.add("Full name: use letters only.");
        }
        if (nationalId == null || nationalId.isBlank()) {
            errors.add("National ID: please enter your national ID.");
        } else if (!nationalId.trim().matches("\\d{10}")) {
            errors.add("National ID: use exactly 10 digits, numbers only.");
        }
        if (email == null || email.isBlank()) {
            errors.add("Email: please enter your email.");
        } else if (!email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            errors.add("Email: enter a valid email, like name@example.com.");
        }
        if (password == null || password.isEmpty()) {
            errors.add("Password: please enter a password.");
        } else if (password.length() < 8) {
            errors.add("Password: use at least 8 characters.");
        } else if (!password.matches(".*\\p{L}.*") || !password.matches(".*\\d.*")) {
            errors.add("Password: include at least one letter and one number.");
        }
        if (confirmPassword == null || confirmPassword.isEmpty()) {
            errors.add("Confirm password: please enter your password again.");
        } else if (password != null && !password.equals(confirmPassword)) {
            errors.add("Confirm password: it does not match the password.");
        }
        return errors;
    }

    private static List<String> birthDateErrors(String day, String month, String year) {
        List<String> errors = new ArrayList<>();
        Integer d = toInt(day);
        Integer m = toMonth(month);
        Integer y = toInt(year);
        if (d == null || m == null || y == null) {
            errors.add("Date of birth: please choose the day, month and year.");
            return errors;
        }
        LocalDate birth;
        try {
            birth = LocalDate.of(y, m, d);
        } catch (DateTimeException e) {
            errors.add("Date of birth: this date does not exist.");
            return errors;
        }
        if (birth.isAfter(LocalDate.now())) {
            errors.add("Date of birth: it cannot be in the future.");
        } else if (Period.between(birth, LocalDate.now()).getYears() < MIN_AGE) {
            errors.add("Date of birth: you must be at least " + MIN_AGE + " years old.");
        }
        return errors;
    }

    private static Integer toInt(String s) {
        try {
            return Integer.valueOf(s.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private static Integer toMonth(String s) {
        if (s == null) return null;
        Integer n = toInt(s);
        if (n != null) return n;
        for (Month mo : Month.values()) {
            String name = mo.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            String t = s.trim();
            if (name.equalsIgnoreCase(t) || name.substring(0, 3).equalsIgnoreCase(t)) {
                return mo.getValue();
            }
        }
        return null;
    }
}
