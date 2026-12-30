## Date and Time API

The Java Date and Time API was introduced in **Java 8** under the
`java.time` package. It provides a modern way to represent, calculate,
format, parse, and compare dates and times.

Before Java 8, developers commonly used `java.util.Date`,
`java.util.Calendar`, and `java.text.SimpleDateFormat`. These older APIs
have confusing operations, mutable classes, and error-prone time-zone
handling. The modern API uses immutable, thread-safe classes and
separates different date/time concepts.

#### Why was the new Date and Time API introduced?

Consider an employee management application. It may need to store
joining dates, employees check-in times, calculate probation periods,
display appointments in different time zones, and record exact
timestamps for audit purposes.

The new API provides: 

| Feature | Description |
|---|---|
| **Immutability** | Date/time objects cannot be changed after creation. Operations return new objects. |
| **Thread safety** | Immutable objects can safely be shared between threads. |
| **Readable methods** | Methods such as `plusDays()`, `minusMonths()`, and `isBefore()` express intent clearly. |
| **Time-zone support** | Distinguishes local date/time values from values tied to offsets and time zones. |
| **Separate concepts** | A date, a time, a date-time, a regional time-zone date-time, and a global timestamp are treated as different concepts. |

``` java
LocalDate today = LocalDate.now();
LocalDate nextWeek = today.plusDays(7);

System.out.println(today);
System.out.println(nextWeek);
```

`today` is not modified. `plusDays(7)` returns a new `LocalDate`.

#### Important classes in `java.time`
| Class            | Represents                              | Example                                |
|------------------|-----------------------------------------|----------------------------------------|
| `LocalDate`      | Date only                               | `2026-12-30`                           |
| `LocalTime`      | Time only                               | `10:30:45`                             |
| `LocalDateTime`  | Date and time without a zone            | `2026-12-30T10:30`                     |
| `ZonedDateTime`  | Date and time with a regional time zone | `2026-12-30T10:30+05:30[Asia/Kolkata]` |
| `OffsetDateTime` | Date and time with a UTC offset         | `2026-12-30T10:30+05:30`               |
| `Instant`        | Point on the UTC timeline               | `2026-12-30T05:00:00Z`                 |
| `Duration`       | Time-based amount                       | 90 minutes                             |
| `Period`         | Date-based amount                       | 2 years, 3 months                      |
| `Year`           | A year                                  | `2026`                                 |
| `YearMonth`      | Year and month                          | `2026-12`                              |
| `MonthDay`       | Month and day                           | `--12-30`                              |

We Choose a class based on the information our application actually needs.

### LocalDate

`LocalDate` represents a date containing a year, month, and day. It does
not contain a time or time zone.

Common use cases include employee joining dates, dates of birth, invoice
dates, leave dateswhen only the calendar date
matters.

##### Creating a `LocalDate`

``` java
import java.time.LocalDate;

public class LocalDateExample {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate joiningDate = LocalDate.of(2023, 5, 15);
        LocalDate parsedDate = LocalDate.parse("2026-12-30");

        System.out.println(today);
        System.out.println(joiningDate);
        System.out.println(parsedDate);
    }
}
```
| Method                           | Purpose                                    |
|----------------------------------|--------------------------------------------|
| `LocalDate.now()`                | Current date using the system default zone |
| `LocalDate.now(ZoneId)`          | Current date in a supplied zone            |
| `LocalDate.of(year, month, day)` | Creates a date from numeric values         |
| `LocalDate.parse(text)`          | Parses an ISO date such as `2026-12-30`    |

`LocalDate.of()` validates the date. An invalid date such as February 31
causes a `DateTimeException`.

##### Getting date details

``` java
LocalDate date = LocalDate.of(2026, 12, 30);

int year = date.getYear();
int monthNumber = date.getMonthValue();
String monthName = date.getMonth().name();
int dayOfMonth = date.getDayOfMonth();
int dayOfWeek = date.getDayOfWeek().getValue();
int dayOfYear = date.getDayOfYear();

System.out.println(year);
System.out.println(monthNumber);
System.out.println(monthName);
System.out.println(dayOfMonth);
System.out.println(dayOfWeek);
System.out.println(dayOfYear);
```
O/p: 
```text
2026
12
DECEMBER
30
3
364
```
Useful methods: 
- `getYear()` -- returns the year. 
- `getMonth()` -- returns the `Month` enum. 
- `getMonthValue()` -- returns the month number from 1 to 12. 
- `getDayOfMonth()` -- returns the day within the month. 
- `getDayOfWeek()` -- returns the `DayOfWeek` enum.
- `getDayOfYear()` -- returns the day number within the year.
- `lengthOfMonth()` -- returns the number of days in the month.
- `lengthOfYear()` -- returns 365 or 366. 
- `isLeapYear()` -- checks whether the year is a leap year.

