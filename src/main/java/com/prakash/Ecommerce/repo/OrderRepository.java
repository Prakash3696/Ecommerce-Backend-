package com.prakash.Ecommerce.repo;

import com.prakash.Ecommerce.model.Orders;
import com.prakash.Ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository  extends JpaRepository<Orders,Long>
{


    @Query("SELECT o from Orders o JOIN FETCH o.user")
    List<Orders> findAllOrdersWithUsers();

    static List<Orders> findByUser(User user) {
        return null;
    }
}

