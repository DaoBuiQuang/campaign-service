package springapi.daohocjava.model.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.Arrays;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PageDTO {
    Integer page;
    Integer size;
    String sortBy;
    Boolean isDesc;

    public Pageable getPageable(String defaultSortBy) {
        String sortByStr = (this.sortBy != null && !this.sortBy.isBlank()) ? this.sortBy : defaultSortBy;
        List<Sort.Order> orders = Arrays.stream(sortByStr.split(","))
                .map(field -> new Sort.Order(
                        (this.isDesc != null && this.isDesc) ? Sort.Direction.DESC : Sort.Direction.ASC,
                        field.trim()
                ))
                .toList();

        return PageRequest.of(this.page != null ? this.page : 0,
                this.size != null ? this.size : 10,
                (this.isDesc != null && this.isDesc) ? Sort.by(orders).descending() : Sort.by(orders).ascending());
    }

    public Pageable getPageable(String sortBy, Boolean isDesc) {
        return PageRequest.of(
                page != null ? page : 0,
                size != null ? size : 10,
                (Boolean.TRUE.equals(isDesc)
                        ? Sort.by(sortBy).descending()
                        : Sort.by(sortBy).ascending())
        );
    }

    public Pageable getPageable() {
        return PageRequest.of(getPage(), getSize());
    }

    public Integer getPage() {
        return page != null ? page : 0;
    }

    public Integer getSize() {
        return size != null ? size : 10;
    }
}
