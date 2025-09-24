import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Scanner;
import javax.net.ssl.HttpsURLConnection;

public class ConsultorApis {

    /*
 * ------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *                                                                           BUSCAR CEP
 * 
 *                                                                         API DO PROFESSOR
 * ________________________________________________________________________________________________________________________________________________________________________
 */

    public void BuscarCep(String cep){
        try{
            String sUrlTexto = "https://brasilapi.com.br/api/cep/v2/" + cep;
            URL url = new URL(sUrlTexto);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            BufferedReader leitor = new BufferedReader(new InputStreamReader(connection.getInputStream())); 

            String sLinha;
            StringBuilder resposta = new StringBuilder();

            while ((sLinha = leitor.readLine()) != null) { 
                resposta.append(sLinha);
            }

            leitor.close();

            String json = resposta.toString();
            System.out.println("Resposta da API: " + json);

            extrairDadosJson(json);

        } catch (Exception erro)
        {
            System.out.println("Erro ao buscar cep: " + erro.getMessage());
        }

    }

    /* 
    -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
                                                                            BUSCAR CRIATURAS 

                                                                             API DO MATTEO
    -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
     * 
    */

    public void BuscarCriaturas(String criatura){

        try {
            String sUrlTexto2 = "https://botw-compendium.herokuapp.com/api/v3/compendium/entry/" + criatura;
            URL url2 = new URL(sUrlTexto2);

            HttpURLConnection connect  = (HttpsURLConnection) url2.openConnection(); 
            connect.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connect.getInputStream()));

            String sLine;
            StringBuilder response = new StringBuilder();

            while ((sLine = reader.readLine()) != null) { 
                response.append(sLine);
                
            }

            reader.close();

            String json = response.toString();
            System.out.println("Resposta da Api: " + json);

            extrairDadosJsonMonstro(json);
            
        } catch (Exception erro) {
            System.err.println("Erro ao buscar criatura: " + erro.getMessage());
        }
    }

    /*
 * ------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *                                                                         BUSCAR IMAGENS DE GATOS
 * 
 *                                                                              API DA MEISSA
 * ________________________________________________________________________________________________________________________________________________________________________
 */

    public void BuscarGatos(String gato){
         
        try {
            String urlImagem = "https://cataas.com/cat" + gato;
            java.awt.Desktop.getDesktop().browse(new java.net.URI(urlImagem));
            System.out.println("Abrindo imagem de gato no navegador: " + urlImagem);
        } catch (Exception e) {
            System.err.println("Erro ao abrir imagem de gato: " + e.getMessage());
        }
}
/*-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 * 
 *                                                                              EXTRAIR DADOS DE MONSTROS
 * __________________________________________________________________________________________________________________________________________________________________________________________
 */

    private void extrairDadosJsonMonstro(String json){
         System.out.println("\nDados do monstro:");


        if (json.contains("\"category\":")) {
            String category = extrairCampo(json, "category");
            System.out.println("Monstro: " + category );
        }

        System.out.println("\nLocais comuns:");
        int inicio = json.indexOf("\"common_locations\":");
        if (inicio != -1) {
            int abreColchete = json.indexOf("[", inicio);
            int fechaColchete = json.indexOf("]", abreColchete);

            if(abreColchete != -1 && fechaColchete != -1){
                String arrayTexto = json.substring(abreColchete + 1, fechaColchete);
                String[] locais = arrayTexto.split(",");

                for (String local : locais) {
                    local = local.replace("\"", " ").trim();
                    System.out.println("- " + local);
                }

            } else {
                System.out.println("Nenhum local comum encontrado.");
            }
        } else {
            System.err.println("Campo 'Common_Locations' não foi encontrado.");
        }
    }

