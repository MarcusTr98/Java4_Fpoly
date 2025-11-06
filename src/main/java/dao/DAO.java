package dao;

import java.util.List;

/**
 * Interface DAO chung (Generic)
 * 
 * @param <T>  Kiểu thực thể (Entity Type, vd: User)
 * @param <ID> Kiểu của khóa chính (Primary Key Type, vd: String hoặc Long)
 */
public interface DAO<T, ID> {
	/**
	 * Tạo mới thực thể
	 * 
	 * @param entity Đối tượng thực thể cần tạo
	 * @return Đối tượng đã được quản lý (managed entity)
	 */
	T create(T entity); 

	/**
	 * Cập nhật thực thể
	 * 
	 * @param entity Đối tượng thực thể cần cập nhật
	 * @return Đối tượng đã được quản lý (managed entity)
	 */
	T update(T entity);

	/**
	 * Xóa thực thể dựa trên ID
	 * 
	 * @param id Khóa chính của thực thể cần xóa
	 */
	void deleteById(ID id); 

	/**
	 * Tìm thực thể dựa trên ID
	 * 
	 * @param id Khóa chính của thực thể cần tìm
	 * @return Thực thể tìm thấy hoặc null
	 */
	T findById(ID id); 

	/**
	 * Lấy danh sách tất cả thực thể
	 * 
	 * @return List các thực thể
	 */
	List<T> findAll();
}