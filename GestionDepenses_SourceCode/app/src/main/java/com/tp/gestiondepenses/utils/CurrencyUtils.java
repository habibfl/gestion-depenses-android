package com.tp.gestiondepenses.utils;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyUtils {

    public static String format(double montant) {
        NumberFormat nf = NumberFormat.getInstance(Locale.FRANCE);
        nf.setMaximumFractionDigits(0);
        return nf.format(montant) + " FCFA";
    }

    public static String formatSigne(double montant) {
        NumberFormat nf = NumberFormat.getInstance(Locale.FRANCE);
        nf.setMaximumFractionDigits(0);
        if (montant >= 0) {
            return "+ " + nf.format(montant) + " FCFA";
        } else {
            return "- " + nf.format(Math.abs(montant)) + " FCFA";
        }
    }
}