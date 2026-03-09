package dev.java10x.service;
import jakarta.transaction.Transactional;
import dev.java10x.domain.UserModel;
import dev.java10x.producer.UserProducer;
import dev.java10x.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private final UserRepository userRepository;
    private final UserProducer userProducer;
    private final Logger log  = LoggerFactory.getLogger(UserService.class);

    public UserService(UserRepository userRepository, UserProducer userProducer) {
        this.userRepository = userRepository;
        this.userProducer = userProducer;
    }

    public List<UserModel> getAllUsers() {
        log.debug("Get All Users");
        return userRepository.findAll();
    }

    @Transactional
    public UserModel saveAndPublish(UserModel userModel) {
        log.debug("Save User: {}", userModel);
        userModel = userRepository.save(userModel);
        log.debug("Publish User: {}", userModel);
        userProducer.publishEvent(userModel);
        return userModel;
    }
}
