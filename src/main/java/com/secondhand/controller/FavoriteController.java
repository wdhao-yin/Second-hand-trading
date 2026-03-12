package com.secondhand.controller;

import com.secondhand.common.Result;
import com.secondhand.entity.Favorite;
import com.secondhand.service.FavoriteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @PostMapping
    public Result<Favorite> addFavorite(@RequestParam Long userId, @RequestParam Long productId) {
        return Result.success(favoriteService.addFavorite(userId, productId));
    }

    @DeleteMapping
    public Result<Void> removeFavorite(@RequestParam Long userId, @RequestParam Long productId) {
        favoriteService.removeFavorite(userId, productId);
        return Result.success();
    }

    @GetMapping("/user/{userId}")
    public Result<List<Favorite>> getUserFavorites(@PathVariable Long userId) {
        return Result.success(favoriteService.getUserFavorites(userId));
    }

    @GetMapping("/check")
    public Result<Boolean> isFavorite(@RequestParam Long userId, @RequestParam Long productId) {
        return Result.success(favoriteService.isFavorite(userId, productId));
    }
}
