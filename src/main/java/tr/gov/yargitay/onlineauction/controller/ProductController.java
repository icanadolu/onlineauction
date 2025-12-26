package tr.gov.yargitay.onlineauction.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import tr.gov.yargitay.onlineauction.entity.Product;
import tr.gov.yargitay.onlineauction.service.ProductService;

@Controller
@RequestMapping("products")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@GetMapping("/add")
	public String showForm(Model model) {
	model.addAttribute("product", new Product()  );
		return "product-add";
	}
	
	@PostMapping("/add")
	public String saveProduct(@ModelAttribute Product product,@RequestParam("file") MultipartFile file,RedirectAttributes redirectAttributes ) {
		try {
			productService.saveProduct(product, file);
			redirectAttributes.addFlashAttribute("message","Product saved successfully");
		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("message","Failed to save product");

		}
		
		return "redirect:/products";
	}

	@GetMapping
	public String listProducts(Model model) {
		model.addAttribute("products", productService.getAllProducts());
		return "product-list";
	}
	
	@GetMapping("/{id}")
	public String listProducts(Model model, @PathVariable("id") Integer id) {
		model.addAttribute("product", productService.getProductById(id));
		return "product-item";
	}
}