##### Modifying dates

Date operations return new objects because LocalDate is immutable.

``` java
LocalDate joiningDate = LocalDate.of(2023, 5, 15);

LocalDate afterOneWeek = joiningDate.plusDays(7);
LocalDate afterThreeMonths = joiningDate.plusMonths(3);
LocalDate afterOneYear = joiningDate.plusYears(1);

LocalDate beforeTenDays = joiningDate.minusDays(10);
LocalDate previousMonth = joiningDate.minusMonths(1);

System.out.println(joiningDate);
System.out.println(afterOneWeek);
System.out.println(afterThreeMonths);
System.out.println(afterOneYear);
System.out.println(beforeTenDays);
System.out.println(previousMonth);
```
```text
2023-05-15
2023-05-22
2023-08-15
2024-05-15
2023-05-05
2023-04-15
```
Common methods include:
- plusDays() – Adds days to a date.
- plusWeeks() – Adds weeks to a date.
- plusMonths() – Adds months to a date.
- plusYears() – Adds years to a date.
- minusDays() – Subtracts days from a date.
- minusWeeks() – Subtracts weeks from a date.
- minusMonths() – Subtracts months from a date.
- minusYears() – Subtracts years from a date.
- withDayOfMonth() – Changes the day of the month.
- withMonth() – Changes the month.
- withYear() – Changes the year.

Be aware of month-end adjustment:

``` java
LocalDate date = LocalDate.of(2025, 1, 31);
System.out.println(date.plusMonths(1)); // 2025-02-28
```
The API adjusts to the last valid day in the target month.

##### Comparing dates

``` java
LocalDate today = LocalDate.now();
LocalDate deadline = LocalDate.of(2027, 1, 15);

System.out.println(today.isBefore(deadline));
System.out.println(today.isAfter(deadline));
System.out.println(today.isEqual(deadline));
System.out.println(today.equals(deadline));
```

-   `isBefore()` checks whether a date is earlier.
-   `isAfter()` checks whether a date is later.
-   `isEqual()` checks date equality.
-   `equals()` checks value equality.

Use these methods rather than converting dates into strings and
comparing the strings.

### LocalTime

`LocalTime` represents a time of day without a date or time zone. It
stores hours, minutes, seconds, and nanoseconds.

Use it for store opening times, shift start/end times, recurring
reminders, and schedules where the date is not relevant.

##### Creating a LocalTime

``` java
import java.time.LocalTime;

public class LocalTimeExample {
    public static void main(String[] args) {
        LocalTime currentTime = LocalTime.now();
        LocalTime officeStart = LocalTime.of(9, 30);
        LocalTime meetingTime = LocalTime.of(14, 15, 30);
        LocalTime parsedTime = LocalTime.parse("18:45:00");

        System.out.println(currentTime);
        System.out.println(officeStart);
        System.out.println(meetingTime);
        System.out.println(parsedTime);
    }
}
```
```text
07:02:00.000000000
09:30
14:15:30
18:45
```

Common methods :
- now() – Gets the current system time.
- of(hour, minute) – Creates a time using hours and minutes.
- of(hour, minute, second) – Creates a time using hours, minutes, and seconds.
- parse(text) – Converts a string into a LocalTime object.
- getHour() – Returns the hour.
- getMinute() – Returns the minute.
- getSecond() – Returns the second.
- getNano() – Returns the nanoseconds.

##### Time calculations

``` java
LocalTime startTime = LocalTime.of(9, 30);

LocalTime afterThirtyMinutes = startTime.plusMinutes(30);
LocalTime afterTwoHours = startTime.plusHours(2);
LocalTime beforeFifteenMinutes = startTime.minusMinutes(15);

System.out.println(afterThirtyMinutes);   // 10:00
System.out.println(afterTwoHours);        // 11:30
System.out.println(beforeFifteenMinutes); // 09:15
```
We can compare times using `isBefore()`, `isAfter()`, and `equals()`.

Note: `LocalTime` does not retain a date. Adding two hours to
23:00 produces 01:00. If we need to track the date change too, use
`LocalDateTime`.

### LocalDateTime
`LocalDateTime` combines a date and time but does not contain a time
zone or UTC offset.

UTC offset means the difference between our local time and Coordinated Universal Time (UTC).

