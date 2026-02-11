package digo.agenda_horarios.controller;

import digo.agenda_horarios.infrastructure.entity.Agendamento;
import digo.agenda_horarios.services.AgendamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController // Define a classe como Controller REST (retorna JSON)
@RequestMapping("/agendamentos") // Endpoint base da API
@RequiredArgsConstructor // Lombok cria construtor com dependências finais

public class AgendamentoController {

    private final AgendamentoService agendamentoService; //Regras de negócios

    // =========================
    // CRIAR AGENDAMENTO (CREATE)
    // =========================
    @PostMapping
    public ResponseEntity<Agendamento> saveAgendamento(@RequestBody Agendamento agendamento){
        // Recebe JSON no corpo da requisição e salva no banco
        return ResponseEntity.accepted().body(agendamentoService.saveAgendamento(agendamento));
    }
    // =========================
    // DELETAR AGENDAMENTO (DELETE)
    // =========================
    @DeleteMapping
    public ResponseEntity<Void> deleteAgendamento(@RequestParam String client,
                                                  @RequestParam LocalDateTime dateTimeScheduling){
        // Remove agendamento pelo cliente + data
        agendamentoService.deleteAgendamento(dateTimeScheduling,  client);
        return ResponseEntity.noContent().build();
    }
    // =========================
    // BUSCAR AGENDAMENTOS POR DIA (READ)
    // =========================
    @GetMapping
    public ResponseEntity<List<Agendamento>> searchAgendamentoDay(@RequestParam LocalDate date){
        // Retorna todos os agendamentos do dia informado
        return ResponseEntity.ok().body(agendamentoService.searchAgendamentoDay(date));
    }
    // =========================
    // ATUALIZAR AGENDAMENTO (UPDATE)
    // =========================
    @PutMapping
    public ResponseEntity<Agendamento> changeAgendamento(@RequestBody Agendamento agendamento,
                                                         @RequestParam String client,
                                                         @RequestParam LocalDateTime dateTimeScheduling){

        // Atualiza um agendamento existente
        return ResponseEntity.accepted().body(agendamentoService.changeAgendamento(agendamento, client, dateTimeScheduling));

    }
}
