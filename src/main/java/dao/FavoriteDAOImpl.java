package dao;

import java.util.List;
import entity.FavoriteEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import utils.XJPA;

public class FavoriteDAOImpl extends AbstractDAO<FavoriteEntity, Long> implements FavoriteDAO {

	public FavoriteDAOImpl() {
		super(FavoriteEntity.class);
	}

	// Tối ưu cho Bài 4: Override Tải tất cả Favorite, User, và Video liên quan
	// trong 1 câu query.
	@Override
	public List<FavoriteEntity> findAll() {
		EntityManager em = XJPA.getEntityManager();
		try {
			// Dùng JOIN FETCH để tránh N+1 query
			String jpql = "SELECT f FROM FavoriteEntity f JOIN FETCH f.user JOIN FETCH f.video";
			TypedQuery<FavoriteEntity> query = em.createQuery(jpql, FavoriteEntity.class);
			return query.getResultList();
		} finally {
			em.close();
		}
	}

	// Tối ưu cho Bài 3: Triển khai Tải User và Video của User đó trong 1 câu query.

	@Override
	public List<FavoriteEntity> findByUserId(String userId) {
		EntityManager em = XJPA.getEntityManager();
		try {
			// Dùng JOIN FETCH f.video để tránh N+1 khi lặp
			String jpql = "SELECT f FROM FavoriteEntity f JOIN FETCH f.video WHERE f.user.id = :userId";
			TypedQuery<FavoriteEntity> query = em.createQuery(jpql, FavoriteEntity.class);
			query.setParameter("userId", userId);
			return query.getResultList();
		} finally {
			em.close();
		}
	}
}