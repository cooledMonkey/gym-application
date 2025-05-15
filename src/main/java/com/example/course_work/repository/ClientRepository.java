package com.example.course_work.repository;

import com.example.course_work.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long>{
    @Query("SELECT c FROM Client c " +
            "JOIN c.clubCard cc " +
            "WHERE cc.sessionsLeft = 0")
    List<Client> findClientsWithZeroSessions();
}
