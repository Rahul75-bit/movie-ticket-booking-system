package com.rahul.util;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public class CustomQuerySpecification<T> implements Specification<T> {

    private final Map<String, Object> filters;

    private CustomQuerySpecification(Map<String, Object> filters) {
        this.filters = filters;
    }

    public static <T> CustomQuerySpecification<T> getInstance(Map<String, Object> filters) {
        return new CustomQuerySpecification<>(filters);
    }

    @Override
    public Predicate toPredicate(Root<T> root,
                                 CriteriaQuery<?> query,
                                 CriteriaBuilder criteriaBuilder) {

        List<Predicate> predicates = new ArrayList<>();

        if (filters != null) {
            for (Map.Entry<String, Object> entry : filters.entrySet()) {

                String field = entry.getKey();
                Object value = entry.getValue();

                if (value == null)
                    continue;

                if (value instanceof String str && !str.isBlank()) {
                    predicates.add(
                            criteriaBuilder.like(
                                    criteriaBuilder.lower(root.get(field)),
                                    "%" + str.toLowerCase() + "%"
                            )
                    );
                } else {
                    predicates.add(criteriaBuilder.equal(root.get(field), value));
                }
            }
        }

        return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
    }
}