package org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.exception.GamingGearNotFound;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.mapper.GamingGearMapper;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.dto.request.GamingGearDTORequest;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.model.entity.GamingGear;
import org.example.hcm_ks24cntt1_nguyenhoangminhnhat_002.repository.GamingGearRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class GamingGearServiceImpl implements GamingGearService{

    private GamingGearRepository gamingGearRepository;
    private GamingGearMapper gamingGearMapper;

    @Override
    public List<GamingGearDTORequest> getGears() {
        List<GamingGear> list = gamingGearRepository.findAll();
        return list.stream().map(gamingGearMapper::ormGamingGear).toList();
    }

    @Override
    public Page<GamingGearDTORequest> getGearsPages(Integer page, Integer pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        Page<GamingGear> list = gamingGearRepository.findAll(pageable);
        List<GamingGear> content = list.getContent();
        List<GamingGearDTORequest> result = content.stream().map(gamingGearMapper::ormGamingGear).toList();
        return new PageImpl<>(
                result, list.getPageable(), list.getTotalElements()
        );
    }

    @Override
    public GamingGearDTORequest insertGear(GamingGearDTORequest gamingGearDTORequest) {
        GamingGear gamingGear = gamingGearMapper.dtoToMapper(gamingGearDTORequest);
        GamingGear result = gamingGearRepository.save(gamingGear);
        return gamingGearMapper.ormGamingGear(result);
    }

    @Override
    public GamingGearDTORequest updateGear(Long id, GamingGearDTORequest gamingGearDTORequest) {
        gamingGearRepository.findById(id).orElseThrow(new GamingGearNotFound());
        GamingGear gamingGear = gamingGearMapper.dtoToMapper(gamingGearDTORequest);
        gamingGear.setId(id);
        GamingGear result = gamingGearRepository.save(gamingGear);
        return gamingGearMapper.ormGamingGear(result);
    }

    @Override
    public GamingGearDTORequest updatePartialGear(Long id, GamingGearDTORequest gamingGearDTORequest) {
        GamingGear gamingGear = gamingGearRepository.findById(id).orElseThrow(new GamingGearNotFound());
        if (gamingGearDTORequest.getProductName()!= null) {
            gamingGear.setProductName(gamingGearDTORequest.getProductName());
        }
        if (gamingGearDTORequest.getType()!= null) {
            gamingGear.setType(gamingGearDTORequest.getType());
        }
        if (gamingGearDTORequest.getPrice()!= null) {
            gamingGear.setPrice(gamingGearDTORequest.getPrice());
        }
        if (gamingGearDTORequest.getIsDeleted()!= null) {
            gamingGear.setIsDeleted(gamingGearDTORequest.getIsDeleted());
        }
        if (gamingGearDTORequest.getSerialCode()!= null) {
            gamingGear.setSerialCode(gamingGearDTORequest.getSerialCode());
        }
        GamingGear result = gamingGearRepository.save(gamingGear);
        return gamingGearMapper.ormGamingGear(result);
    }

    @Override
    public GamingGearDTORequest deleteGear(Long id) {
        GamingGear gamingGear = gamingGearRepository.findById(id).orElseThrow(new GamingGearNotFound());
        gamingGear.setIsDeleted(true);
        GamingGear result = gamingGearRepository.save(gamingGear);
        return gamingGearMapper.ormGamingGear(result);
    }
}
