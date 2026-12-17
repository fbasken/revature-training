
package com.banking.model;

public enum AccountType {

    SAVINGS,
    CURRENT;

    public static boolean isValid(String accountType) {
        if (accountType == null) {
            return false;
        }

        try {
            AccountType.valueOf(accountType.trim().toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public static String getAvailableTypes() {
        StringBuilder types = new StringBuilder();

        for (AccountType type : values()) {
            if (types.length() > 0) {
                types.append("/");
            }

            types.append(type.name());
        }

        return types.toString();
    }
}