/*
 * ------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *                                                                              CEP
 * ________________________________________________________________________________________________________________________________________________________________________
 */

    private void extrairDadosJson(String json){

       
        System.out.println("\nDados endereço:");
        if (json.contains("\"cep\":")) {
            String cep = extrairCampo(json, "cep");
            System.out.println("CEP: " + cep);
        }

        if (json.contains("\"state\":")) {
            String estado = extrairCampo(json, "state");
            System.out.println("Estado: " + estado);
        }

        if (json.contains("\"city\":")) {
            String cidade = extrairCampo(json, "city");
            System.out.println("Cidade: " + cidade);
        }

        if (json.contains("\"neighborhood\":")) {
            String bairro = extrairCampo(json, "neighborhood");
            System.out.println("Bairro: " + bairro);
        }

        if (json.contains("\"street\":")) {
            String rua = extrairCampo(json, "street");
            System.out.println("Rua: " + rua);
        }

        if (json.contains("\"service\":")) {
            String servico = extrairCampo(json, "service");
            System.out.println("Serviço: " + servico);
        }

        if (json.contains("\"location\":")) {
            String latitude = extrairCampo(json, "location");
            System.out.println("Localização: " + latitude);
        }

        if (json.contains("\"longitude\":")) {
            String longitude = extrairCampo(json, "longitude");
            System.out.println("Longitude: " + longitude);
        }
        
    }
    /*
 * ------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *                                                                              EXTRAIR CAMPOS
 * ________________________________________________________________________________________________________________________________________________________________________
 */


    private String extrairCampo(String json, String campo){

        
        String buscar = "\"" + campo + "\":\"";

        int iInicio = json.indexOf(buscar);

        if (iInicio == -1) {
            return "Errou! Não existe";
        }

        iInicio += buscar.length();

        int iFim = json.indexOf("\"", iInicio);

        return json.substring(iInicio, iFim);    

        }
/* ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *                                                                           MÉTODO CHAMAR TODOS
 * _______________________________________________________________________________________________________________________________________________________________________________________________
 */

    public void chamarTodos(){
        BuscarCep("89136000");
        BuscarCriaturas("chuchu");
        BuscarGatos("");
    }

    /*
 * ------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *                                                                                 MENU
 * ________________________________________________________________________________________________________________________________________________________________________
 */
    public static void main(String[] args) {
        int contador = 0, contador2 = 0, contador3 = 0;
        ConsultorApis consultar = new ConsultorApis();
        Scanner scanner = new Scanner(System.in);
        int iOpcao = -1, iOpcao2 = -1;
        ArrayList<String> historico = new ArrayList<>();



        System.out.println(" ---- MENU DE ESCOLHA DE API'S ----");
        System.out.println("[1] - API de CEP ");
        System.out.println("[2] - API de Zelda Breath of the Wild");
        System.out.println("[3] - API de Imagens de Gato");
        System.out.println("[4] - Estatísticas do sistema");
        System.out.println("[5] - Sair do sistema");


        while(iOpcao <= 5){
            System.out.println("Digite um número: ");
                if (scanner.hasNextInt()) {
                iOpcao = scanner.nextInt();
            
            switch (iOpcao) {
            case 1:
                consultar.BuscarCep("89136000");
                contador++;
                if (historico.size() == 5) {
                    historico.remove(0);
                }
                historico.add("CEP");
                break;
            case 2:
                consultar.BuscarCriaturas("chuchu");
                contador2++;
                if (historico.size() == 5) {
                    historico.remove(0);
                }
                historico.add("Criaturas");
                break;
            case 3:
                 consultar.BuscarGatos("");
                 contador3++;
                 if (historico.size() == 5) {
                    historico.remove(0);
                }
                 historico.add("Gatos");
                break;
            case 4:
                System.out.println("---- MENU DE ESTATÍSTICAS ----");
                System.out.println("[1] - Quantidade de usos de cada API.");
                System.out.println("[2] - Histórico das 5 últimas consultas.");
                System.out.println("[3] - Constultar todas as API's");
                System.out.println("[4] - Sair da aba estatística");
                while (iOpcao2 < 4) { 
                    System.out.println("Digite um número: ");
                    if(scanner.hasNextInt()){
                         iOpcao2 = scanner.nextInt();
                    switch (iOpcao2) {
                    case 1:
                        System.out.println("A API de CEP foi usada: " +contador+ " vezes.\n");
                        System.out.println("A API de Zelda foi usada: " +contador2+ " vezes.\n");
                        System.out.println("A API dos Gatos foi usada: " +contador3+ " vezes.\n");
                        
                        break;
                    case 2:
                        System.out.println("O histórico de API's consultadas é: " +historico);
                        break;
                    case 3: 
                        System.out.println("Chamando todos os métodos: ");
                        consultar.chamarTodos();
                        break;
                    case 4:
                        System.err.println("Saindo do sistema");
                        System.exit(0);
                    default:
                        System.err.println("Opção inválida! Tente novamente");
                        }
                    }  else {
                        System.err.println("Entrada inválida. Tente novamente");
                    }
                }
               
                break;
            case 5:
                System.err.println("Saindo do sistema");
                System.exit(0);
                break;
            default:
                System.err.println("Opção inválida! Tente novamente");
        }
        } else{
            System.err.println("Entrada inválida. Tente novamente");
            scanner.next();
        }
    }
      scanner.close();

     
    }
}
  
