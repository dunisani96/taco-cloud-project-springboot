package com.dunisani.taco.Repos;

import com.dunisani.taco.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface OrderRepository extends CrudRepository<Order,Long> {

    List<Order> findByZip(String zip);
    List<Order> readOrderByZipAndPlacedAtBetween(String zip, Date startDate, Date endDate);

}
