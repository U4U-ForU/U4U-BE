package com.ufu.domain.item.presentation.dto.response;

import com.ufu.domain.item.domain.UserItem;
import lombok.Getter;

@Getter
public class MyTradingItemResponse {
    private final String itemId;

    private final String name;

    private final String imageUrl;

    private final int reservedQuantity;

    public MyTradingItemResponse(UserItem userItem) {
        this.itemId = userItem.getItem().getItemId();
        this.name = userItem.getItem().getName();
        this.imageUrl = userItem.getItem().getImageUrl();
        this.reservedQuantity = userItem.getReservedQuantity();
    }
}
