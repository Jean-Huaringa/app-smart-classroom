package com.zisco.app.smart.classroom.validator;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.model.User;
import com.zisco.app.smart.classroom.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@AllArgsConstructor
public class UserValidatorService {

    private final UserRepository repository;

    public Mono<Void> validateUnique(String code) {
        return repository.getByCode(code)
                .flatMap(existing ->
                        Mono.<Void>error(new RuntimeException("name already exists"))
                )
                .switchIfEmpty(Mono.empty());
    }

    public Mono<Void> validateData(User app) {
        if (app.getName() == null) {
            return Mono.error(new RuntimeException("The id_subcategory cannot be empty"));
        }
        return Mono.empty();
    }

    public Boolean parseBoolean(String value) {
        if (value == null) return null;
        if (value.equalsIgnoreCase("true")) return true;
        if (value.equalsIgnoreCase("false")) return false;
        return null;
    }

    public Mono<User> findByIdOrError(Long id, String firebaseUID) {
        return repository.getById(id, firebaseUID)
                .switchIfEmpty(Mono.error(new RuntimeException("id_store not found")));
    }


    public Mono<User> findByCodeAndPasswordOrError(String code, String password) {
        return repository.getByCodeAndPassword(code, password)
                .switchIfEmpty(Mono.error(new RuntimeException("id_store not found")));
    }

    public <T> Mono<PaginatedResponse<T>> zipToPaginated(Mono<List<T>> data, Mono<Long> total, int page, int size) {
        return Mono.zip(data, total)
                .map(tuple -> new PaginatedResponse<>(
                        tuple.getT1(),
                        page,
                        size,
                        tuple.getT2()
                ));
    }

}
