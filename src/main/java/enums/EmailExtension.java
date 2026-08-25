package enums;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public enum EmailExtension {
    OTHER("other"),
    ORG(".org"),
    CO_UK(".co.uk"),
    NET(".net"),
    GOV(".gov"),
    DE(".de"),
    FR(".fr"),
    NL(".nl"),
    COM(".com"),
    BE(".be"),
    JPG(".jpg");

    private static final List<EmailExtension> VALID_OPTIONS = Stream.of(values())
        .filter(extension -> !extension.equals(OTHER))
        .toList();

    private final String label;

    EmailExtension(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public static EmailExtension randomValid() {
        return VALID_OPTIONS.get(ThreadLocalRandom.current().nextInt(VALID_OPTIONS.size()));
    }
}
