package in.keen.DAO;

import java.util.List;

import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.stereotype.Repository;

import in.keen.Entity.User;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class UserDAO {
	private HibernateTemplate template;

	public UserDAO(HibernateTemplate template) {
	    this.template = template;
	}
	
	@Transactional
	public int insertUser(User user) {
		Integer result = (Integer) this.template.save(user);
		return result;
	}
	
	public User getUserById(int id) {
		User user = this.template.get(User.class, id);
		return user;
	}
	
	public List<User> getAllUser(){
		List<User> list = this.template.loadAll(User.class);
		return list;
	}
	
	@Transactional
	public void updateUser(User user) {
		 this.template.update(user);
		
	}
	
	@Transactional
	public void deleteUser(int id) {
		User user = this.template.get(User.class, id);
		this.template.delete(user);
	}
}
