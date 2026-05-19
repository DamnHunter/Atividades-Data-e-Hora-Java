package br.com.atividades.dehatual;

import java.time.LocalDate;
import java.time.LocalTime;

public class DataeHora {
    static void main() {

        String relatorio = "Enviar relatório semanal.";


        if(relatorio.equals("Enviar relatório semanal.")){
            LocalDate localDate = LocalDate.now();
            LocalTime localTime = LocalTime.now();
            IO.println(localDate);
            IO.println(localTime);
        }
    }
}
