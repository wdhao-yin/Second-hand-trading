package com.secondhand.service.impl;

import com.secondhand.entity.Favorite;
import com.secondhand.exception.BusinessException;
import com.secondhand.repository.FavoriteRepository;
import com.secondhand.repository.ProductRepository;
import com.secondhand.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Favorite addFavorite(Long userId, Long productId) {
        if (favoriteRepository.existsByUserIdAndProductId(userId, productId)) {
            throw new BusinessException("已收藏该商品");
        }
        
        productRepository.findById(productId)
                .orElseThrow(() -> new BusinessException("商品不存在"));
        
        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setProductId(productId);
        return favoriteRepository.save(favorite);
    }

    @Override
    public void removeFavorite(Long userId, Long productId) {
        if (!favoriteRepository.existsByUserIdAndProductId(userId, productId)) {
            throw new BusinessException("未收藏该商品");
        }
        favoriteRepository.deleteByUserIdAndProductId(userId, productId);
    }

    @Override
    public List<Favorite> getUserFavorites(Long userId) {
        return favoriteRepository.findByUserId(userId);
    }

    @Override
    public boolean isFavorite(Long userId, Long productId) {
        return favoriteRepository.existsByUserIdAndProductId(userId, productId);
    }
}
