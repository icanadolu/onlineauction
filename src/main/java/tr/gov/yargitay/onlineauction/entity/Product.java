package tr.gov.yargitay.onlineauction.entity;

import org.apache.commons.codec.binary.Base64;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name="products")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private String description;
	private byte[] photo;
	
	  public String photoBase64() {
	        return Base64.encodeBase64String(this.photo);
	    }
	
	

}
