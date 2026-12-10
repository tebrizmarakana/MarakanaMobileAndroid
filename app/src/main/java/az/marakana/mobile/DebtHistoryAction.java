package az.marakana.mobile;

import java.util.Locale;

/** Display-only localization of Debt V2 history actions (online and local). */
final class DebtHistoryAction {
    final String label;
    final int direction; // +1 debt increased, -1 debt decreased, 0 neutral/unknown

    private DebtHistoryAction(String label, int direction) {
        this.label = label;
        this.direction = direction;
    }

    static DebtHistoryAction of(String raw) {
        String key = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT)
                .replace("\u0307", "").replace('ı', 'i').replaceAll("\\s+", " ");
        switch (key) {
            case "increase": case "artir": case "artirildi": case "borc artirildi":
                return new DebtHistoryAction("Borc artırıldı", 1);
            case "credit_sale": case "nisyə": case "nisyə satiş":
                return new DebtHistoryAction("Nisyə satış — borc artırıldı", 1);
            case "decrease": case "azalt": case "azaldildi": case "borc azaldildi":
                return new DebtHistoryAction("Borc azaldıldı", -1);
            case "cash_entry": case "əlavə": case "nağd":
                return new DebtHistoryAction("Nağd əməliyyat — borc dəyişmədi", 0);
            case "create": case "yaradildi":
                return new DebtHistoryAction("Yeni borclu yaradıldı", 0);
            case "edit": case "düzəliş":
                return new DebtHistoryAction("Məlumatlar düzəldildi", 0);
            case "block": case "blok edildi":
                return new DebtHistoryAction("Blok edildi", 0);
            case "unblock": case "blokdan çixarildi":
                return new DebtHistoryAction("Blokdan çıxarıldı", 0);
            case "delete": case "silindi":
                return new DebtHistoryAction("Silindi", 0);
            default:
                return new DebtHistoryAction("Digər əməliyyat", 0);
        }
    }

    String amountPrefix(double amount) {
        return amount == 0 || direction == 0 ? "" : direction > 0 ? "+" : "−";
    }
}
