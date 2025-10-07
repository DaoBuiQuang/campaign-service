package springapi.daohocjava.mapper;

import org.mapstruct.Mapper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@Mapper(componentModel = "spring")
public interface DateMapper {
    DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    SimpleDateFormat SDF_DATE = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    default String mapDateToString(Date date) {
        return date != null ? SDF_DATE.format(date) : null;
    }

    default String mapLocalDateToString(LocalDate date) {
        return date != null ? date.format(DATE_FORMATTER) : null;
    }

    default String mapLocalDateTimeToString(LocalDateTime date) {
        return date != null ? date.format(DATETIME_FORMATTER) : null;
    }

    default Date mapStringToDate(String dateString) throws ParseException {
        return dateString != null ? SDF_DATE.parse(dateString) : null;
    }

    default LocalDate mapStringToLocalDate(String dateString) {
        return dateString != null ? LocalDate.parse(dateString, DATE_FORMATTER) : null;
    }

    default LocalDateTime mapStringToLocalDateTime(String dateString) {
        return dateString != null ? LocalDateTime.parse(dateString, DATETIME_FORMATTER) : null;
    }
}
