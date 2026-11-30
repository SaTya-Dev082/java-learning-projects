package com.datajpa.learning.modern;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;

public class DateTimeDemo {
    public static void main(String[] args) {
        System.out.println("\n=== 5. Date/time / zones / strict parsing / clock ===");
        LocalDate date = LocalDate.of(2026, 11, 28);
        LocalDate delivery = date.plusDays(3);
        System.out.println("Original=" + date + "; delivery=" + delivery);
        LocalTime closing = LocalTime.parse("17:00");
        System.out.println("Reminder=" + closing.minusMinutes(30) + "; midnight wrap=" + LocalTime.of(23, 30).plusHours(2));
        LocalDateTime appointment = LocalDateTime.of(2026, 12, 1, 9, 30);
        ZoneId phnomPenh = ZoneId.of("Asia/Phnom_Penh");
        System.out.println("Local appointment assigned a zone: " + appointment.atZone(phnomPenh));
        Instant instant = Instant.parse("2026-11-28T03:00:00Z");
        ZonedDateTime local = instant.atZone(phnomPenh);
        ZonedDateTime utc = local.withZoneSameInstant(ZoneOffset.UTC);
        System.out.println("Phnom Penh=" + local + "; UTC=" + utc);
        System.out.println("isEqual=" + local.isEqual(utc) + "; equals=" + local.equals(utc));
        System.out.println("Offset parsed to Instant=" + OffsetDateTime.parse("2026-11-28T10:00:00+07:00").toInstant());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        System.out.println("Format=" + date.format(formatter) + "; parse=" + LocalDate.parse("28/11/2026", formatter));
        try { LocalDate.parse("31/02/2026", formatter); }
        catch (DateTimeParseException expected) { System.out.println("Expected invalid date rejection"); }
        System.out.println("Duration minutes=" + Duration.between(instant, instant.plusSeconds(900)).toMinutes());
        LocalDate start = LocalDate.of(2026, 1, 1), end = LocalDate.of(2026, 3, 5);
        System.out.println("Period=" + Period.between(start, end) + "; total days=" + ChronoUnit.DAYS.between(start, end));

        ZoneId newYork = ZoneId.of("America/New_York");
        LocalDateTime gap = LocalDateTime.of(2026, 3, 8, 2, 30);
        LocalDateTime overlap = LocalDateTime.of(2026, 11, 1, 1, 30);
        System.out.println("DST gap valid offsets=" + newYork.getRules().getValidOffsets(gap));
        System.out.println("Default gap resolution=" + gap.atZone(newYork));
        System.out.println("DST overlap valid offsets=" + newYork.getRules().getValidOffsets(overlap));
        System.out.println("Overlap earlier=" + overlap.atZone(newYork)
                + "; later=" + overlap.atZone(newYork).withLaterOffsetAtOverlap());
        ZonedDateTime beforeDst = ZonedDateTime.of(2026, 3, 7, 12, 0, 0, 0, newYork);
        System.out.println("Calendar +1 day=" + beforeDst.plus(Period.ofDays(1))
                + "; timeline +24 hours=" + beforeDst.plus(Duration.ofHours(24)));

        Clock fixed = Clock.fixed(instant, ZoneOffset.UTC);
        ExpiryService expiry = new ExpiryService(fixed);
        System.out.println("15-minute expiry=" + expiry.expiresAfter(Duration.ofMinutes(15)));
        System.out.println("Expired at equal boundary=" + expiry.isExpired(instant));
    }
}
