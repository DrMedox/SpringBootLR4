package ru.purgin.MyThirdTestAppSpringBoot.model;

import javax.validation.constraints.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Request {

    @NotBlank
    @Size(max = 32)
    private String uid;

    @NotBlank
    @Size(max = 32)
    private String operationUid;

    @NotNull
    private Systems systemName;

    @NotBlank
    private String systemTime;

    @NotBlank
    private String source;

    @NotNull
    @Min(1) @Max(100000)
    private Integer communicationId;

    @NotNull
    private Integer templateId;

    @NotNull
    private Integer productCode;

    @NotNull
    private Integer smsCode;

    @Override
    public String toString() {
        return "{" +
                "uid='" + uid + '\'' +
                ", operationUid='" + operationUid + '\'' +
                ", systemName=" + systemName +
                ", systemTime='" + systemTime + '\'' +
                ", source='" + source + '\'' +
                ", communicationId=" + communicationId +
                ", templateId=" + templateId +
                ", productCode=" + productCode +
                ", smsCode=" + smsCode +
                '}';
    }
}
