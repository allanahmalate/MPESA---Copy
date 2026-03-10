import java.io.*;
import java.util.ArrayList;
public class FicheiroObjectos
{
  private String nf;

  public FicheiroObjectos() 
  {
    nf = "HistoricoOperacoes.dat";
  }
  
  public ArrayList<OPTransferenciaCarteiraMovel> lerFObj(ArrayList<OPTransferenciaCarteiraMovel> ar)
  {
	ArrayList<OPTransferenciaCarteiraMovel> arr = null;

	try
	{
	  FileInputStream f = new FileInputStream(nf);
	  ObjectInputStream o = new ObjectInputStream(f);
	  
	  arr = (ArrayList<OPTransferenciaCarteiraMovel>) o.readObject(); //O aviso n quer dzr nada
	  o.close();
	  System.out.println("Ficheiro de Objectos lido com sucesso!");
	}
	catch(FileNotFoundException a) { System.out.println("Ficheiro de objectos nao foi encontrado!"); }
	catch(ClassNotFoundException d) { System.out.println(d.getMessage()); }
	catch(IOException c) { System.out.println(c.getMessage()); }
	return arr;
  }

      public void escreverFichOBJS(ArrayList<OPTransferenciaCarteiraMovel> lista)
    {
        try
        {
            FileOutputStream f = new FileOutputStream(nf);
            ObjectOutputStream s = new ObjectOutputStream(f);
            s.writeObject(lista);
            System.out.println("Ficheiro de objectos gravado com sucesso!");
            s.close();
        }
        catch(IOException n) { System.out.println(n.getMessage()); }
    }
}