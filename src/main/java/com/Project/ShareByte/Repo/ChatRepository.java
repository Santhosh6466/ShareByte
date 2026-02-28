package com.Project.ShareByte.Repo;

import com.Project.ShareByte.models.ChatMessage;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatRepository extends MongoRepository<ChatMessage, String> {

    @Query("{ $or: [ { sender: ?0, receiver: ?1 }, { sender: ?1, receiver: ?0 } ] }")
    List<ChatMessage> findChatBetweenUsers(String user1, String user2, Sort sort);
}