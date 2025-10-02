package graphQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import graphQL.entity.Category;

public interface CateRepo extends JpaRepository<Category, Long> {

}
