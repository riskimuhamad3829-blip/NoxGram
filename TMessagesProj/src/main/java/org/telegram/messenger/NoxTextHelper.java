package org.telegram.messenger;

public final class NoxTextHelper {

    private static final String SMALL_CAPS_MAP = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";

    private NoxTextHelper() {
    }

    public static String transform(String input) {
        if (input == null || input.length() < 4 || !NoxConfig.magicText()) {
            return input;
        }
        if (input.startsWith(".sc ")) {
            return toSmallCaps(input.substring(4));
        }
        if (input.startsWith(".bf ")) {
            return toBoldSerif(input.substring(4));
        }
        if (input.startsWith(".gl ")) {
            return toGlitch(input.substring(4));
        }
        if (input.startsWith(".rv ")) {
            return new StringBuilder(input.substring(4)).reverse().toString();
        }
        if (input.startsWith(".card ")) {
            String body = input.substring(6).trim();
            return "╭───────────────\n│ " + body.replace("\n", "\n│ ") + "\n╰───────────────";
        }
        return input;
    }

    private static String toSmallCaps(String text) {
        StringBuilder sb = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                sb.append(SMALL_CAPS_MAP.charAt(c - 'a'));
            } else if (c >= 'A' && c <= 'Z') {
                sb.append(SMALL_CAPS_MAP.charAt(c - 'A'));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static String toBoldSerif(String text) {
        StringBuilder sb = new StringBuilder(text.length() * 2);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                sb.appendCodePoint(0x1D400 + (c - 'A'));
            } else if (c >= 'a' && c <= 'z') {
                sb.appendCodePoint(0x1D41A + (c - 'a'));
            } else if (c >= '0' && c <= '9') {
                sb.appendCodePoint(0x1D7CE + (c - '0'));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static String toGlitch(String text) {
        StringBuilder sb = new StringBuilder(text.length() * 2);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            sb.append(c);
            if (c != ' ' && c != '\n') {
                sb.append('\u0337');
            }
        }
        return sb.toString();
    }
}
