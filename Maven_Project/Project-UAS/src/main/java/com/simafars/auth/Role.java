package com.simafars.auth;

public enum Role {
    ADMIN,
    STAF_RS,
    TEKNISI,
    MANAJEMEN;

    public static Role fromString(String value) {
        if (value == null) {
            return null;
        }
        String normalized = value.trim().toUpperCase();
        switch (normalized) {
            case "ADMIN":
            case "ADMINISTRATOR":
                return ADMIN;
            case "STAF_RS":
            case "STAFRS":
            case "STAFFRS":
                return STAF_RS;
            case "TEKNISI":
                return TEKNISI;
            case "MANAJEMEN":
                return MANAJEMEN;
            default:
                return null;
        }
    }
}
