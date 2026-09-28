package cput.ac.za.service;

import cput.ac.za.domain.User;

public interface IUserService extends IService<User,Long>{

    User login(String username, String password);
}
