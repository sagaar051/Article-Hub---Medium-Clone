package com.blogging_1.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blogging_1.model.ArticleModel;
import com.blogging_1.model.UserModel;
import com.blogging_1.model.Visibility;
@Repository
public interface ArticleRepository extends JpaRepository<ArticleModel, Long>{
    // Public articles visible to everyone
    List<ArticleModel> findByVisibility(Visibility visibility);

    // Private articles only visible to author
    List<ArticleModel> findByAuthor(UserModel author);

    // Load ALL visible articles for a user
    List<ArticleModel> findByVisibilityOrAuthor(Visibility visibility, UserModel author);

}
