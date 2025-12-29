package application;

import entities.Product;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        // Esse código foi apenas cópiado e comentado com fins educacionais
        // Link do código original:

        // O que ele faz:
        // 1. ele pega o endereço de um arquivo .csv
        // 2. Criar uma pasta chamada "out" dentro do diretório do arquivo
        // 3. dentro de "out" vai criar um arquivo chamado "summary.csv"
        // 4. Em "summary.csv" ele vai colocar o nome do item e o valor total desse item(quantidade * preço)
        // Nota: Os dados devem ser passados em uma mesma linha, sendo separados por apenas por uma vírgula. O nome pode conter espaços
        // Nota: O separador de decimais é o ponto, não a vírgula. Errado: 1920,99; Certo: 1920.99
        // Estrutura: (nome aqui,preço,quantidade) - TV Led,1920.99,1



        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Product> list = new ArrayList<>(); //cria uma lista do tipo Product

        System.out.print("Enter file path: "); //Mensagem pedindo o caminho até o arquivo
        String sourceFileStr = sc.nextLine(); //Entrada do caminho no formato String

        File sourceFile = new File(sourceFileStr); //Cria uma variável File e faz ela receber o valor de sourceFileStr
        String sourceFolderStr = sourceFile.getParent();// Cria uma String que recebe o valor do diretório sem o caminho do arquivo

        boolean success = new File(sourceFolderStr + "\\out").mkdir(); //Cria uma pasta chamada "out"

        String targetFileStr = sourceFolderStr + "\\out\\summary.csv"; //String que recebe a junção de sourceFolderStr + out (pasta onde o arquivo .csv será escrito) e o arquivo csv

        try (BufferedReader br = new BufferedReader(new FileReader(sourceFileStr))) { // tenta fazer a leitura do arquivo

            String itemCsv = br.readLine(); //Essa string recebe o que estiver dentro da linha do arquivo
            while (itemCsv != null) { //Enquanto ouver algo a ser lido

                String[] fields = itemCsv.split(","); //Separa os textos usando a vírcula como corte de separação
                String name = fields[0]; //O nome será o primeiro corte, como fields já é uma string não a necessidade de conversão
                double price = Double.parseDouble(fields[1]); //O preço será o segundo corte, mas antes ele será chama a classe Double, que chama a função parseDouble(converta para double)
                int quantity = Integer.parseInt(fields[2]); //A quantidade será o terceiro corte, mas antes ele será chama a classe Integer, que chama a função parseInt(converta para int)

                //Agora com todos os valores nos tipos corretos podemos chamar a nossa lista da classe Product e adicionar um novo Product e adicionar a lista

                list.add(new Product(name, price, quantity)); //Adicionando a lista dos produtos

                itemCsv = br.readLine(); //Lê a linha e o itemCsv recebe as informações contidas nela

            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(targetFileStr))) { //Passa targetFileStr como destino de escrita

                for (Product item : list) { //repete a lista inteira item por item passando um de cada vez por ciclo, ou seja item recebe o item da lista repectivo ao número do seu ciclo
                                            //até que todos os itens sejão lidos

                    bw.write(item.getName() + "," + String.format("%.2f", item.total())); //Escreve o nome do item no arquivo, coloca um vígula e escreve o valor da função total
                    bw.newLine(); //Cria uma nova linha a ser escrita
                }

                System.out.println(targetFileStr + " CREATED!"); //Mostra o caminho e a mensagem de Created

            } catch (IOException e) { //Caso o erro IOException aconteça o bloco catch será executado
                System.out.println("Error writing file: " + e.getMessage()); //Mostra essa mensagem do erro na tela
            }

        }  catch(IOException e) {
            System.out.println("Error reading file: " + e.getMessage()); //Mostra o erro de leitura
        }

        sc.close();
    }
}
