package br.com.atividades.formatacao;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainFormatar {
    static void main() {
        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        DateTimeFormatter hora = DateTimeFormatter.ofPattern("HH:mm");
        DateTimeFormatter data = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        IO.println(localDate.format(data));
        IO.println(localTime.format(hora));
    }
}
