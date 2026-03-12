/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Juliana
 */
package projetoeventos;

import java.util.Scanner; 
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Principal {
    public static void main (String[] args) {
        Scanner leitor = new Scanner(System.in);
        List<Evento> listadeEventos = ArquivoUtils.carregarEventos();
        Usuario usuarioLogado = new Usuario("Cassia", "cassia@email.com", "São Paulo");
        int opcao = -1;
                
        System.out.println("--- SISTEMA DE EVENTOS ONLINE ---");
        
        while (opcao !=0){
            System.out.println("\nMENU: ");
            System.out.println("1 - Cadastrar Evento");
            System.out.println("2 - Listar Evento");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opcao: ");
            
            opcao= leitor.nextInt();
            leitor.nextLine();
            
            switch(opcao) {
                case 1:
                    System.out.print("Nome do Evento: ");
                    String nome = leitor.nextLine();
                    
                    System.out.println("Endereco: ");
                    String endereco = leitor.nextLine();
                    
                    System.out.println("Categoria (Festa/Show/Esporte): ");
                    String categoria = leitor.nextLine();
                    
                    System.out.println("DEscricao: ");
                    String desc = leitor.nextLine();
                    
                    LocalDateTime horario = LocalDateTime.now().plusHours(2);
                    
                    Evento novoEvento = new Evento(nome, endereco, categoria, horario, desc);
                    listadeEventos.add(novoEvento);
                    
                    System.out.println("\nEvento cadastrado com sucesso");
                    break;
                    
                case 2:
                    System.out.println("\n--- LISTA DE EVENTOS ---");
                    if (listadeEventos.isEmpty()) {
                        System.out.println("Nenhum evento cadastrado");
                    } else{
                        for (Evento e : listadeEventos) {
                            System.out.println(e);
                        }
                    }
                    break;
                    
                case 3:
                    System.out.println("\n--- PARTICIPAR DE EVENTO---");
                    if (listadeEventos.isEmpty()) {
                        System.out.println("Não há eventos para participar.");
                    }else {
                        for( int i = 0; i < listadeEventos.size(); i++) {
                            System.out.println(i + " - " + listadeEventos.get(i).getNome());
                        }
                        System.out.println("Digite o número do evento: ");
                        int indice = leitor.nextInt();
                        if (indice >= 0 && indice < listadeEventos.size()) {
                            usuarioLogado.confirmarPresenca(listadeEventos.get(indice));
                        } else {
                            System.out.println("Número inválido");
                        }
                    }
                    break;
                    
                case 0:
                    ArquivoUtils.salvarEventos(listadeEventos);
                    System.out.println("Saindo...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
        leitor.close();
        
    }
}
