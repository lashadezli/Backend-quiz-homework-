package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.DepartmentInfo;
import ge.ibsu.demo.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query("SELECT DISTINCT d FROM Department d JOIN FETCH d.employees")
    List<Department> findAllWithEmployees();

    @Query("SELECT new ge.ibsu.demo.dto.DepartmentInfo(" +
            "d.name, " +
            "CONCAT(m.firstName, ' ', m.lastName), " +
            "l.country.countryName, " +
            "l.city, " +
            "l.streetAddress) " +
            "FROM Department d " +
            "LEFT JOIN d.manager m " +
            "LEFT JOIN d.location l " +
            "LEFT JOIN l.country c " +
            "WHERE (:country IS NULL OR LOWER(c.countryName) LIKE LOWER(CONCAT('%', :country, '%'))) " +
            "AND (:city IS NULL OR LOWER(l.city) LIKE LOWER(CONCAT('%', :city, '%')))")
    List<DepartmentInfo> findDepartmentInfo(
            @Param("country") String country,
            @Param("city") String city
    );
}