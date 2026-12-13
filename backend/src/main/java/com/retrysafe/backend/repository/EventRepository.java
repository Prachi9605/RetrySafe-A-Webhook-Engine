
package com.retrysafe.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;       //JpaRepository provides ready-made database operation
import com.retrysafe.backend.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {

}
