import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SalvarJogosTxt{

    private final String caminhoArquivo;

    public SalvarJogosTxt(String caminhoArquivo)
    {
        this.caminhoArquivo = caminhoArquivo;
    }

    public List<Jogo> salvarJogos()
    {
        List<Jogo> jogosCarregados = new ArrayList<>();
        File arquivo = new File(caminhoArquivo);

        if(!arquivo.exists())
        {
            return jogosCarregados;
        }

        try(BufferedReader br = new BufferedReader(new FileReader(arquivo)))
        {
            String linha;
            while ((linha = br.readLine()) != null)
            {
                if (linha.isBlank())
                {
                    continue;
                }

                String[] partes = linha.split(";", -1);
                if(partes.length == 5)
                {
                    String nome = partes[0].trim();
                    int totalConquistas = Integer.parseInt(partes[1].trim());
                    int minhasConquistas = Integer.parseInt(partes[2].trim());
                    double horasJogadas = Double.parseDouble(partes[3].trim());
                    boolean instalado = Boolean.parseBoolean(partes[4].trim());

                    jogosCarregados.add(new Jogo(nome, totalConquistas, minhasConquistas, horasJogadas, instalado));
                }

            }

        }

        catch(IOException | NumberFormatException e)
        {
            System.out.println("Erro ao carregar jogos do arquivo: " + e.getMessage());
        }

        return jogosCarregados;

    }

    public void salvarJogos(List<Jogo> jogos)
    {
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo)))
        {
            for(Jogo j : jogos)
            {
                String linha = j.getNome() + ";" + j.getTotalConquistas() + ";" + j.getMinhasConquistas() + ";" + j.getHorasJogadas() + ";" + j.getInstalado();
                bw.write(linha);
                bw.newLine();
            }

        }

        catch (IOException e)
        {
            System.out.println("Erro ao salvar jogos no arquivo: " + e.getMessage());
        }

    }

}