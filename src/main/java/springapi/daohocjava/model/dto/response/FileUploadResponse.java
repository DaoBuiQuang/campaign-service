package springapi.daohocjava.model.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class FileUploadResponse {
    Boolean status;
    String message;
    MinIOResponse data;

    @Data
    @Builder
    @FieldDefaults(level = AccessLevel.PRIVATE)
    public static class MinIOResponse {
        String filePath;
        String created;
    }
}
