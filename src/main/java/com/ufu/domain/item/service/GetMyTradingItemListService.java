package com.ufu.domain.item.service;

import com.ufu.domain.item.presentation.dto.response.MyTradingItemResponse;
import com.ufu.domain.item.repository.UserItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GetMyTradingItemListService {
    private final UserItemRepository userItemRepository;

    @Transactional(readOnly = true)
    public List<MyTradingItemResponse> execute(Long userId) {
        return userItemRepository.findAllTradingByUserId(userId)
                .stream()
                .map(MyTradingItemResponse::new)
                .toList();
    }
}
