package com.simafars.auth;

public final class AccessControl {

    private AccessControl() {
    }

    public static boolean canViewDashboard(String role) {
        return Role.fromString(role) != null;
    }

    public static boolean canViewAsset(String role) {
        Role r = Role.fromString(role);
        return r == Role.ADMIN || r == Role.STAF_RS || r == Role.TEKNISI || r == Role.MANAJEMEN;
    }

    public static boolean canViewRuangan(String role) {
        Role r = Role.fromString(role);
        return r == Role.ADMIN || r == Role.STAF_RS || r == Role.TEKNISI || r == Role.MANAJEMEN;
    }

    public static boolean canViewPengajuan(String role) {
        Role r = Role.fromString(role);
        return r == Role.STAF_RS;
    }

    public static boolean canViewKelolaPengajuan(String role) {
        Role r = Role.fromString(role);
        return r == Role.TEKNISI;
    }

    public static boolean canViewPengguna(String role) {
        return Role.fromString(role) == Role.ADMIN;
    }

    public static boolean canViewLaporan(String role) {
        Role r = Role.fromString(role);
        return r == Role.ADMIN || r == Role.TEKNISI || r == Role.MANAJEMEN;
    }

    public static boolean canManageRuangan(String role) {
        Role r = Role.fromString(role);
        return r == Role.ADMIN || r == Role.TEKNISI;
    }

    public static boolean canManagePengajuan(String role) {
        Role r = Role.fromString(role);
        return r == Role.ADMIN || r == Role.STAF_RS;
    }

    public static boolean canManageKelolaPengajuan(String role) {
        Role r = Role.fromString(role);
        return r == Role.ADMIN || r == Role.STAF_RS || r == Role.TEKNISI;
    }
}
