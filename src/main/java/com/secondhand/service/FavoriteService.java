package com.secondhand.service;

import com.secondhand.entity.Favorite;
import com.secondhand.entity.Product;

import java.util.List;

public interface FavoriteService {
    
    Favorite addFavorite(Long userId, Long productId);
    
    void removeFavorite(Long userId, Long productId);
    
    List<Favorite> getUserFavorites(Long userId);
    
    boolean isFavorite(Long userId, Long productId);
}
