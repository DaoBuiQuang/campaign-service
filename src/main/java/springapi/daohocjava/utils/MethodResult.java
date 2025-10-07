//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package springapi.daohocjava.utils;

import lombok.Generated;


public class MethodResult {
    private Boolean status;
    private Boolean success;
    private String message;
    private Object data;
    private Long totalRecord;

    public static MethodResult success() {
        return builder().status(EnumMethodStatus.SUCCESS.get()).success(EnumMethodStatus.SUCCESS.get()).build();
    }

    public static MethodResult success(Object data) {
        return builder().status(EnumMethodStatus.SUCCESS.get()).success(EnumMethodStatus.SUCCESS.get()).data(data).build();
    }

    public static MethodResult success(Object data, Long totalRecord) {
        return builder().status(EnumMethodStatus.SUCCESS.get()).success(EnumMethodStatus.SUCCESS.get()).data(data).totalRecord(totalRecord).build();
    }

    public static MethodResult error(String message) {
        return builder().status(EnumMethodStatus.ERROR.get()).success(EnumMethodStatus.ERROR.get()).message(message).build();
    }

    public static MethodResult exception(String message) {
        return builder().status(EnumMethodStatus.ERROR.get()).success(EnumMethodStatus.ERROR.get()).message(message).build();
    }

    @Generated
    MethodResult(Boolean status, Boolean success, String message, Object data, Long totalRecord) {
        this.status = status;
        this.success = success;
        this.message = message;
        this.data = data;
        this.totalRecord = totalRecord;
    }

    @Generated
    public static MethodResultBuilder builder() {
        return new MethodResultBuilder();
    }

    @Generated
    public Boolean getStatus() {
        return this.status;
    }

    @Generated
    public Boolean getSuccess() {
        return this.success;
    }

    @Generated
    public String getMessage() {
        return this.message;
    }

    @Generated
    public Object getData() {
        return this.data;
    }

    @Generated
    public Long getTotalRecord() {
        return this.totalRecord;
    }

    @Generated
    public void setStatus(Boolean status) {
        this.status = status;
    }

    @Generated
    public void setSuccess(Boolean success) {
        this.success = success;
    }

    @Generated
    public void setMessage(String message) {
        this.message = message;
    }

    @Generated
    public void setData(Object data) {
        this.data = data;
    }

    @Generated
    public void setTotalRecord(Long totalRecord) {
        this.totalRecord = totalRecord;
    }

    @Generated
    public static class MethodResultBuilder {
        @Generated
        private Boolean status;
        @Generated
        private Boolean success;
        @Generated
        private String message;
        @Generated
        private Object data;
        @Generated
        private Long totalRecord;

        @Generated
        MethodResultBuilder() {
        }

        @Generated
        public MethodResultBuilder status(Boolean status) {
            this.status = status;
            return this;
        }

        @Generated
        public MethodResultBuilder success(Boolean success) {
            this.success = success;
            return this;
        }

        @Generated
        public MethodResultBuilder message(String message) {
            this.message = message;
            return this;
        }

        @Generated
        public MethodResultBuilder data(Object data) {
            this.data = data;
            return this;
        }

        @Generated
        public MethodResultBuilder totalRecord(Long totalRecord) {
            this.totalRecord = totalRecord;
            return this;
        }

        @Generated
        public MethodResult build() {
            return new MethodResult(this.status, this.success, this.message, this.data, this.totalRecord);
        }

        @Generated
        public String toString() {
            return "MethodResult.MethodResultBuilder(status=" + this.status + ", success=" + this.success + ", message=" + this.message + ", data=" + this.data + ", totalRecord=" + this.totalRecord + ")";
        }
    }
}
