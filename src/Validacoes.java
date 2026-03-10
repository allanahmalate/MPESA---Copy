import java.io.*;

public class Validacoes
{
    private BufferedReader br;

    public Validacoes() { br = new BufferedReader(new InputStreamReader(System.in));}

    ///  Validacao de byte
    public byte validarByte(byte min, byte max)
	{
		byte z=0;
		
		do
		{
		  //System.out.println(msg);
		  try
		  { z = Byte.parseByte(br.readLine()); }
		  catch(NumberFormatException a) { System.out.println(a.getMessage()); }
		  catch(IOException c) { System.out.println(c.getMessage()); }
		  if(z<min || z>max)
			System.out.println("Erro!");
		} while(z<min || z>max);
		return z;
	}
    ///  Valor desejado para levantar,transferir
    public float validarFloat(int a, int b,String msg)
	{
		float z=0;
		
		do
		{
		  System.out.println(msg);
		  try
		  {
		    z = Float.parseFloat(br.readLine());
		  }
		  catch(NumberFormatException n)
		  {
			System.out.println(n.getMessage());  
		  }
		  catch(IOException e)
		  {
			System.out.println(e.getMessage());
		  }
		  if(z<a || z>b)
			System.out.println("Erro!");
		} while(z<a || z>b);
		return z;
	}
    ///  Validar numero de telefone
    public long validarNumero(int a, int b,String msg)
	{
		long z=0;
		
		do
		{
		  System.out.println(msg);
		  try
		  {
		    z = Long.parseLong(br.readLine());
		  }
		  catch(NumberFormatException n)
		  {
			System.out.println(n.getMessage());  
		  }
		  catch(IOException e)
		  {
			System.out.println(e.getMessage());
		  }
		  if(z<a || z>b)
			System.out.println("Erro!");
		} while(z<a || z>b);
		return z;
	}
    ///  Validacao de PIN
    public String validarPIN(String msg)
	{
	String z="";
	
	do
	{
		System.out.println(msg);
		try
		{ z = br.readLine(); }
		catch(NumberFormatException a) { System.out.println(a.getMessage()); }
		catch(IOException c) { System.out.println(c.getMessage()); }
		if(z.length() != 4)
		System.out.println("Erro!");
	} while(z.length()!= 4);
	return z;
	}
    ///  Validacao de String Size
    public String validarStringSize(byte size, String msg)
	{
		String z="";
		
		do
		{
		  System.out.println(msg);
		  try
		  { z = br.readLine(); }
		  catch(NumberFormatException a) { System.out.println(a.getMessage()); }
		  catch(IOException c) { System.out.println(c.getMessage()); }
		  if(z.length() != size)
			System.out.println("Erro!");
		} while(z.length()!= size);
		return z;
	}
    /// Validacao de NIB
    public String validarNIB(String inicio, String msg)
	{
		String z="";
		
		do
		{
		  System.out.println(msg);
		  try
		  { z = br.readLine(); }
		  catch(NumberFormatException a) { System.out.println(a.getMessage()); }
		  catch(IOException c) { System.out.println(c.getMessage()); }
		  if(z.length()!=21 && z.substring(0,4).equals(inicio))
			System.out.println("Erro!");
		} while(z.length()!=21 && z.substring(0,4).equals(inicio));
		return z;
	}
    
   /*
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
    */

}
