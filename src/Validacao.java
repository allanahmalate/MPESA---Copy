import java.io.*;

public class Validacao
{
    private BufferedReader br;

    public Validacao()
    {
        br = new BufferedReader(new InputStreamReader(System.in));
    }


    ///  Validacao do Pin
    public int pin(int pin)
    {
        int x = 0;
        do
        {
            try
            {
                System.out.println("Introduza o pin");
                x = Integer.parseInt(br.readLine());
                if (x != pin)
                {
                    System.out.println("Pin Incorrecto");
                }

            } catch (NumberFormatException e)
            {
                System.out.println(e.getMessage());
            } catch (IOException i)
            {
                System.out.println(i.getMessage());
            }
        } while (x != pin);
        return x;
    }

    ///  Valor desejado para levantar,transferir
    public int valor(float saldo)
    {
        int x = 0;
        do
        {
            System.out.println("Introduza o valor");
            try
            {
                x = Integer.parseInt(br.readLine());
            } catch (NumberFormatException n)
            {
                System.out.println(n.getMessage());
            } catch (Exception e)
            {
                System.out.println(e.getMessage());
            }
            if (x > saldo)
                System.out.println("Saldo Insuficiente por favor recarregue a sua conta");
        } while (x > saldo);
        return x;
    }

        ///  Validar numero de telefone
        public long telefoneCliente()
        {
            long x=0;
            do
            {
                System.out.println("Introduza o seu nuemero de telefone +258");
                try
                {
                    x = Long.parseLong(br.readLine());

                } catch (Exception e)
                {
                    System.out.println(e.getMessage());
                }
                if (x < 820000000 || x > 879999999)
                    System.out.println("Erro!");
            } while (x < 820000000 || x > 879999999);
            return x;
        }



}
