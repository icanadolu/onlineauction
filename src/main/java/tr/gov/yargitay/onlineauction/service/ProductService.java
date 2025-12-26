package tr.gov.yargitay.onlineauction.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import tr.gov.yargitay.onlineauction.entity.Product;

public interface ProductService {
	List<Product> getAllProducts();

	void saveProduct(Product product, MultipartFile file) throws IOException;

	Product getProductById(Integer id);
}
