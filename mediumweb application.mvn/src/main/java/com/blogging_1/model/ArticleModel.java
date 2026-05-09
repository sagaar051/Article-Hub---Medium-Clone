package com.blogging_1.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class ArticleModel {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    @Column(length = 500)
	    private String title;
	    @Column(length = 1000)
	    private String content;

	    @ManyToOne
	    @JoinColumn(name = "author_id")
	    private UserModel author;
	    
	    @Column
	    private LocalDateTime createdAt = LocalDateTime.now();
	    
	    @Enumerated(EnumType.STRING)
	    private Visibility visibility;
	    

	    public Visibility getVisibility() {
			return visibility;
		}

		public void setVisibility(Visibility visibility) {
			this.visibility = visibility;
		}

		public LocalDateTime getCreatedAt() {
	        return createdAt;
	    }

	    public void setCreatedAt(LocalDateTime createdAt) {
	        this.createdAt = createdAt;
	    }


		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getContent() {
			return content;
		}

		public void setContent(String content) {
			this.content = content;
		}

		public UserModel getAuthor() {
			return author;
		}

		public void setAuthor(UserModel author) {
			this.author = author;
		}
	    
	    

}
