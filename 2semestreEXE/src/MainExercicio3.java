import java.lang.reflect.*;
import java.util.Arrays;

public class MainExercicio3 {
    public static void main(String[] args) {
        int pontosTotal = 100;
        int pontosGanhos = 0;
        StringBuilder feedback = new StringBuilder("\nDetalhes da Pontuação (máx. 10 pontos por item):\n");

        // --- Verificação da Classe Jogador (40 pontos) ---
        pontosGanhos += verificarClasseJogador(feedback);

        // --- Verificação da Classe Equipe (60 pontos) ---
        pontosGanhos += verificarClasseEquipe(feedback);

        double porcentagem = (double) pontosGanhos / pontosTotal * 100;

        System.out.println("--------------------------------------------------");
        System.out.println("RESULTADO DO TESTE DO EXERCÍCIO 3");
        System.out.println("--------------------------------------------------");
        System.out.printf("Pontuação Total: %d/%d\n", pontosGanhos, pontosTotal);
        System.out.printf("Porcentagem de Acerto: %.2f%%\n", porcentagem);
        System.out.println(feedback.toString());
        System.out.println("--------------------------------------------------");
    }

    private static int verificarClasseJogador(StringBuilder feedback) {
        int pontos = 0;
        feedback.append("--- Classe Jogador ---\n");
        try {
            Class<?> cls = Class.forName("Jogador");
            // 1. Atributos
            if (cls.getDeclaredField("nome").getType() == String.class &&
                cls.getDeclaredField("numeroCamisa").getType() == int.class &&
                cls.getDeclaredField("posicao").getType() == String.class) {
                pontos += 10;
            } else { feedback.append("-10 pontos: Atributos incorretos/ausentes.\n"); }

            // 2. Construtor
            Constructor<?> construtor = cls.getConstructor(String.class, int.class, String.class);
            if (construtor != null) { pontos += 10; }
            else { feedback.append("-10 pontos: Construtor(String, int, String) ausente.\n"); }

            // 3. Getters
            if (cls.getDeclaredMethod("getNome") != null && cls.getDeclaredMethod("getNumeroCamisa") != null) {
                pontos += 10;
            } else { feedback.append("-10 pontos: Getters ausentes.\n"); }

            // 4. Método ehAtacante
            Method ehAtacante = cls.getDeclaredMethod("ehAtacante");
            if (ehAtacante != null && ehAtacante.getReturnType() == boolean.class) { pontos += 10; }
            else { feedback.append("-10 pontos: Método 'ehAtacante()' ausente ou incorreto.\n"); }

        } catch (Exception e) {
            feedback.append("ERRO: Classe 'Jogador' não encontrada ou erro de reflexão. Desconto de 40 pontos.\n");
        }
        return pontos;
    }

    private static int verificarClasseEquipe(StringBuilder feedback) {
        int pontos = 0;
        feedback.append("--- Classe Equipe ---\n");
        try {
            Class<?> cls = Class.forName("Equipe");
            Class<?> jogadorCls = Class.forName("Jogador");
            // 1. Atributos nomeEquipe, esporte e jogadores
            Field jogadoresField = cls.getDeclaredField("jogadores");
            if (cls.getDeclaredField("nomeEquipe").getType() == String.class &&
                cls.getDeclaredField("esporte").getType() == String.class &&
                jogadoresField.getType().isArray() && jogadoresField.getType().getComponentType().getSimpleName().equals("Jogador")) {
                pontos += 10;
            } else { feedback.append("-10 pontos: Atributos incorretos/ausentes.\n"); }

            // 2. Construtor e Getters
            Constructor<?> construtor = cls.getConstructor(String.class, String.class);
            if (construtor != null && cls.getDeclaredMethod("getNomeEquipe") != null && cls.getDeclaredMethod("getEsporte") != null) { pontos += 10; }
            else { feedback.append("-10 pontos: Construtor(String, String) ou Getters ausentes.\n"); }

            // 3. Método contratarJogador
            Method contratar = cls.getDeclaredMethod("contratarJogador", jogadorCls);
            if (contratar != null && contratar.getReturnType() == void.class) { pontos += 10; }
            else { feedback.append("-10 pontos: Método 'contratarJogador(Jogador)' ausente ou incorreto.\n"); }

            // 4. Método listarAtacantes
            Method listarAtacantes = cls.getDeclaredMethod("listarAtacantes");
            if (listarAtacantes != null && listarAtacantes.getReturnType().isArray() && listarAtacantes.getReturnType().getComponentType() == String.class) { pontos += 10; }
            else { feedback.append("-10 pontos: Método 'listarAtacantes()' ausente ou incorreto (deve retornar String[]).\n"); }

            // 5. Teste de Funcionalidade (Associação, Array e Lógica)
            Object equipe = construtor.newInstance("Tigres", "Futebol");
            Method add = cls.getDeclaredMethod("contratarJogador", jogadorCls);
            Method listar = cls.getDeclaredMethod("listarAtacantes");

            Object j1 = jogadorCls.getConstructor(String.class, int.class, String.class).newInstance("Ronaldo", 9, "Atacante");
            Object j2 = jogadorCls.getConstructor(String.class, int.class, String.class).newInstance("Silva", 10, "Meia");
            Object j3 = jogadorCls.getConstructor(String.class, int.class, String.class).newInstance("Romario", 11, "aTaCaNtE"); // Case-insensitive

            add.invoke(equipe, j1);
            add.invoke(equipe, j2);
            add.invoke(equipe, j3);

            String[] nomesAtacantes = (String[]) listar.invoke(equipe);
            Arrays.sort(nomesAtacantes); // Para garantir a ordem na comparação
            String[] esperado = {"Ronaldo", "Romario"};
            Arrays.sort(esperado);

            if (Arrays.equals(nomesAtacantes, esperado)) {
                pontos += 20; // Pontuação dobrada
            } else { feedback.append("-20 pontos: Implementação de 'listarAtacantes()' ou 'contratarJogador()' com erro de lógica/associação (Nomes esperados: [Ronaldo, Romario]).\n"); }

        } catch (Exception e) {
            feedback.append("ERRO: Classe 'Equipe' não encontrada ou erro de reflexão. Desconto de 60 pontos.\n");
        }
        return pontos;
    }
}