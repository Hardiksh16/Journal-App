package net.engineeringdigest.repository;

import net.engineeringdigest.entity.JournalEntry;
import net.engineeringdigest.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository <User, ObjectId>{

    User findByUserName(String username);


    void deleteByUserName(String username);

}
