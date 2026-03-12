/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Juliana
 */

package projetoeventos;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;
    
    public Evento (String nome, String endereco, String categoria, LocalDateTime horario,String descricao){
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }
    
    public String obterStatus(){
        LocalDateTime agora = LocalDateTime.now();
    
        if (horario.isBefore(agora)){
            return ("Encerrado: Já ocorreu");
        } else if (horario.toLocalDate().isEqual(agora.toLocalDate()) &&
                horario.getHour() == agora.getHour()){
            return "Ocorrendo Agora!";
        } else {
                return "Próximo (Agendado)";
                    }       
        }

    public String getNome() {return nome; }
    public String getCategoria () { return categoria;}
    public LocalDateTime getHorario(){return horario;}
    
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH: mm");
        return "Evento: " + nome + 
                "\nCategoria " + categoria + 
                "\nData/Hora: " + horario.format(formato) +
                "\nStatus: " + obterStatus() + 
                "\nLocal: " + endereco + 
                "\n ------------------";
    }
}

    