In simple words, it tells us how many hours and minutes our local time is ahead of or behind UTC.

It is useful for local appointments, schedules, and date/time values
that are interpreted in a known location elsewhere in the application.

##### Creating a LocalDateTime

``` java
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class LocalDateTimeExample {
    public static void main(String[] args) {
        LocalDateTime current = LocalDateTime.now();

        LocalDateTime appointment = LocalDateTime.of(2027, 1, 10, 11, 30);

        LocalDate date = LocalDate.of(2027, 1, 10);
        LocalTime time = LocalTime.of(11, 30);
        LocalDateTime combined = LocalDateTime.of(date, time);

        System.out.println(current);
        System.out.println(appointment);
        System.out.println(combined);
    }
}
```
```text
2026-12-30T07:02:00.000000000
2027-01-10T11:30
2027-01-10T11:30
```

##### Extracting and changing values

``` java
LocalDateTime appointment = LocalDateTime.of(2027, 1, 10, 11, 30);

LocalDate datePart = appointment.toLocalDate();
LocalTime timePart = appointment.toLocalTime();

LocalDateTime rescheduled = appointment.plusDays(2).plusHours(1);

System.out.println(datePart);
System.out.println(timePart);
System.out.println(rescheduled);
```
```text
2027-01-10
11:30
2027-01-12T12:30
```

Other useful methods include:
- plusDays() – Adds days to a date and time.
- minusHours() – Subtracts hours from a date and time.
- withHour() – Changes the hour.
- withMinute() – Changes the minute.
- isBefore() – Checks whether a date and time is before another date and time. Returns true or false.
- isAfter() – Checks whether a date and time is after another date and time. Returns true or false.

Important limitation: `LocalDateTime` alone cannot tell us the exact
moment an event occurred globally. `2027-01-10T11:30` could refer to
different instants in different time zones.

#### `ZoneId` and `ZoneOffset`

A time zone defines the rules used to convert between local time and the
global timeline. These rules can include daylight-saving changes and
historical changes to offsets.

A `ZoneId` identifies a region-based time zone, such as Asia/Kolkata,
Europe/London, America/New_York, or Asia/Tokyo

``` java
import java.time.ZoneId;
import java.time.ZoneOffset;

ZoneId indiaZone = ZoneId.of("Asia/Kolkata");
ZoneId londonZone = ZoneId.of("Europe/London");

ZoneOffset fixedOffset = ZoneOffset.of("+05:30");

System.out.println(indiaZone);
System.out.println(londonZone);
System.out.println(fixedOffset);
```
```text
Asia/Kolkata
Europe/London
+05:30
```

`ZoneOffset` represents a fixed difference from UTC, such as `+05:30` or
`-04:00`. A fixed offset is not the same as a region-based time zone. A
region such as `Europe/London` can have different offsets at different
times of year.

```java
import java.time.ZoneOffset;
import java.time.OffsetDateTime;

public class ZoneOffsetExample {
    public static void main(String[] args) {

        ZoneOffset indiaOffset = ZoneOffset.of("+05:30");
        ZoneOffset newYorkOffset = ZoneOffset.of("-04:00");

        OffsetDateTime indiaTime = OffsetDateTime.now(indiaOffset);

        OffsetDateTime newYorkTime = OffsetDateTime.now(newYorkOffset);

        System.out.println(indiaOffset);
        System.out.println(newYorkOffset);

        System.out.println(indiaTime);
        System.out.println(newYorkTime);
    }
}
```
```text
+05:30
-04:00
2026-12-30T07:02:00+05:30
2026-12-29T21:32:00-04:00
```

We can get the machine's default zone using `ZoneId.systemDefault()`.
For business logic tied to a particular location, we prefer an explicit
region-based `ZoneId`.

### ZonedDateTime
`ZonedDateTime` represents a date and time together with a `ZoneId` and
its applicable offset.

Use it for online meetings tied to a city, flight departure times at a
particular airport, and appointments at branches in different countries.

##### Creating a ZonedDateTime

``` java
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class ZonedDateTimeExample {
    public static void main(String[] args) {
        ZoneId indiaZone = ZoneId.of("Asia/Kolkata");

        ZonedDateTime currentInIndia = ZonedDateTime.now(indiaZone);

        LocalDateTime meetingTime = LocalDateTime.of(2027, 1, 10, 11, 30);

        ZonedDateTime indiaMeeting = meetingTime.atZone(indiaZone);

        System.out.println(currentInIndia);
        System.out.println(indiaMeeting);
    }
}
```
```text
2026-12-30T07:02:00+05:30[Asia/Kolkata]
2027-01-10T11:30+05:30[Asia/Kolkata]
```

