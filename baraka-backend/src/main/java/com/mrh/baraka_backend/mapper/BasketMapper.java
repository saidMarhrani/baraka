package com.mrh.baraka_backend.mapper;

import com.mrh.baraka_backend.entities.Basket;
import com.mrh.baraka_backend.dto.BasketRequest;
import com.mrh.baraka_backend.dto.BasketResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BasketMapper {

    @Mapping(target = "merchantId", source = "merchant.id")
    @Mapping(target = "merchantName", source = "merchant.shopName")
    BasketResponse toResponse(Basket basket);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "merchant", ignore = true)
    Basket toEntity(BasketRequest basketRequest);
}
