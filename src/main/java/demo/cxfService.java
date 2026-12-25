package demo;

import java.util.List;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

public interface cxfService {
	@GET
	@Path("/api/fetch/allcategories")
	@Produces("application/json")
	public List<IProductCategories> getAllCategories();
	
	@GET
	@Path("/api/fetch/allproductsofspecificcategory/{nameOfProductCategory}")
	@Produces("application/json")
	public List<IProduct> getAllProducts(@PathParam("nameOfProductCategory") String nameOfProductCategory);
	
	@GET
	@Path("/products/search/{nameOfProductCategory}")
	@Produces("application/json")
	@Consumes("application/json")
    public Response searchProducts(@PathParam("nameOfProductCategory") String nameOfProductCategory,
            @QueryParam("query") String query,
            @QueryParam("price_min") Double priceMin,
            @QueryParam("price_max") Double priceMax,
            @QueryParam("sort_by") String sortBy,
            @QueryParam("page") @DefaultValue("1") int page,
            @QueryParam("limit") @DefaultValue("10") int limit);
	
	@POST
	@Path("/api/create/order")
	@Produces("application/json")
	@Consumes("application/json")
    public Response createOrder(String orderRequest);
}
