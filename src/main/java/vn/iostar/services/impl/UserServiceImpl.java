package vn.iostar.services.impl;

import vn.iostar.daos.UserDao;
import vn.iostar.daos.impl.UserDaoImpl;
import vn.iostar.models.UserModel;
import vn.iostar.services.UserService;

public class UserServiceImpl  implements UserService{

	UserDao userDao = new UserDaoImpl() ;
	@Override
	public UserModel findByUserName(String username) {
		
			
		return userDao.findByUserName(username);
	}


	@Override
	public UserModel login(String username, String password) {
		UserModel user = this.findByUserName(username);
		System.out.println(user);
		if(user !=null && password.equals(user.getPassWord()))
		{
			return user;
		}
		return user;
	}
	@Override
	public boolean register(String username, String password,
	String email, String fullname, String phone ) {
		if (userDao.checkExistUsername(username)) {
			return false;
		}
			long millis=System.currentTimeMillis();
			java.sql.Date date=new java.sql.Date(millis);
			userDao.insert(new UserModel(0,email, username, fullname,password,null,5,phone,date));
		return true;
	}
	public boolean checkExistEmail(String email) {
		return userDao.checkExistEmail(email);
		}
		public boolean checkExistUsername(String username) {
		return userDao.checkExistUsername(username);
		}
		@Override
		public boolean checkExistPhone(String phone) {
		return userDao.checkExistPhone(phone);
		}
		@Override
		public void insert(UserModel user) {
		userDao.insert(user);
		}
}