##### Showing the same instant in another time zone
``` java
ZonedDateTime indiaTime =
        ZonedDateTime.of(
                2027, 1, 10, 11, 30, 0, 0,
                ZoneId.of("Asia/Kolkata"));

ZonedDateTime londonTime = indiaTime.withZoneSameInstant(ZoneId.of("Europe/London"));

System.out.println(indiaTime);
System.out.println(londonTime);
```
```text
2027-01-10T11:30+05:30[Asia/Kolkata]
2027-01-10T06:00Z[Europe/London]
```

`withZoneSameInstant()` keeps the same instant and changes the displayed
local date/time according to the target zone.

Do not confuse it with `withZoneSameLocal()`. That method tries to
retain the same local date and time while changing the zone, which can
represent a different instant.

### OffsetDateTime

`OffsetDateTime` combines a date and time with a fixed UTC offset. It
does not retain the full regional time-zone rules represented by a
`ZoneId`.

``` java
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

OffsetDateTime eventTime =
        OffsetDateTime.of(
                2027, 1, 10, 11, 30, 0, 0,
                ZoneOffset.of("+05:30"));

System.out.println(eventTime);
```
```text
2027-01-10T11:30+05:30
```

Use it when an offset is part of the value we need to represent or
exchange. Use `ZonedDateTime` when regional time-zone rules matter.

### Instant -- A point on the global timeline

`Instant` represents a specific point on the UTC timeline. It is
commonly used for timestamps, audit records, event ordering, and storing
when an operation occurred.

It is not a local calendar date/time. To display an `Instant` as local
date and time, convert it using a time zone.

##### Creating an Instant

``` java
import java.time.Instant;

Instant currentInstant = Instant.now();

Instant specificInstant = Instant.parse("2027-01-10T06:00:00Z");

System.out.println(currentInstant);
System.out.println(specificInstant);
```
```text
2026-12-30T01:32:00Z
2027-01-10T06:00:00Z
```
The `Z` at the end indicates UTC.

##### Converting an Instant for display

``` java
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

Instant eventInstant = Instant.parse("2027-01-10T06:00:00Z");

ZonedDateTime indiaDisplayTime = eventInstant.atZone(ZoneId.of("Asia/Kolkata"));

System.out.println(indiaDisplayTime);
```
```text
2027-01-10T11:30+05:30[Asia/Kolkata]
```
The instant remains the same; only its local representation changes.

### Period -- Date-based calculations

`Period` represents an amount of time in years, months, and days. It is
designed for calendar-based calculations such as employee service
periods, date-based eligibility, and probation periods.

##### Creating a `Period`

``` java
import java.time.LocalDate;
import java.time.Period;

LocalDate joiningDate = LocalDate.of(2022, 5, 10);
LocalDate today = LocalDate.of(2026, 12, 30);

Period servicePeriod = Period.between(joiningDate, today);

System.out.println(servicePeriod.getYears());
System.out.println(servicePeriod.getMonths());
System.out.println(servicePeriod.getDays());
System.out.println(servicePeriod);
```
```text
4
7
20
P4Y7M20D
```

`Period.between(start, end)` calculates a calendar-based period from the
start date to the end date.

##### Adding a `Period` to a date

``` java
LocalDate startDate = LocalDate.of(2026, 1, 1);
Period probationPeriod = Period.ofMonths(6);

LocalDate probationEndDate = startDate.plus(probationPeriod);

System.out.println(probationEndDate); // 2026-07-01
```

Other factory methods include:
- Period.ofYears() – Creates a period representing the specified number of years.
- Period.ofMonths() – Creates a period representing the specified number of months.
- Period.ofWeeks() – Creates a period representing the specified number of weeks.
- Period.ofDays() – Creates a period representing the specified number of days.



### Duration -- Time-based calculations
`Duration` represents an amount of time in seconds and nanoseconds. It
is generally used for time-based calculations between times or instants.

Typical use cases include measuring task execution time, calculating
meeting duration, and measuring elapsed time between timestamps.

##### Creating a Duration

``` java
import java.time.Duration;
import java.time.LocalTime;

LocalTime start = LocalTime.of(9, 0);
LocalTime end = LocalTime.of(10, 45);

Duration meetingDuration = Duration.between(start, end);

System.out.println(meetingDuration.toHours());
System.out.println(meetingDuration.toMinutes());
System.out.println(meetingDuration.toMinutesPart());
```
```text
1
105
45
```

##### Using `Duration` with `Instant`

