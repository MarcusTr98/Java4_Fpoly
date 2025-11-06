package dao;

import entity.UserEntity;

// Kế thừa AbstractDAO và implement UserDAO
public class UserDAOImpl extends AbstractDAO<UserEntity, String> implements UserDAO {

	public UserDAOImpl() {
		super(UserEntity.class); // Bắt buộc gọi constructor cha
	}

	@Override
	public UserEntity findByEmail(String email) {
		// TODO Auto-generated method stub
		return null;
	}
}
// Chỉ cần implement phương thức riêng
//	@Override
//	public UserEntity findByEmail(String email) {
//		EntityManager em = XJPA.getEntityManager();
//		try {
//			String jpql = "SELECT o FROM UserEntity o WHERE o.email = :emailParam";
//			TypedQuery<UserEntity> query = em.createQuery(jpql, UserEntity.class);
//			query.setParameter("emailParam", email);
//			return query.getSingleResult();
//		} catch (jakarta.persistence.NoResultException e) {
//			return null;
//		} finally {
//			em.close();
//		}
//	}
