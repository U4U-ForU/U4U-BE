package com.ufu.domain.item.service;

import com.ufu.domain.item.domain.Item;
import com.ufu.domain.item.exception.ItemNotFoundException;
import com.ufu.domain.item.presentation.dto.response.AdminItemDetailResponse;
import com.ufu.domain.item.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class GetAdminItemDetailService {
    private final ItemRepository itemRepository;

    @Transactional(readOnly = true)
    public AdminItemDetailResponse execute(String itemId) {
        Item item = itemRepository.findWithCreatorByItemId(itemId)
                .orElseThrow(() -> ItemNotFoundException.EXCEPTION);

        return new AdminItemDetailResponse(item);
    }
}
