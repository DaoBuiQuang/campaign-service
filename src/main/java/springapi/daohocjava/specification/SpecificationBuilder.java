package springapi.daohocjava.specification;

import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Author: vietdung (buivietdung1311@gmail.com)
 **/

public class SpecificationBuilder<T> {

    private final List<Specification<T>> specifications = new ArrayList<>();

    @SuppressWarnings("unchecked")
    private <Y> Path<Y> buildPath(Root<T> root, String key) {
        String[] parts = key.split("\\.");
        Path<?> path = root;
        for (String part : parts) {
            path = path.get(part);
        }
        return (Path<Y>) path;
    }

    public SpecificationBuilder<T> withEqual(String key, Object value) {
        if (value != null)
            specifications.add((root, query, criteriaBuilder) ->
                    criteriaBuilder.equal(buildPath(root, key), value));

        return this;
    }

    public SpecificationBuilder<T> withLike(String key, String value) {
        if (StringUtils.hasText(value))
            specifications.add((root, query, criteriaBuilder) -> {
                Path<?> path = buildPath(root, key);
                Expression<String> stringPath = path.as(String.class);
                return criteriaBuilder.like(stringPath, "%" + value + "%");
            });

        return this;
    }

    public <Y extends Comparable<? super Y>> SpecificationBuilder<T> withGreaterThanOrEqualTo(String key, Y value) {
        if (value != null)
            specifications.add((root, query, criteriaBuilder) ->
                    criteriaBuilder.greaterThanOrEqualTo(buildPath(root, key), value));

        return this;
    }

    public <Y extends Comparable<? super Y>> SpecificationBuilder<T> withLessThanOrEqualTo(String key, Y value) {
        if (value != null)
            specifications.add((root, query, criteriaBuilder) ->
                    criteriaBuilder.lessThanOrEqualTo(buildPath(root, key), value));
        return this;
    }

    public SpecificationBuilder<T> withIn(String key, Collection<?> values) {
        if (values != null && !values.isEmpty())
            specifications.add((root, query, criteriaBuilder) -> buildPath(root, key).in(values));
        return this;
    }

    @SafeVarargs
    public final SpecificationBuilder<T> withOrGroup(Specification<T>... orSpecifications) {
        if (orSpecifications != null && orSpecifications.length > 0) {
            Arrays.stream(orSpecifications)
                    .filter(Objects::nonNull)
                    .reduce(Specification::or).ifPresent(specifications::add);
        }
        return this;
    }

    public Specification<T> build() {
        return specifications.stream()
                .reduce(Specification::and)
                .orElse(null);
    }

    public SpecificationBuilder<T> withYearEqual(String key, Integer year) {
        if (year != null) {
            LocalDateTime start = LocalDateTime.of(year, 1, 1, 0, 0);
            LocalDateTime end = LocalDateTime.of(year, 12, 31, 23, 59, 59);
            specifications.add((root, query, cb) ->
                    cb.between(buildPath(root, key), start, end));
        }
        return this;
    }

    public SpecificationBuilder<T> withJoinIn(String joinKey, String nestedField, Collection<?> values) {
        if (values != null && !values.isEmpty()) {
            specifications.add((root, query, cb) -> {
                Join<Object, Object> join = root.join(joinKey, JoinType.INNER);
                String[] parts = nestedField.split("\\.");
                Path<?> path = join;
                for (String part : parts) {
                    path = path.get(part);
                }

                return path.in(values);
            });
        }
        return this;
    }

}
