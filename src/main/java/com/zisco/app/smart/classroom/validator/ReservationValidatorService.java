package com.zisco.app.smart.classroom.validator;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.model.Reservation;
import com.zisco.app.smart.classroom.repository.ReservationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@AllArgsConstructor
public class ReservationValidatorService {
    private final ReservationRepository repository;

    public Mono<Void> validateData(Reservation app) {
        if (app.getClassroomId() == null) {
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

    public Mono<Reservation> findByIdOrError(Long id) {
        return repository.getById(id)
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
