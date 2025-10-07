package springapi.daohocjava.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Author: vietdung (buivietdung1311@gmail.com)
**/

@Getter
@AllArgsConstructor
public enum DataStatus {
    DEACTIVE((short) 0, "Không hoạt động"),
    ACTIVE((short) 1, "Hoạt động");

    private final short value;
    private final String description;
    public static boolean existsByValue(short value) {
        for (DataStatus data : DataStatus.values()) {
            if (data.getValue() == value)
                return true;
        }
        return false;
    }

    public static String fromValue(short value) {
        for (DataStatus data : DataStatus.values()) {
            if (data.getValue() == value)
                return data.getDescription();
        }
        return DataStatus.DEACTIVE.getDescription();
    }
}
