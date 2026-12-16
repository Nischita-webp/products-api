(a) Modularity: ProductService depends on the ProductRepository 
interface and never on InMemoryProductRepository, so the controller, 
service and storage layers are separate classes with one job each.

(b) Testability: I can now create a ProductService in a test with 
new ProductService(fakeRepository), because the repository arrives 
through the constructor in ProductService.java, which was 
impossible with the old @Autowired field.

(c) The swap test: if I moved to a database I would add one new 
class implementing ProductRepository, and ProductService.java and 
ProductController.java would not change at all.