package digo.agenda_horarios.infrastructure.entity;

import jakarta.persistence.*;
import lombok .Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity // Define que a classe é uma entidade JPA
@Table(name = "agendamento")

public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String service;
    private String client;
    private String professional;
    private String phoneClient;

    private LocalDateTime dateTimeScheduling;  // Data e hora do agendamento
    private LocalDateTime insertionDate = LocalDateTime.now(); // Data de criação do registro
}