package product.manage.mangP.services;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import product.manage.mangP.dtos.ProductDTO;
import product.manage.mangP.repositories.ProductRepository;

@Service
@AllArgsConstructor
public class ProductService{
    private ProductRepository productRepository;
 public List<ProductDTO> getAllProducts(){
        return productRepository.findAll().stream()
            .map(product -> {
                ProductDTO dto = new ProductDTO();
                dto.setId(product.getId());
                dto.setName(product.getName());
                dto.setPrice(product.getPrice());
                return dto;
            })
            .toList();
    }
 }
