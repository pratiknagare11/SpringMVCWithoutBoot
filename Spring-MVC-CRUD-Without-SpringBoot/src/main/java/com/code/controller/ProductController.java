package com.code.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.code.dao.ProductDAO;
import com.code.model.Product;

@Controller
@RequestMapping("/products")
public class ProductController {
	@Autowired
	ProductDAO productdao;
	@GetMapping
	public String list(Model model) {
		model.addAttribute("products", productdao.getAllProducts());
		return "list";
		
	}
	
	@GetMapping("/add")
    public String showAdd(Model model) {
        model.addAttribute("product", new Product());
        return "add";
    }
	
	@PostMapping("/add")
	 public String doAdd(@ModelAttribute("product") Product product) {
        productdao.saveProduct(product);
        return "redirect:/products";
    }
}
