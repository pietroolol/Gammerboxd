import Exceptions.JogoJaExisteException;
import Exceptions.JogoNaoEncontradoException;
import javax.swing.JOptionPane;
import java.util.List;

public class ProgramaGammerBoxd {

    private List<Jogo> jogos;

    public static void main(String[] args)
    {
        SalvarJogosTxt jogosTxt = new SalvarJogosTxt("jogos.txt");
        GerenciadorJogos gerenciador = new CatalogoJogos();

        for (Jogo j: jogosTxt.salvarJogos()) {
            try {
                gerenciador.adicionarJogo(j);
            } catch (JogoJaExisteException e) {
                System.out.println("Jogo duplicado ignorado ao carregar: " + j.getNome());
            }
        }

        boolean continuar = true;
        while(continuar)
        {
            String opcao = JOptionPane.showInputDialog("Digite uma opção:\n1. Cadastrar um jogo\n2. Pesquisar um jogo\n3. Listar jogos cadastrados\n4. Listar jogos platinados\n5. Atualizar dados de um jogo\n6. Remover um jogo\n7. Apagar dados da lista\n8. Sair");
            switch(opcao)
            {
                case "1":
                    try {
                        boolean cadastrarMais = true;
                        while(cadastrarMais) {
                            String nome = JOptionPane.showInputDialog("Nome do jogo");
                            if (nome == null || nome.isBlank()) {
                                JOptionPane.showMessageDialog(null, "Nome inválido.");
                                break;
                            }

                            int totalConquistas = Integer.parseInt(JOptionPane.showInputDialog("Quantas conquistas tem o jogo?"));
                            int minhasConquistas = Integer.parseInt(JOptionPane.showInputDialog("Quantas conquistas você tem?"));
                            double horasJogadas = Double.parseDouble(JOptionPane.showInputDialog("Quantas horas de jogo você tem?"));
                            int respostaInstalado = JOptionPane.showConfirmDialog(null, "Ele está instalado?", "instalação", JOptionPane.YES_NO_OPTION);
                            boolean instalado = respostaInstalado == JOptionPane.YES_OPTION;
                            Jogo jogo = new Jogo(nome, totalConquistas, minhasConquistas, horasJogadas, instalado);
                            gerenciador.adicionarJogo(jogo);
                            JOptionPane.showMessageDialog(null, "Jogo cadastrado com sucesso!");
                            int cadastrar = JOptionPane.showConfirmDialog(null, "Cadastrar outro jogo?", "continuar loop", JOptionPane.YES_NO_OPTION);
                            cadastrarMais = cadastrar == JOptionPane.YES_OPTION;
                        }

                    }
                    catch(JogoJaExisteException e)
                    {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;

                case "2":
                    try
                    {
                        String nome = JOptionPane.showInputDialog("Nome do jogo");
                        if (nome == null || nome.isBlank()) {
                            JOptionPane.showMessageDialog(null, "Nome inválido.");
                            break;
                        }
                        Jogo encontrado = gerenciador.pesquisarJogoPorNome(nome);
                        JOptionPane.showMessageDialog(null, encontrado.toString());

                    }
                    catch(JogoNaoEncontradoException e)
                    {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                    break;

                case "3":
                    List<Jogo> lista = gerenciador.listarJogos();
                    if (lista.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Nenhum jogo cadastrado.");
                    }
                    else{
                        StringBuilder sb = new StringBuilder();
                        for (Jogo j : lista)
                        {
                            sb.append(j.toString()).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, "Sua lista tem "+ lista.size() +" jogos:\n"+ sb.toString());
                    }
                    break;

                case "4":
                    List<Jogo> platinados = gerenciador.buscarJogosPlatinados();

                    if(platinados.isEmpty())
                    {
                        JOptionPane.showMessageDialog(null, "Você ainda não tem nenhum jogo platinado.");
                    }

                    else
                    {
                        StringBuilder sb = new StringBuilder();
                        for (Jogo j : platinados)
                        {
                            sb.append(j.toString()).append("\n");
                        }
                        JOptionPane.showMessageDialog(null, "Você tem "+ platinados.size() +" jogos platinados:\n"+ sb.toString());
                    }

                    break;

                case "5":
                    try {
                        String nome = JOptionPane.showInputDialog(("Que jogo você quer atualizar?"));
                        if (nome == null || nome.isBlank()) {
                            JOptionPane.showMessageDialog(null, "Nome inválido.");
                            break;
                        }

                        Jogo jogoAtualizar = gerenciador.pesquisarJogoPorNome(nome);


                        String opcaoAtualizar = JOptionPane.showInputDialog(jogoAtualizar.toString() + "\n\nO que você quer mudar?\n1. Nome do jogo\n2. Conquistas totais\n3. Suas conquistas\n4. Suas horas de jogo\n5. Se está instalado ou não\n6. Cancelar");

                        switch (opcaoAtualizar)
                        {
                            case "1":
                                String nomeAtualizado = JOptionPane.showInputDialog("Qual o novo nome?");
                                jogoAtualizar.setNome(nomeAtualizado);
                                JOptionPane.showMessageDialog(null, "Nome do jogo foi atualizado!");
                                break;

                            case "2":
                                int totalConquistasAtualizada = Integer.parseInt(JOptionPane.showInputDialog("Qual o novo número de conquistas totais?"));
                                jogoAtualizar.setTotalConquistas(totalConquistasAtualizada);
                                JOptionPane.showMessageDialog(null, "As Conquistas totais foram atualizadas!");
                                break;

                            case "3":
                                int minhasConquistasAtualizada = Integer.parseInt(JOptionPane.showInputDialog("Qual o novo número de suas conquistas?"));
                                jogoAtualizar.setMinhasConquistas(minhasConquistasAtualizada);
                                JOptionPane.showMessageDialog(null, "Suas conquistas foram atualizadas!");
                                break;

                            case "4":
                                double horasAtualizada = Double.parseDouble(JOptionPane.showInputDialog("Qual o novo número de suas conquistas?"));
                                jogoAtualizar.setHorasJogadas(horasAtualizada);
                                JOptionPane.showMessageDialog(null, "Suas horas de jogo foram atualizadas!");
                                break;

                            case "5":
                                int respostaInstalado = JOptionPane.showConfirmDialog(null, "Ele está instalado?", "instalação", JOptionPane.YES_NO_OPTION);
                                jogoAtualizar.setInstalado(respostaInstalado == JOptionPane.YES_OPTION);
                                JOptionPane.showMessageDialog(null, "Status de instalação do jogo atualizado!");
                                break;

                            case "6":
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Opção inválida");

                        }

                    }

                    catch(JogoNaoEncontradoException e)
                    {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }

                    break;


                case "6":
                    try
                    {
                        String nome = JOptionPane.showInputDialog(("Que jogo você quer remover?"));
                        if (nome == null || nome.isBlank()) {
                            JOptionPane.showMessageDialog(null, "Nome inválido.");
                            break;
                        }

                        Jogo jogoRemover = gerenciador.pesquisarJogoPorNome(nome);

                        int confirmacao = JOptionPane.showConfirmDialog(null, "Deseja realmente remover o jogo:\n" + jogoRemover.getNome() + "?", "Confirmar remoção", JOptionPane.YES_NO_OPTION);

                        if(confirmacao == JOptionPane.YES_OPTION)
                        {
                            gerenciador.removerJogo(jogoRemover);
                            JOptionPane.showMessageDialog(null, "Jogo removido com sucesso!");
                        }
                        else
                        {
                            JOptionPane.showMessageDialog(null, "Operação cancelada.");
                        }

                    }

                    catch(JogoNaoEncontradoException e)
                    {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }

                    break;

                case "7":
                    int confirmar = JOptionPane.showConfirmDialog(null, "Tem certeza?", "confirmar", JOptionPane.YES_NO_OPTION);
                    if(confirmar == JOptionPane.YES_OPTION)
                    {
                        gerenciador.limparJogos();
                        JOptionPane.showMessageDialog(null, "Lista limpa com sucesso.");
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null, "Operação cancelada.");
                    }
                    break;

                case "8":
                    continuar = false;
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida");
            }

        }
        JOptionPane.showMessageDialog(null, "Tem certeza?");
        jogosTxt.salvarJogos(gerenciador.listarJogos());
        JOptionPane.showMessageDialog(null, "Dados salvos em jogos.txt.");

    }

}
