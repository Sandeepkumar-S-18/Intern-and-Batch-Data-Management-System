package com.idms.util;

import com.idms.enumClasses.IDCardType;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class IDGenerator {

    private static final AtomicInteger counter = new AtomicInteger(1);

    public static String generateInternId(IDCardType type, LocalDate date) {
        String prefix = (type == IDCardType.PREMIUM) ? "EMP" : "TDA";
        String datePart = date.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String numberPart = String.format("%03d", counter.getAndIncrement());
        return prefix + datePart + "-" + numberPart;
    }
}
