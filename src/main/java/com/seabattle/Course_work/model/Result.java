package com.seabattle.Course_work.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 *Модель для создания и работы с таблицей, отвечающей за сохранение результатов игры
 * Long id - айди игры
 * String winner - Имя победителя
 * String loser - Имя проигравшего
 * private LocalDateTime gameDateTime - время окончания игры
 * Автор - Румянцев Данила бИЦ-221
 */
@Entity
@Data
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "winner", nullable = false)
    private String winner;

    @Column(name = "loser", nullable = false)
    private String loser;

    @Column(name = "game_date_time", nullable = false)
    private LocalDateTime gameDateTime;

}
