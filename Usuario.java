/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Juliana
 */

package projetoeventos;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    
    private String nome;
    private String email;
    private String cidade;
    
    private List<Evento> meusEventos;
    
    public Usuario(String nome, String email, String cidade) {
        this.nome = nome;
        this.email = email;
        this.cidade = cidade;
        this.meusEventos = new ArrayList<>();
    }
    public void confirmarPresenca(Evento e) {
        meusEventos.add(e);
        System.out.println("Presença confirmada no evento: " + e.getNome());
    }
    public List<Evento> getMeusEventos(){
        return meusEventos;
    }
}
