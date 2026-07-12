package school.sorokin.hibernatecore.springboottest.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import school.sorokin.hibernatecore.springboottest.exception.ConflictException;
import school.sorokin.hibernatecore.springboottest.exception.ResourceNotFoundException;
import school.sorokin.hibernatecore.springboottest.model.User;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    private final Logger log = LoggerFactory.getLogger(UserService.class);
    private final Map<Long, User> userMap;
    private Long idCounter;

    public UserService() {
        this.userMap = new HashMap<>();
        this.idCounter = 0L;
    }

    public User save(User user) {
        if (userMap.values().stream()
                .anyMatch(user1 -> user1.name().equals(user.name())))
            throw new ConflictException("Пользователь с таким именем существует");
        Long id = ++idCounter;
        User userCreated = new User(
                id,
                user.name(),
                user.orderList()
        );
        userMap.put(id, userCreated);
        log.info("Пользователь с id=%s создан: %s".formatted(id, userCreated));
        return userCreated;
    }

    public User findById(Long id) {
        if (!userMap.containsKey(id))
            throw new ResourceNotFoundException("Пользователь с id=%s не найден".formatted(id));
        User user = userMap.get(id);
        log.info("Запрос на получения пользователся с id=%s : %s".formatted(id, user));
        return user;
    }

    public List<User> findAll() {
        if (userMap.isEmpty()) throw new ResourceNotFoundException("Пользователей в базе нет");
        log.info("Запрос на получение всех пользователей");
        return userMap.values().stream().toList();
    }

    public void delete(Long id) {
        if (!userMap.containsKey(id))
            throw new ResourceNotFoundException("Пользователь с id=%s не найден".formatted(id));
        User user = userMap.get(id);
        if (!user.orderList().isEmpty()) throw new ConflictException("У пользователся есть активные заказы");
        log.info("Пользователь с id=%s удален: %s".formatted(id, userMap.get(id)));
        userMap.remove(id);
    }

    public User update(Long id, User userUpdate) {
        if (!userMap.containsKey(id))
            throw new ResourceNotFoundException("Пользователь с id=%s не найден".formatted(id));
        User user = new User(
                id,
                userUpdate.name(),
                userUpdate.orderList()
        );
        userMap.put(id, user);
        log.info("Пользователь с id=%s обновлен: %s".formatted(id, user));
        return user;
    }
}
