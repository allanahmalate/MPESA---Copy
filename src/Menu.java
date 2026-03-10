//import java.io.*;
//import java.util.*;
public class Menu

{
    private TodaOperacao o;
    private Validacoes val;
    //private Visualizacoes vis;
    private String cancel;
    private String tipoOP;

    public Menu()
    {
        o = new TodaOperacao();
        val = new Validacoes();
        //vis = new Visualizacoes();
        cancel = "* Prima ENTER para Cancelar, mantendo o console limpo";
    }

    public void menuPrincipal()
    {
        byte op;
        System.out.println("M-Pesa");
        System.out.println("1. Transferir Dinheiro");
        System.out.println("2. Levantar Dinheiro");
        System.out.println("3. Recargas, Voz e Dados");
        System.out.println("4. Paga Facil");
        System.out.println("5. CREDELEC");
        System.out.println("6. Pagamentos");
        System.out.println("7. Xitique e Seguros");
        System.out.println("8. Txuna M-Pesa");
        System.out.println("9. Minha Conta");
        System.out.println(cancel); 
        op = val.validarByte((byte)1, (byte)9);

        switch(op)
        {
            case 1:
                tipoOP = "Transferencia";
                menu1();
                break;
                case 2:
                tipoOP = "Levantamento";
                menu2();
                break;
            case 3:
                menu3();
                break;
            case 4:
                menu4();
                break;
            case 5:
                menu5();
                break;
            case 6:
                menu6();
                break;
            case 7:
                menu7();
                break;
            case 8:
                menu8();
                break;
            case 9:
                menu9();
                break;
        }
    }

