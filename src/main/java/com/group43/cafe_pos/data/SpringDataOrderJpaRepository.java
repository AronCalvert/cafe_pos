package com.group43.cafe_pos.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataOrderJpaRepository extends JpaRepository<OrderEntity, Long> 
{

}
