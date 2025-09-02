package by.ibs.ws2.productMicroservice.service;

import by.ibs.ws2.productMicroservice.service.dto.CreateProductDto;

public interface ProductService {

    String createProduct(CreateProductDto createProductDto);
}
