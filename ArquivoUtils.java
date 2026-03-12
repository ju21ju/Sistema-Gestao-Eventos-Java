/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Juliana
 */
package projetoeventos;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ArquivoUtils {
    private static final String NOME_ARQUIVO = "events.data";
    
    public static void salvarEventos(List<Evento> eventos) {
        try(PrintWriter writer = new PrintWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Evento e : eventos) {
                
                writer.println(e.getNome() + ";" + e.getHorario());
            }
            System.out.println("Dados salvo com sucesso em " + NOME_ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo " + e.getMessage());
        }
    }
    
    public static List<Evento> carregarEventos() {
        List<Evento> eventosCarregados = new ArrayList<>();
        File arquivo = new File(NOME_ARQUIVO);
        
        if (!arquivo.exists()) return eventosCarregados;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
             String linha;
             while ((linha = reader.readLine()) != null) {
                 String[] partes = linha.split(";");
                 if (partes.length >= 2) {
                     
                     String nome = partes[0];
                     LocalDateTime data = LocalDateTime.parse(partes[1]);
                     
                     eventosCarregados.add(new Evento(nome, "Local Padrao", "Geral",data, "Descricao" ));
                     
                 }
             }
        } catch (Exception e ){
            System.out.println("Erro aos carregar arquivo: " + e.getMessage());
        }
        return eventosCarregados;
    }
    
}
