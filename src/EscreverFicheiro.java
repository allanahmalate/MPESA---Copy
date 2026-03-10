import java.io.*;
import java.util.ArrayList;

public class EscreverFicheiro
{
    public EscreverFicheiro() {}

    /*
        Falhou. M-Pesa nao pode autorizar o levantamento na ATM! Para obter o codigo de levantamento deves ter um saldo minimo de 105 MT.
     */
    public void escreverFich(ArrayList<OPTransferenciaCarteiraMovel> listaOP, int i)
    {
        String num = listaOP.get(i).getNumeroEmissor();
        String nf = "Confirmado"+num+".txt";

        try
        {
            FileWriter fw = new FileWriter(nf);
            BufferedWriter bw = new BufferedWriter(fw);
            for(int j=0; j<listaOP.size(); j++)
            {
                bw.write(listaOP.get(j).toString());
                bw.newLine();
                bw.write("");
            }
            bw.close();

        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        } catch (IOException e)
        {
            System.out.println(e.getMessage());}
    }
    
    public void msgPIN_Incorrecto(ArrayList<OPTransferenciaCarteiraMovel> listaOP, int i)
    {
        long num = listaOP.get(i).getNumero();
        String nf = "Confirmado"+num+".txt";

        try
        {
            FileWriter fw = new FileWriter(nf);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("O PIN que digitaste esta incorrecto e sera bloqueado se falhares por 3 vezes consecutivas.\nPor favor, verifica o PIN e tenta de novo.");
            bw.newLine();
            bw.write("");
            bw.close();

        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        } catch (IOException e)
        {
            System.out.println(e.getMessage());}
    }

    public void msgRecebido_SIMO(ArrayList<OPTransferenciaCarteiraMovel> listaOP, int i)
    {
        long num = listaOP.get(i).getNumero();
        String nf = "Confirmado"+num+".txt";

        try
        {
            FileWriter fw = new FileWriter(nf);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("O PIN que digitaste esta incorrecto e sera bloqueado se falhares por 3 vezes consecutivas.\nPor favor, verifica o PIN e tenta de novo.");
            bw.newLine();
            bw.write("");
            bw.close();

        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        } catch (IOException e)
        {
            System.out.println(e.getMessage());}

            /*
            Confirmado DBJ4J50V0XQ. 
            Recebeste  500.00MT de 913770 - SIMO aos 19/2/26  as 4:56 PM o novo saldo  M-Pesa e de 2,680.12MT. 
            Aproveita e transfere SEM TAXAS de M-Pesa para M-Pesa. Em caso de duvida, liga 100.
             */
    }
    
    public void msgRecebido_Banco(ArrayList<OPTransferenciaCarteiraMovel> listaOP, int i)
    {
        long num = listaOP.get(i).getNumero();
        String nf = "Confirmado"+num+".txt";

        try
        {
            FileWriter fw = new FileWriter(nf);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("O PIN que digitaste esta incorrecto e sera bloqueado se falhares por 3 vezes consecutivas.\nPor favor, verifica o PIN e tenta de novo.");
            bw.newLine();
            bw.write("");
            bw.close();

        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        } catch (IOException e)
        {
            System.out.println(e.getMessage());}

            /*
                Confirmado DBM4J69MHSS. 
                Recebeste 4,500.00MT do Nib 999883 - Millennium BIM aos 22/2/26 as 12:02 PM. 
                O teu novo saldo M-Pesa e de 10,480.12MT. 
                Em caso de duvida, liga 100. MPesa e facil!
             */
    }

    /*
    public void msgSaldo_Insuficiente(ArrayList<OPTransferenciaCarteiraMovel> listaOP, int i)
    {
        long num = listaOP.get(i).getNumero();
        String nf = "Confirmado"+num+".txt";

        try
        {
            FileWriter fw = new FileWriter(nf);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("Falhou. O saldo da  tua conta  M-Pesa e insuficiente para pagar " + mt.format(valorOP) + ". O teu saldo actual e de"  + mt.format(saldoActual) + ". M-Pesa e Facil");
            bw.newLine();
            bw.write("");
            bw.close();

        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        } catch (IOException e)
        { System.out.println(e.getMessage()); }

    //Falhou. O saldo da  tua conta  M-Pesa e insuficiente  para pagar 6,950.00MT. O teu saldo actual e de 270.12MT. M-Pesa e Facil 
    }

    public void msgPagamento_Falhado(ArrayList<OPTransferenciaCarteiraMovel> listaOP, int i)
    {
        long num = listaOP.get(i).getNumero();
        String nf = "Confirmado"+num+".txt";

        try
        {
            FileWriter fw = new FileWriter(nf);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("A tua compra DStv com o recibo"+ referencia + "teve problemas.  M-Pesa e facil!");
            bw.newLine();
            bw.write("");
            bw.close();

        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        } catch (IOException e)
        { System.out.println(e.getMessage()); }

    //A tua compra DStv com o recibo1004728035 teve problemas.  M-Pesa e facil!
    }
*/
}
