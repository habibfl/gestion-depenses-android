package com.tp.gestiondepenses.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DateUtils {

    private static final SimpleDateFormat FORMAT_AFFICHAGE = new SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE);

    public static String formatDate(long timestamp) {
        return FORMAT_AFFICHAGE.format(new Date(timestamp));
    }

    public static String getMoisActuel() {
        Calendar cal = Calendar.getInstance();
        int mois = cal.get(Calendar.MONTH) + 1;
        return mois < 10 ? "0" + mois : String.valueOf(mois);
    }

    public static String getAnneeActuelle() {
        Calendar cal = Calendar.getInstance();
        return String.valueOf(cal.get(Calendar.YEAR));
    }

    public static int getMoisInt() {
        return Calendar.getInstance().get(Calendar.MONTH) + 1;
    }

    public static int getAnneeInt() {
        return Calendar.getInstance().get(Calendar.YEAR);
    }

    public static long getTimestamp() {
        return System.currentTimeMillis();
    }

    public static String getNomMois(int mois) {
        String[] noms = {"Janvier", "Fevrier", "Mars", "Avril", "Mai", "Juin",
                "Juillet", "Aout", "Septembre", "Octobre", "Novembre", "Decembre"};
        return noms[mois - 1];
    }
}