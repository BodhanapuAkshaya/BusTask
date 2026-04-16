package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.demo.model.Reservation;
import com.demo.model.User;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
List<Reservation> findByBusBusId(Long busId);
List<Reservation> findByUser(User user);


}