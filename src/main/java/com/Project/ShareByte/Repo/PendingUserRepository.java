package com.Project.ShareByte.Repo;

import com.Project.ShareByte.models.PendingUser;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PendingUserRepository extends MongoRepository<PendingUser, String> {

    Optional<PendingUser> findByEmail(String email);
}