    //OP1
    public void menu1()
    {
        byte op;
        System.out.println("SEM TAXAS Transferencias de qualquer valor de M-Pesa para M-Pesa");
        System.out.println("1. M-Pesa (Sem Taxas)");
        System.out.println("2. Banco");
        System.out.println("3. Carteira Movel");
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                o.receberDadosOperacao(tipoOP, 839999999,860000000);
                break;
            case 2:
                menu1_2();
                break;
            case 3:
                menu1_3();
                break;
        }
    }
    
    public void menu1_2()
    {
        byte op;
        System.out.println("1. Standard Bank");
        System.out.println("2. BCI"); 
        System.out.println("3. Millennium bim"); 
        System.out.println("4. Moza Banco");
        System.out.println("5. ABSA");
        System.out.println("6. Access Bank");
        System.out.println("7. NedBank");
        System.out.println("8. FNB");
        System.out.println("9. Letshego");
        System.out.println("10. First Capital Bank");
        System.out.println("11. CPC");
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)11);
        /*
            - se os primeiros caracteres do NIB forem == aos mandados por parametro; cada banco tem seus 4 bancos 
            System.out.println("Digita o NIB: \n"); //String  .lengh == 21 nao tem como saber se o NIB existe ou nao;
            System.out.println("Digita o valor: \n"); //float  -- valor minimo : 100mts; valor max: 75.000 mts
            System.out.println("Digita o PIN: \n"); //String talvez; se .lenght == 4 e/ou se pin_digitado == pin
         */

        switch (op) 
        {
            case 1:
                //o.receberDadosTransferenciaBanco(tipoOP,"0005"); 
                break;
            case 2:
                //o.receberDadosTransferenciaBanco(tipoOP,"0008");
                break;
            case 3:
                //o.receberDadosTransferenciaBanco(tipoOP,"0001"); 
                break;
            case 4:
                //o.receberDadosTransferenciaBanco(tipoOP,"0033");
                break;
            case 5:
                //o.receberDadosTransferenciaBanco(tipoOP,"0003"); 
                break;
            case 6:
                //o.receberDadosTransferenciaBanco(tipoOP,"0066");
                break;
            case 7:
                //o.receberDadosTransferenciaBanco(tipoOP,"0040"); 
                break;
            case 8:
                //o.receberDadosTransferenciaBanco(tipoOP,"0018");
                break;
            case 9:
                //o.receberDadosTransferenciaBanco(tipoOP,"0043"); 
                break;
            case 10:
                //o.receberDadosTransferenciaBanco(tipoOP,"0032");
                break;
            case 11:
                //o.receberDadosTransferenciaBanco(tipoOP,"0021");
                break;
        }
    }
    
    public void menu1_3()
    {
        byte op;
        System.out.println("1. M-Kesh");
        System.out.println("2. E-Mola");
        System.out.println("3. SIMO - Conta Movel");
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                o.receberDadosOperacao(tipoOP,819999999,840000000);
                break;
                case 2:
                o.receberDadosOperacao(tipoOP,859999999,880000000);
                break;
                case 3:
                o.receberDadosOperacao(tipoOP,819999999,880000000); //aceira todos os numeros de carteira movel
                break;
        }
    }
    
    //OP2
    public void menu2()
    {
        byte op;
        System.out.println("1. No Agente");
        System.out.println("2. Na ATM");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 2);

        switch (op)
        {
            case 1:
                /*
                    System.out.println("Digita o numero do agente: \n"); //String  .lengh == 5 nao tem como saber se o codigo existe ou nao;
                    System.out.println("Digita o valor: \n"); //float  -- valor minimo : 20mts; valor max: 25.000 mts(diario para contas basicas)
                    System.out.println("Digita o PIN: \n"); //String talvez; se .lenght == 4 e/ou se pin_digitado == pin
                 */
                break;
                case 2:
                /*
                    - se os primeiros caracteres do NIB forem == aos mandados por parametro; cada banco tem seus 4 bancos 
                    Nao pergunta o codigo do ATM porque o codigo e gerado pelo M-Pesa e depois introduzido no ATM
                    System.out.println("Digita o valor: \n"); //float  -- valor minimo : 20mts; valor max: 25.000 mts(diario para contas basicas)
                    System.out.println("Digita o PIN: \n"); //String talvez; se .lenght == 4 e/ou se pin_digitado == pin
                 */
                break;
        }
    }

    public void menu3()
    {
        byte op;
        System.out.println("1. Recargas");
        System.out.println("2. Chamadas, Dados e SMS");
        System.out.println("3. SoPapo (Todas Redes)");
        System.out.println("4. ILIMITADO");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 4);
        //nessa parte, em todos as opcoes do menu, tem de perguntar se quer para o seu numero, ou para o numero de outra pessoa

        switch (op)
        {
            case 1:
                menuzinho(); //valor,pin ou  numero(voda),valor,pin - valor e convertido em saldo de credito de celular
                break;
            case 2:
                o.receberDadosOperacao(tipoOP, 0, 9999999);
                break;
            case 3:
                o.receberDadosOperacao(tipoOP, 0, 99999999);
                break;
            case 4:
                o.receberDadosOperacao(tipoOP, 0, 999999);
                break;
        }
    }

    public void menuzinho()
    {
        byte op;
        System.out.println("1. Para meu Celular");
        System.out.println("2. Para outro Celular");
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)2);

        switch (op) 
        {
            case 1:
                //nao se pede nr   
                break;
            case 2:
                o.receberDadosOperacao(tipoOP, 839999999,860000000);
                break;
            case 3:
                //menu4.3(); ou o.InserirOperacao("MS4", "MS5");
                break;
        }
    }

    public void menu4()
    {
        byte op;
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                //menu4.1(); ou o.InserirOperacao("MS4", "MS5");  
                break;
            case 2:
                //menu4.2(); ou o.InserirOperacao("MS4", "MS5");
                break;
            case 3:
                //menu4.3(); ou o.InserirOperacao("MS4", "MS5");
                break;
        }
    }

    public void menu5()
    {
        byte op;
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                //menu5.1(); ou o.InserirOperacao("MS5", "MS6");  
                break;
            case 2:
                //menu5.2(); ou o.InserirOperacao("MS5", "MS6");
                break;
            case 3:
                //menu5.3(); ou o.InserirOperacao("MS5", "MS6");
                break;
        }
    }

    public void menu6()
    {
        byte op;
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                //menu6.1(); ou o.InserirOperacao("MS6", "MS7");  
                break;
            case 2:
                //menu6.2(); ou o.InserirOperacao("MS6", "MS7");
                break;
            case 3:
                //menu6.3(); ou o.InserirOperacao("MS6", "MS7");
                break;
        }
    }

    //OP7
    public void menu7()
    {
        byte op;
        System.out.println("1. Xiteque no M-Pesa");
        System.out.println("2. Seguros M-Pesa");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 2);

        switch (op)
        {
            case 1:
                menu7_1();
                break;
            case 2:
                menu7_2(); 
                break;
        }
    }

    public void menu7_1()
    {
        byte op;
        System.out.println("Bem vindo ao Xitique M-Pesa" + "\nEscolhe o teu Xitique:");
        System.out.println("1. Diario");
        System.out.println("2. Semanal");
        System.out.println("3. Termos e Condicoes");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 3);

        switch (op)
        {
            case 1:
                menu7_1_1();  
                break;
                case 2:
                menu7_1_2();  
                break;
            case 3:
                //vis.visualizarCondicoesXitique();
                break;
        }
    }

    public void menu7_1_1()
    {
        byte op;
        System.out.println("Seleciona o  produto\n");
        System.out.println("1. 7 dias");
        System.out.println("2. 30 dias");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 2);

        switch (op)
        {
            case 1:
                //
                break;
            case 2:
                //
                break;
        }
    }
    
    public void menu7_1_2()
    {
        /*byte op;
        System.out.println("Seleciona o  produto\n");
        System.out.println("1. 7 dias");
        System.out.println("2. 30 dias");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 2);

        switch (op)
        {
            case 1:
                //
                break;
            case 2:
                //
                break;
        }*/
    }

    public void menu7_2()
    {
        byte op;
        System.out.println("Seleciona o  produto\n");
        System.out.println("1. Seguro de Funeral");
        System.out.println("2. Seguro Automovel");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 2);

        switch (op)
        {
            case 1:
                menu7_2_1();
                break;
            case 2:
                menu7_2_2();
                break;
        }
    }

    public void menu7_2_1()
    {
        byte op;
        System.out.println("Ao acessar o servico Seguros M-Pesa, concordas com os TCs e a Politica de Privacidade.\nTcs completos e Politica de Privacidade em htttps://www.vm.co.mz.");
        System.out.println("1. Continuar");
        System.out.println("2. Sair");
        System.out.println(cancel);
        op = val.validarByte((byte) 1, (byte) 2);

        switch (op)
        {
            case 1:
                //"Digita o teu PIN M-Pesa\n"
                break;
            case 2:System.out.println("O teu pedido foi cancelado"); 
                break;
        }
    }

    public void menu7_2_2()
    {
        byte op;
        System.out.println("Selecciona a opcao: \n");
        System.out.println("1. Aderir ao seguro automovel");
        System.out.println("2. Renovar Subscricao");
        System.out.println("3. Reenviar ultimo Certificado");
        System.out.println("0. Voltar");
        System.out.println(cancel);
        op = val.validarByte((byte) 0, (byte) 3);

        switch (op)
        {
            case 1:
                /*
                    MENSAGEM
                 */
                break;
            case 2://
                break;
            case 3://
                break;
            case 0:menu7_2();
                break;
        }
    }

    //OP8
    public void menu8()
    {
        byte op;
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                //menu8.1(); ou o.InserirOperacao("MS8", "MS9");  
                break;
            case 2:
                //menu8.2(); ou o.InserirOperacao("MS8", "MS9");
                break;
            case 3:
                //menu8.3(); ou o.InserirOperacao("MS8", "MS9");
                break;
        }
    }

    public void menu9()
    {
        byte op;
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)3);

        switch (op) 
        {
            case 1:
                //menu9.1(); ou o.InserirOperacao("MS9", "MS10");  
                break;
            case 2:
                //menu9.2(); ou o.InserirOperacao("MS9", "MS10");
                break;
            case 3:
                //menu9.3(); ou o.InserirOperacao("MS9", "MS10");
                break;
        }
    }

    public String menu_situacaoOP() //Pertence a classe OPTransferenciaCarteiraMovel
    {
        byte op;
        //System.out.println("Enviar " + v + "MT para " + nome_destino); ex: "Enviar 10MT para JONAS M****E
        System.out.println("1. Confirmar");
        System.out.println("2. Cancelar");
        System.out.println(cancel);
        op = val.validarByte((byte)1, (byte)2);
                
        if(op == 1)
        {
            System.out.println("O teu pedido foi confirmado"); 
            return "Confirmado";
        }
        else
        {
            System.out.println("O teu pedido foi cancelado"); 
            return "Cancelado";
        }
    }
}