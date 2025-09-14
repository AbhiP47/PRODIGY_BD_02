package com.CRUD.Service;

import com.CRUD.Model.User;
import com.CRUD.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository; // Assuming this now extends JpaRepository<User, Long>

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) { // Changed from UUID to Long
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
    }

    public User createUser(User user) {
        // No ID is passed in; the database generates it.
        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) { // Changed from UUID to Long
        User existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        existingUser.setName(userDetails.getName());
        existingUser.setEmail(userDetails.getEmail());
        existingUser.setAge(userDetails.getAge());

        return userRepository.save(existingUser);
    }

    public void deleteUser(Long id) { // Changed from UUID to Long
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User", "id", id);
        }
        userRepository.deleteById(id);
    }
}