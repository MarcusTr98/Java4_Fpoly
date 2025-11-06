package dao;

import entity.UserEntity;

public interface UserDAO extends DAO<UserEntity, String> {
	UserEntity findByEmail(String email);
}
