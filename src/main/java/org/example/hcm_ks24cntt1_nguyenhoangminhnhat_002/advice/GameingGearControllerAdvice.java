package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.advice;

import lombok.extern.slf4j.Slf4j;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.exception.GamingGearNotFound;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.exception.GamingGearValidation;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.response.ApiDTOResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.TreeMap;

@RestControllerAdvice
@Slf4j
public class GameingGearControllerAdvice {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDTOResponse<Map<String, String>>> handlMethodArgumentNotValid (MethodArgumentNotValidException ex) {
        Map<String, String> errors = new TreeMap<>();
//        for (FieldError fieldError = ex.getFieldError()){
//            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
//        }
        log.warn("Lỗi: {}", errors);
        return new ResponseEntity<>(new ApiDTOResponse<>(
                false,
                "Lỗi Validate!",
                null,
                errors,
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(GamingGearValidation.class)
    public ResponseEntity<ApiDTOResponse<String>> handlValidation (GamingGearValidation ex) {
        log.warn("Lỗi: {}", ex.getLocalizedMessage());
        return new ResponseEntity<>(new ApiDTOResponse<>(
                false,
                "Lỗi Validate!",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.BAD_REQUEST
        ), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GamingGearNotFound.class)
    public ResponseEntity<ApiDTOResponse<String>> handlNotFound (GamingGearNotFound ex) {
        log.warn("Lỗi: {}", ex.getLocalizedMessage());
        return new ResponseEntity<>(new ApiDTOResponse<>(
                false,
                "Lỗi không tìm thấy phòng!",
                null,
                ex.getLocalizedMessage(),
                HttpStatus.NOT_FOUND
        ), HttpStatus.NOT_FOUND);
    }
}
