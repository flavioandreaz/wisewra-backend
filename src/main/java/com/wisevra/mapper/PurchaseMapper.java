package com.wisevra.mapper;

import com.wisevra.domain.Purchase;
import com.wisevra.dto.PurchaseDTO;
import com.wisevra.response.PurchaseResponse;
import org.mapstruct.Mapper;


@Mapper
public interface PurchaseMapper {
    PurchaseDTO toDTO(Purchase purchase);
    Purchase toEntity(PurchaseDTO dto);
    PurchaseResponse toResponse(Purchase purchase);
}
