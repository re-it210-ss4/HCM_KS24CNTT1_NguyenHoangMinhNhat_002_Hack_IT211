package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.request.GamingGearDTORequest;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.response.ApiDTOResponse;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.service.impl.GamingGearService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/gears")
@RequiredArgsConstructor
public class GamingGearController {

    private GamingGearService gamingGearService;

    // lay tat ca ko phan trang
    @GetMapping
    public ResponseEntity<ApiDTOResponse<List<GamingGearDTORequest>>> getGears() {
        return new ResponseEntity<>(new ApiDTOResponse<> (
                true,
                "Lấy toàn bộ danh sách thành công",
                gamingGearService.getGears(),
                null,
                HttpStatus.OK
        ),      HttpStatus.OK);
    }

    // lay tat ca theo phan trang
    @GetMapping("/pagination")
    public ResponseEntity<ApiDTOResponse<Page<GamingGearDTORequest>>> getGearsPages(@RequestParam(name = "page", defaultValue = "1") Integer page){
        Integer pageSize = 5;
        return new ResponseEntity<>(new ApiDTOResponse<> (
                true,
                "Lấy toàn bộ danh sách thành công",
                gamingGearService.getGearsPages(page -1, pageSize ),
                null,
                HttpStatus.OK
        ),      HttpStatus.OK);
    }

    //them moi
    @PostMapping
    public ResponseEntity<ApiDTOResponse<GamingGearDTORequest>> insertGear(@Valid @RequestBody GamingGearDTORequest gamingGearDTORequest){
        return new ResponseEntity<>(new ApiDTOResponse<> (
                true,
                "Thêm thành công",
                gamingGearService.insertGear(gamingGearDTORequest),
                null,
                HttpStatus.CREATED
        ),      HttpStatus.CREATED);
    }

    // sua toan bo
    @PutMapping("/{id}")
    public ResponseEntity<ApiDTOResponse<GamingGearDTORequest>> updateGear(@PathVariable Long id, @Valid @RequestBody GamingGearDTORequest gamingGearDTORequest){
        return new ResponseEntity<>(new ApiDTOResponse<> (
                true,
                "Sửa thành công",
                gamingGearService.updateGear(id, gamingGearDTORequest),
                null,
                HttpStatus.OK
        ),      HttpStatus.OK);
    }

    //sua 1 phan
    @PatchMapping("/{id}")
    public ResponseEntity<ApiDTOResponse<GamingGearDTORequest>> updatePartialGear(@PathVariable Long id, @RequestBody GamingGearDTORequest gamingGearDTORequest){
        return new ResponseEntity<>(new ApiDTOResponse<> (
                true,
                "Sửa thành công",
                gamingGearService.updatePartialGear(id, gamingGearDTORequest),
                null,
                HttpStatus.OK
        ),      HttpStatus.OK);
    }


    //xoa
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDTOResponse<GamingGearDTORequest>> updatePartialGear(@PathVariable Long id){
        return new ResponseEntity<>(new ApiDTOResponse<> (
                true,
                "Xóa thành công",
                gamingGearService.deleteGear(id),
                null,
                HttpStatus.OK
        ),      HttpStatus.OK);
    }
}
