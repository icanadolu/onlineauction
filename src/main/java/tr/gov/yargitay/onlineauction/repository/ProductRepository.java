package tr.gov.yargitay.onlineauction.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tr.gov.yargitay.onlineauction.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
