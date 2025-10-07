package springapi.daohocjava.model.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;

/**
 * Author: vietdung (buivietdung1311@gmail.com)
**/

@Getter
@AllArgsConstructor
public enum CampaignStatus {
    DRAFT("DRAFT"),
    ACTIVE("ACTIVE"),
    ENDED("ENDED");

    final String value;

    public static Optional<CampaignStatus> fromValue(String value) {
        for (CampaignStatus status : values()) {
            if (status.value.equalsIgnoreCase(value))
                return Optional.of(status);
        }
        return Optional.empty();
    }

    @Override
    public String toString() {
        return value;
    }
}
