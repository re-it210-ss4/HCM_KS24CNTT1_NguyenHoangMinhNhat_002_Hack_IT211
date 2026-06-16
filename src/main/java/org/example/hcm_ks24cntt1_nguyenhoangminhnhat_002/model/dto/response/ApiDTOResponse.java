package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ApiDTOResponse <T>{
    private Boolean success;
    private String message;
    private T data;
    private T error;
    private HttpStatus httpStatus;

}
