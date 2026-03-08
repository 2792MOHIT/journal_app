package in.arya.journalApp.repository;

import in.arya.journalApp.entity.JournalEntry;
import in.arya.journalApp.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUsername(String username);
    boolean deleteByUsername(String username);
}
