package tr.gov.yargitay.onlineauction.service.impl;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import tr.gov.yargitay.onlineauction.entity.Product;
import tr.gov.yargitay.onlineauction.repository.ProductRepository;
import tr.gov.yargitay.onlineauction.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService{
	
	@Autowired
	private ProductRepository productRepository;

	@Override
	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	@Override
	public void saveProduct(Product product, MultipartFile file) throws IOException {
		product.setPhoto(file.getBytes());
		productRepository.save(product);
		
	}

	@Override
	public Product getProductById(Integer id) {
		
		return productRepository.findById(id).orElseThrow();
	}

}
