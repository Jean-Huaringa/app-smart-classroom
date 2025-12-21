package com.zisco.app.smart.classroom.common;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import reactor.core.publisher.Mono;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaginatedResponse<T> {

    private List<T> content;
    private int pageNumber;
    private int pageSize;
    private long totalElements;
    private int totalPages;
    private boolean last;

    public PaginatedResponse(List<T> content, int pageNumber, int pageSize, long totalElements) {
        this.content = content;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = (int) Math.ceil((double) totalElements / pageSize);
        this.last = pageNumber >= (totalPages - 1);
    }

    private <T> Mono<PaginatedResponse<T>> zipToPaginated(Mono<List<T>> data, Mono<Long> total, int page, int size) {
        return Mono.zip(data, total)
                .map(tuple -> new PaginatedResponse<>(
                        tuple.getT1(),
                        page,
                        size,
                        tuple.getT2()
                ));
    }


    // Getters y Setters
}
