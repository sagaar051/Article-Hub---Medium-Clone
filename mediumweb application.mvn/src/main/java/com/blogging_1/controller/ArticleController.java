	package com.blogging_1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.blogging_1.model.UserModel;
import com.blogging_1.model.Visibility;
import com.blogging_1.service.ArticleService;
import com.blogging_1.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/articles")
public class ArticleController {
	
	@Autowired
	private ArticleService articleService;

	@Autowired
	private UserService userService;
	
	 @GetMapping("/create")
	    public String showCreateForm(Model model, HttpSession session) {
		 UserModel loggedUser = (UserModel) session.getAttribute("loggedUser");

	        if (loggedUser == null) {
	            loggedUser = userService.getUserById(1L).orElse(null);
	        }

	        model.addAttribute("articles", articleService.getVisibleArticles(loggedUser));
	        return "medium";
	    }
//	@PostMapping("/create")
//	public String createArticle(@RequestParam String title, @RequestParam String content, @RequestParam Long userId) {
//	    UserModel author = userService.getUserById(userId).orElse(null);
//	    if (author != null) {
//	    	System.out.println("author is not empty");
//	        articleService.createArticle(title, content, author);
//	    }
//	    return "redirect:/articles";
//	}
	 
	  @PostMapping("/create")
	    public String createArticle(@RequestParam String title,
	                                @RequestParam String content,
	                                @RequestParam Visibility visibility,
	                                HttpSession session) {

	        UserModel author = (UserModel) session.getAttribute("loggedUser");

	        // If no logged user in session, fallback to user with ID 1
	        if (author == null) {
	            author = userService.getUserById(1L).orElse(null); // make sure user ID 1 exists
	        }

	        if (author != null) {
	            articleService.createArticle(title, content, visibility, author);
	        }

	        // Redirect to GET to reload page and show articles
	        return "redirect:/articles/create";
	    }


	  @GetMapping("/view")
	  public String viewArticles(Model model, HttpSession session) {

	      UserModel loggedUser = (UserModel) session.getAttribute("loggedUser");

	      if (loggedUser == null) {
	          loggedUser = userService.getUserById(1L).orElse(null);
	      }

	      model.addAttribute("articles", articleService.getVisibleArticles(loggedUser));

	      return "viewArticles";
	  }

	  @GetMapping("/delete")
	    public String showDeletePage() {
	        return "deleteArticle";
	    }

	  @PostMapping("/articles/delete")
	  public String deleteArticle(@RequestParam Long id) {
	      System.out.println("Deleting ID: " + id);  // debug
	      articleService.deleteArticle(id);
	      return "redirect:/articles/create";
	  }

}
