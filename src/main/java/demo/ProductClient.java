package demo;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import jakarta.ws.rs.core.GenericType;
import reactor.core.publisher.Flux;
//import jakarta.ws.rs.core.MediaType;
import reactor.core.publisher.Mono;

//import org.apache.cxf.jaxrs.client.WebClient;

//import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;
import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.util.UriBuilder;
import org.springframework.http.MediaType;

public class ProductClient {
    public List<IProductImpl> getAllProducts(String nameOfProductCategory) {
//    	String address = "http://localhost:8080/cxf/rest/api/fetch/allproductsofspecificcategory";
//    	JacksonJsonProvider provider = new JacksonJsonProvider();
//    	WebClient client = WebClient.create(address, Collections.singletonList(provider));
//    	client.path("/{nameOfProductCategory}", nameOfProductCategory);
//    	client.accept(MediaType.APPLICATION_JSON);
//    	Collection<IProductImpl> products = client.get(new GenericType<Collection<IProductImpl>>() {});
//    	return (List<IProductImpl>) products;
    	String address = "http://localhost:8080/cxf/rest/api/fetch/allproductsofspecificcategory";
    	WebClient client = WebClient.create(address);
    	Flux<IProductImpl> result = client.get()
		.uri("/{nameOfProductCategory}", nameOfProductCategory)
		.accept(MediaType.APPLICATION_JSON)
		.retrieve()
		.bodyToFlux(IProductImpl.class);
//        Convert Mono<IProductImpl> to List<IProductImpl>
        System.out.println("hiencaohiencaohiencao" + result);
//        List<IProductImpl> productList = Collections.singletonList(result.block());
        List<IProductImpl> productList = result.collectList().block();
//		Print the result
		return productList;
    }
}
