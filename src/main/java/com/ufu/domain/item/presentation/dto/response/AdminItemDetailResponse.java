package com.ufu.domain.item.presentation.dto.response;

import com.ufu.domain.item.domain.Item;
import com.ufu.domain.item.domain.ItemStatus;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class AdminItemDetailResponse {
    private final String itemId;

    private final String name;

    private final String description;

    private final String imageUrl;

    private final ItemStatus status;

    private final String creatorLoginId;

    private final LocalDateTime approvedAt;

    public AdminItemDetailResponse(Item item) {
        this.itemId = item.getItemId();
        this.name = item.getName();
        this.description = item.getDescription();
        this.imageUrl = item.getImageUrl();
        this.status = item.getStatus();
        this.creatorLoginId = item.getCreator().getLoginId();
        this.approvedAt = item.getApprovedAt();
    }
}