``` java
import java.time.Duration;
import java.time.Instant;

Instant start = Instant.now();

// Perform application work here.

Instant end = Instant.now();

Duration elapsed = Duration.between(start, end);

System.out.println("Elapsed milliseconds: " + elapsed.toMillis());
```
```text
1
105
45
```
- Use `Duration` for elapsed time. For precise performance benchmarking,
- use `System.nanoTime()` or a dedicated benchmarking tool because wall-clock timestamps can be adjusted by the system.

##### 11.3 `Period` vs `Duration`
| Feature       | `Period`                  | `Duration`                              |
|---------------|---------------------------|-----------------------------------------|
| Represents    | Date-based                | Time-based                              |
| Main units    | Years, months, days       | Seconds and nanoseconds                 |
| Common use    | Calendar date differences | Elapsed time                            |
| Typical types | `LocalDate`               | `LocalTime`, `LocalDateTime`, `Instant` |
| Example       | 2 years and 3 months      | 90 minutes                              |

### Formatting and parsing with DateTimeFormatter

Applications often need to display dates in a user-friendly format or
parse text entered by users.

`DateTimeFormatter` is the modern formatting and parsing class. It is
immutable and thread-safe.

##### Formatting a date

``` java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

LocalDate joiningDate = LocalDate.of(2023, 5, 15);

DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

String formattedDate = joiningDate.format(formatter);

System.out.println(formattedDate); // 15-05-2023
```

##### Formatting a date and time

``` java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

LocalDateTime appointment = LocalDateTime.of(2027, 1, 10, 14, 5);

DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

System.out.println(appointment.format(formatter)); // 10 Jan 2027, 02:05 PM
```

##### Common pattern symbols

| Symbol | Meaning                 | Example   |
|--------|-------------------------|-----------|
| `d`    | Day of month            | `5`       |
| `dd`   | Two-digit day           | `05`      |
| `M`    | Month number            | `1`       |
| `MM`   | Two-digit month         | `01`      |
| `MMM`  | Short month name        | `Jan`     |
| `MMMM` | Full month name         | `January` |
| `yy`   | Two-digit year          | `27`      |
| `yyyy` | Year                    | `2027`    |
| `H`    | Hour, 0–23              | `14`      |
| `HH`   | Two-digit 24-hour clock | `14`      |
| `h`    | Hour, 1–12              | `2`       |
| `hh`   | Two-digit 12-hour clock | `02`      |
| `m`    | Minute                  | `5`       |
| `mm`   | Two-digit minute        | `05`      |
| `s`    | Second                  | `9`       |
| `ss`   | Two-digit second        | `09`      |
| `a`    | AM/PM marker            | `PM`      |
| `E`    | Day name                | `Sun`     |
| `EEEE` | Full day name           | `Sunday`  |

Note: uppercase `M` means month, while lowercase `m` means minute.
Uppercase `H` means a 24-hour clock; lowercase `h` means a 12-hour
clock.

##### Parsing a string into a date

``` java
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

String input = "30-12-2026";

DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

LocalDate parsedDate = LocalDate.parse(input, formatter);

System.out.println(parsedDate); //2026-12-30
```

##### Parsing a date and time

``` java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

String input = "10 Jan 2027, 02:05 PM";

DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

LocalDateTime appointment = LocalDateTime.parse(input, formatter);

System.out.println(appointment); // 2027-01-10T14:05
```

Use a formatter that matches the input text. Invalid input generally
results in a DateTimeParseException, so handle invalid user input
appropriately.

##### Predefined formatters

``` java
LocalDate date = LocalDate.of(2026, 12, 30);

System.out.println(date.format(DateTimeFormatter.ISO_LOCAL_DATE)); // 2026-12-30
```

Other predefined formatters include:
- ISO_LOCAL_DATE – Formats a date as yyyy-MM-dd. 
  - Example: 2026-12-30.
- ISO_LOCAL_TIME – Formats a time as HH:mm:ss. 
  - Example: 14:30:00.
- ISO_LOCAL_DATE_TIME – Formats a date and time. 
  - Example: 2026-12-30T14:30:00.
- ISO_OFFSET_DATE_TIME – Formats a date and time with a UTC offset. 
  - Example: 2026-12-30T14:30:00+05:30.
- ISO_ZONED_DATE_TIME – Formats a date and time with a time zone. 
  - Example: 2026-12-30T14:30:00+05:30[Asia/Kolkata].
- ISO_INSTANT – Formats a specific moment in UTC. 
  - Example: 2026-12-30T09:00:00Z.

