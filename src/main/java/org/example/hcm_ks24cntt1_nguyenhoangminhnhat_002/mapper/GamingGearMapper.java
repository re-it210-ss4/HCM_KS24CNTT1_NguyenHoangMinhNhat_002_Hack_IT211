package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.mapper;

import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.request.GamingGearDTORequest;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.entity.GamingGear;
import org.springframework.stereotype.Component;

@Component
public class GamingGearMapper {
    public GamingGear dtoToMapper (GamingGearDTORequest gamingGearDTORequest) {
        return GamingGearDTORequest.builder()
                .productName(gamingGearDTORequest.getProductName())
                .serialCode(gamingGearDTORequest.getSerialCode())
                .price(gamingGearDTORequest.getPrice())
                .type(gamingGearDTORequest.getType())
                .isDeleted(gamingGearDTORequest.getIsDeleted())
                .build();
    }

    public GamingGearDTORequest ormGamingGear (GamingGear gamingGear) {
        return GamingGearDTORequest.builder()
                .productName(gamingGear.getProductName())
                .serialCode(gamingGear.getSerialCode())
                .price(gamingGear.getPrice())
                .type(gamingGear.getType())
                .isDeleted(gamingGear.getIsDeleted())
                .build();
    }
}
