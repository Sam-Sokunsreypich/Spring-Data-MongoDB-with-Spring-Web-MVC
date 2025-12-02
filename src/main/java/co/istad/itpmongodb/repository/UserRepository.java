package co.istad.itpmongodb.repository;

import co.istad.itpmongodb.domain.User;
import co.istad.itpmongodb.filter.FilterableRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String>, FilterableRepository<User> {
    Boolean existsUserByEmail(String email);
    Boolean existsUserByUsername(String username);

    @Query("{name:  {$eq: ?0}}")
    List<User> filterUserByName(String name);

    @Query("{ $and:  [{city: ?0},{age: {$lt:  ?1 }} ] }")
    List<User> filter(String city, Integer age);
}
