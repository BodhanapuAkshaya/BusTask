package com.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.Bus;

public interface BusRepository extends JpaRepository<Bus, Long>{
//	List<Bus> findByRouteFromAndRouteRouteTo(String routeFrom, String routeTo);
	List<Bus> findByRouteRouteFromAndRouteRouteTo(String from, String to);
}
