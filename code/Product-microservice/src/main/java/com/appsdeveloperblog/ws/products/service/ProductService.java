package com.appsdeveloperblog.ws.products.service;

import com.appsdeveloperblog.ws.products.model.CreateProductRestModel;

import java.util.concurrent.ExecutionException;

public interface ProductService {

    String createProduct(CreateProductRestModel product) throws ExecutionException, InterruptedException;
}
