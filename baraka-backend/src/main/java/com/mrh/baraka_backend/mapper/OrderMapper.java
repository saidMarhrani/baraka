package com.mrh.baraka_backend.mapper;

import com.mrh.baraka_backend.entities.Order;
import com.mrh.baraka_backend.dto.OrderRequest;
import com.mrh.baraka_backend.dto.OrderResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "qrCodeIdentifier", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "totalPrice", ignore = true)
    @Mapping(target = "isDonation", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "basket.id", source = "basketId")
    Order toEntity(OrderRequest orderRequest);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "basketId", source = "basket.id")
    @Mapping(target = "basketTitle", source = "basket.title")
    OrderResponse toResponse(Order order);
}
