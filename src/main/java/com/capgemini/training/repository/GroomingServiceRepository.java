//package com.capgemini.training.repository;
//
//
//
//import com.capgemini.training.entity.*;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface GroomingServiceRepository extends JpaRepository<GroomingService, Integer> {
//}

package com.capgemini.training.repository;

import com.capgemini.training.entity.GroomingService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroomingServiceRepository extends JpaRepository<GroomingService, Integer> {

    // ✅ ADD THIS
    List<GroomingService> findByAvailable(boolean available);
}