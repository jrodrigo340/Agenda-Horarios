package digo.agenda_horarios.services;

import digo.agenda_horarios.infrastructure.entity.Agendamento;
import digo.agenda_horarios.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service //Responsável pelas regras de negócio
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    // =========================
    // SALVAR AGENDAMENTO
    // =========================
    public Agendamento saveAgendamento(Agendamento agendamento) {

        // Define intervalo de 1 hora para validação de conflito
        LocalDateTime hourAgendamento = agendamento.getDateTimeScheduling();
        LocalDateTime hourFinal = hourAgendamento.plusHours(1);

        // Verifica se já existe agendamento nesse intervalo
        Agendamento agendado = agendamentoRepository.findByServiceAndDateTimeSchedulingBetween(agendamento.getService(),
                                                                                                hourAgendamento,hourFinal);
        // Impede duplicidade de horário
        if (Objects.nonNull(agendado)) {
            throw new RuntimeException("Horário já se encontra preenchido!");
        }
        // Salva no banco
        return agendamentoRepository.save(agendamento);
    }
    // =========================
    // DELETAR AGENDAMENTO
    // =========================
    public void deleteAgendamento(LocalDateTime dateTimeScheduling, String client) {
        agendamentoRepository.deleteByDateTimeSchedulingAndClient(dateTimeScheduling, client);
    }
    // =========================
    // BUSCAR AGENDAMENTOS DO DIA
    // =========================
    public List<Agendamento> searchAgendamentoDay(LocalDate date) {
        // Define início e fim do dia
        LocalDateTime firstHourDay = date.atStartOfDay();
        LocalDateTime finalHours = date.atTime(23, 59, 59);

        return agendamentoRepository.findByDateTimeSchedulingBetween(firstHourDay, finalHours);
    }
    // =========================
    // ALTERAR AGENDAMENTO
    // =========================
    public Agendamento changeAgendamento(Agendamento agendamento, String client, LocalDateTime dateTimeScheduling) {
        // Busca agendamento existente
        Agendamento agenda = agendamentoRepository.findByDateTimeSchedulingAndClient(dateTimeScheduling, client);
        // Valida se existe
        if (Objects.isNull(agenda)) {
            throw new RuntimeException("Horário não está preenchido!");
        }
        // Mantém o mesmo ID para atualizar
        agendamento.setId(agenda.getId());
        return agendamentoRepository.save(agendamento);
    }
}
