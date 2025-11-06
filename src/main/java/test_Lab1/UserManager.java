package test_Lab1;

import java.util.Iterator;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class UserManager {
	EntityManagerFactory factory = Persistence.createEntityManagerFactory("PolyOE");
	EntityManager em = factory.createEntityManager();

	public void findAll() {
		String jpql = "SELECT o FROM User o";
		TypedQuery<User> query = em.createQuery(jpql, User.class);
		List<User> list = query.getResultList();
		list.forEach(user -> {
			String fullname = user.getFullname();
			boolean admin = user.getAdmin();
			System.out.println(fullname + " : " + admin);
		});
	};

	public void findById() {
		User user = em.find(User.class, "admin01");
		String fullname = user.getFullname();
		boolean admin = user.getAdmin();
		System.out.println(fullname + " : " + admin);
	};

	public void create() {
		User user = new User("u008", "123", "Ngô Văn Tèo Em", "teoo@gmail.com", false);
		try {
			em.getTransaction().begin();
			em.persist(user);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			System.out.println("Lỗi create: " + e.getMessage());
		}
	};

	public void update() {
		User user = em.find(User.class, "u008");
		user.setFullname("Ngô Phương Anh");
		user.setEmail("phuonganh@gmail.com");
		try {
			em.getTransaction().begin();
			em.merge(user);
			em.getTransaction().commit();
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Lỗi update: " + e.getMessage());
		}
	};

	public void deleteById() {
		User user = em.find(User.class, "u001");
		try {
			em.getTransaction().begin();
			em.remove(user);
			em.getTransaction().commit();
		} catch (Exception e) {
			em.getTransaction().rollback();
			System.out.println("Lỗi deleteById: " + e.getMessage());
		}
	};

	public void findDK() {
		try {
			String jpql = "SELECT o FROM User o WHERE o.email LIKE :mail AND o.admin = false";
			List<User> list = em.createQuery(jpql, User.class).setParameter("mail", "%@gmail.com").getResultList();

			for (User u : list) {
				System.out.println(u.getId() + " - " + u.getFullname() + " - " + u.getEmail());
			}
		} catch (Exception e) {
			System.out.println("Lỗi Bài 3 - find theo điều kiện: " + e.getMessage());
		}
	};
	
	public void printPage() {
		try {
			int pageNo = 2;
			int pageSize = 5;
			String jpql = "SELECT o FROM User o ORDER BY o.id";
			List<User> list = em.createQuery(jpql, User.class).setFirstResult(pageNo*pageSize).setMaxResults(pageSize).getResultList();
			System.out.println("Bài 4 - Trang 3:");
			for (User u : list) {
				System.out.println(u.getId() + " - " + u.getFullname());
			}
		} catch (Exception e) {
			System.out.println("Lỗi Bài 4 - phân trang 5 phần tử: " + e.getMessage());
		}
	};
}
