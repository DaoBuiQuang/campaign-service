package springapi.daohocjava.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResponseStatus {
    SUCCESS(1), ERROR(0);
    private final int statusId;
}
