package com.estudar.algoritmo;

import java.util.*;

/**
 * Busca em Profundidade (DFS - Depth-First Search)
 * Implementação para grafos representados por lista de adjacência
 */
public class dfs {


    private int vertices;


    private List<List<Integer>> adj;


    public dfs (int vertices) {
        this.vertices = vertices;
        adj = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }
    }


    public void adicionarAresta(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }


    private void dfsRecursivo(int vertice, boolean[] visitado) {

        visitado[vertice] = true;
        System.out.print(vertice + " ");


        for (int vizinho : adj.get(vertice)) {
            if (!visitado[vizinho]) {
                dfsRecursivo(vizinho, visitado);
            }
        }
    }


    public void buscarDFS(int inicio) {

        boolean[] visitado = new boolean[vertices];

        System.out.println("Ordem de visita (DFS a partir do vértice " + inicio + "):");
        dfsRecursivo(inicio, visitado);
        System.out.println();


        for (int i = 0; i < vertices; i++) {
            if (!visitado[i]) {
                System.out.print("[Componente desconexo] ");
                dfsRecursivo(i, visitado);
                System.out.println();
            }
        }
    }


    public boolean existeCaminho(int origem, int destino) {
        boolean[] visitado = new boolean[vertices];
        return dfsVerificaCaminho(origem, destino, visitado);
    }

    private boolean dfsVerificaCaminho(int atual, int destino, boolean[] visitado) {
        if (atual == destino) return true;
        visitado[atual] = true;

        for (int vizinho : adj.get(atual)) {
            if (!visitado[vizinho]) {
                if (dfsVerificaCaminho(vizinho, destino, visitado)) {
                    return true;
                }
            }
        }
        return false;
    }


    public static void main(String[] args) {

        /*
         * Grafo de exemplo:
         *
         *   0 --- 1
         *   |     |
         *   2     3
         *    \   /
         *      4
         *      |
         *      5
         */

        dfs grafo = new dfs(6);

        grafo.adicionarAresta(0, 1);
        grafo.adicionarAresta(0, 2);
        grafo.adicionarAresta(1, 3);
        grafo.adicionarAresta(2, 4);
        grafo.adicionarAresta(3, 4);
        grafo.adicionarAresta(4, 5);


        grafo.buscarDFS(0);


        System.out.println("\nExiste caminho de 0 até 5? " + grafo.existeCaminho(0, 5));
        System.out.println("Existe caminho de 1 até 2? " + grafo.existeCaminho(1, 2));
    }
}