/*
import java.io.*;
import java.util.*;
import java.io.*;

public class TodosCliente
{
    private Cliente[] array;
    private int cont;

    public TodosCliente()
    {
        array = new Cliente[100];
        cont = 0;
    }

    public void lerDoFich(String nf)
    {
        StringTokenizer str;
        String linha = "", nome;
        long numero;
        float saldo;
        int pin,id;
        boolean ativo;
        try
        {
            FileReader fr = new FileReader(nf);
            BufferedReader br = new BufferedReader(fr);
            linha = br.readLine();
            while (linha != null)
            {
                str = new StringTokenizer(linha,";");
                id = Integer.parseInt(str.nextToken());
                nome = str.nextToken();
                numero = Long.parseLong(str.nextToken());
                saldo = Float.parseFloat(str.nextToken());
                pin = Integer.parseInt(str.nextToken());
                ativo = Boolean.parseBoolean(str.nextToken());

                array[cont] = new Cliente(id,nome,numero,saldo,pin,ativo);
                cont++;
                linha = br.readLine();
            }
            System.out.println("Os dados foram lidos com sucesso "+nf);
            br.close();
        } catch (FileNotFoundException e)
        {
            System.out.println(e.getMessage());
        } catch (NumberFormatException nb)
        {
            System.out.println(nb.getMessage());
        }catch (IOException i)
        {
            System.out.println(i.getMessage());
        }

    }
}
*/