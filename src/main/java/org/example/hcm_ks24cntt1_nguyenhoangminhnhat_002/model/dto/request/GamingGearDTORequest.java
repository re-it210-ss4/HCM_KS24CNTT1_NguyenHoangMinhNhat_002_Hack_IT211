package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.entity.GamingGearType;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class GamingGearDTORequest {
    @NotNull(message = "Tên sản phẩm không được để trống!")
    private String productName;

    @NotNull(message = "Không được để trống!")
    private String serialCode;

    @NotNull
    @Min(value = 1, message = "Giá không được để trống và phải ít nhất từ 1!")
    private Double price;

    @NotNull
    private GamingGearType type;

    @NotNull
    private Boolean isDeleted;
}
