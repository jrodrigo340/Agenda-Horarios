package digo.agenda_horarios.infrastructure.repository;

import digo.agenda_horarios.infrastructure.entity.Agendamento;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    // JpaRepository fornece CRUD automático
    Agendamento findByServiceAndDateTimeSchedulingBetween(String service, LocalDateTime startdatehours,
                                                          LocalDateTime enddatehours);
    // Remove agendamento por data e cliente
    @Transactional
    void deleteByDateTimeSchedulingAndClient(LocalDateTime dateTimeScheduling, String client);
    // Retorna todos os agendamentos dentro de um período
    List<Agendamento> findByDateTimeSchedulingBetween(LocalDateTime startdatehours, LocalDateTime enddatehours);
    // Busca um agendamento específico por data e cliente
    Agendamento findByDateTimeSchedulingAndClient(LocalDateTime dateTimeScheduling, String client);

}
