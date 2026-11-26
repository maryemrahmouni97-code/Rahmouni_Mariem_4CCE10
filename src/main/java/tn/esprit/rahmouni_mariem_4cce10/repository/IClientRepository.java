package tn.esprit.rahmouni_mariem_4cce10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.rahmouni_mariem_4cce10.domain.Client;

import java.time.LocalDate;
import java.util.List;

public interface IClientRepository extends JpaRepository<Client, Long> {

    @Query("SELECT client FROM Client client JOIN client.reservations res WHERE res.dateDebut BETWEEN :debut AND :fin")
    List<Client> findByReservations(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);
}