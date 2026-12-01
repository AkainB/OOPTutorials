# Design Notes

## Tutorial 7: Repository layer and constructor injection (LO4)

**(a) Modularity:** I applied the Dependency Inversion Principle by having `ProductService` depend only on the `ProductRepository` interface (`src/main/java/com/example/tuteone/repository/ProductRepository.java`), so storage lives entirely in `InMemoryProductRepository` and the service holds business rules only, with no collection field.

**(b) Testability:** Because `ProductService` and `ProductController` now receive their dependencies through constructors instead of `@Autowired` fields, a test can create `new ProductService(fakeRepository)` with any `ProductRepository` it likes, which was impossible before when the service built its own `ArrayList` and the controller's field was set by reflection.

**(c) The swap test:** Moving to a database would mean adding one new class that implements `ProductRepository` (for example a `JdbcProductRepository`) and removing or demoting `InMemoryProductRepository`, while `ProductService.java` and `ProductController.java` would not change a single line, because neither of them names the concrete storage class.