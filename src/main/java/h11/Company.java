package h11;

import org.tudalgo.algoutils.student.annotation.DoNotTouch;
import org.tudalgo.algoutils.student.annotation.StudentImplementationRequired;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

import static org.tudalgo.algoutils.student.Student.crash;

/**
 * A {@link Company} manages a list of {@link Department}s and a list of {@link Warehouse}s and provides
 * methods to query information about them.
 *
 * @param departments The departments of this company.
 * @param warehouses  The warehouses of this company.
 */
public record Company(@DoNotTouch List<Department> departments, @DoNotTouch List<Warehouse> warehouses) {

    /**
     * Creates a new {@link Company} with the given departments and warehouses.
     *
     * @param departments the departments
     * @param warehouses  the warehouses
     */
    @DoNotTouch
    public Company {
    }

    @StudentImplementationRequired
    public List<Employee> getListOfAllEmployee() {
        return this.departments().stream().flatMap(department -> department.employees().stream()).toList();    }

    @StudentImplementationRequired
    public long getQuantityOfProduct(Product product) {
        return this.warehouses().stream().flatMap(warehouse -> warehouse.getProducts(product1 -> product1.equals(product)).stream()).mapToInt(Product::quantity).sum();
    }

    @StudentImplementationRequired
    public List<String> getFilteredProductNames(List<Predicate<Product>> predicates) {
        return this.warehouses().stream().flatMap(warehouse -> warehouse.getProducts().stream()).filter(product -> predicates.stream().allMatch(predicate -> predicate.test(product))).map(Product::name).toList();
    }

    @StudentImplementationRequired
    public List<Product> priceRange(double low, double high) {
        return this.warehouses().stream().flatMap(warehouse -> warehouse.getProducts().stream()).filter(product -> product.price() <= high && product.price() >= low).sorted(Comparator.comparing(Product::price)).toList();
    }

    @StudentImplementationRequired
    public List<String> getEmployeesSortedByName() {
        return this.departments().stream().flatMap(department -> department.employees().stream()).map(Employee::getName).map(nameSurname -> nameSurname.split(" ")[1] + ", " + nameSurname.split(" ")[0]).sorted().toList();
    }

    @StudentImplementationRequired
    public List<String> getAllProductsByType(ProductType type, int numberOfProducts) {
        return this.warehouses().stream().flatMap(warehouse -> warehouse.getProducts().stream()).filter(product -> product.type().equals(type)).sorted(Comparator.comparing(Product::price).reversed()).limit(numberOfProducts).map(product -> product.name() + ": " + product.price()).toList();
    }

    @Override
    public List<Department> departments() {
        return departments;
    }

    @Override
    public List<Warehouse> warehouses() {
        return warehouses;
    }
}
