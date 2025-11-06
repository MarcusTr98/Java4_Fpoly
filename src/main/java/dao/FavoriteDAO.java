package dao;

import java.util.List;
import entity.FavoriteEntity;

public interface FavoriteDAO extends DAO<FavoriteEntity, Long> {
    List<FavoriteEntity> findByUserId(String userId);
}