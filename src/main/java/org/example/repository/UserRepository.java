package org.example.repository;

import jakarta.persistence.EntityManager;
import org.example.User;
import org.example.repository.impl.GenericRepositoryImpl;

public class UserRepository extends GenericRepositoryImpl<User, Long> {
    public UserRepository(EntityManager em) { super(em, User.class); }
}
