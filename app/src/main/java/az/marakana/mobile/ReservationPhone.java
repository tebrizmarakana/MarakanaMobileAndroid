package az.marakana.mobile;

final class ReservationPhone {
    private ReservationPhone() {}
    static String normalize(String raw) {
        String compact = (raw == null ? "" : raw.trim()).replaceAll("[\\s().-]+", "");
        if (compact.startsWith("00")) compact = "+" + compact.substring(2);
        if (!compact.startsWith("+")) {
            if (compact.matches("0[0-9]{9}")) compact = "+994" + compact.substring(1);
            else if (compact.matches("994[0-9]{9}")) compact = "+" + compact;
            else if (compact.matches("[0-9]{9}")) compact = "+994" + compact;
            else return "";
        }
        if (!compact.matches("\\+[1-9][0-9]{6,14}")) return "";
        if (compact.startsWith("+994") && compact.length() != 13) return "";
        return compact;
    }
}
