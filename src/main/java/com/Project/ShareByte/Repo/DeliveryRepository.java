package com.Project.ShareByte.Repo;

import com.Project.ShareByte.models.Delivery;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DeliveryRepository extends MongoRepository<Delivery, String> {

}
