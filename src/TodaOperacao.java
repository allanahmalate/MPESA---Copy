import java.io.*;
//import java.util.*;
import java.util.ArrayList;

public class TodaOperacao 
{
    private ArrayList<OPTransferenciaCarteiraMovel> listaOP;
    private EscreverFicheiro ef;
    private FicheiroObjectos fo;

    public TodaOperacao()
    {
        listaOP = new ArrayList<OPTransferenciaCarteiraMovel>();
        ef = new EscreverFicheiro();
        fo = new FicheiroObjectos();
    }

    public void receberDadosTransferenciaCarteiraMovel(String tipoOP, int num_min, int num_max)
    {
        try
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            OPTransferenciaCarteiraMovel o = new OPTransferenciaCarteiraMovel(tipoOP, num_min, num_max);
            //System.out.println(o.toString());
            listaOP.add(o);
            listaOP.trimToSize();
            ef.escreverFich(listaOP, (listaOP.size()-1)); //para saber o indice do objecto recem adicionado
            fo.escreverFichOBJS(listaOP);
            br.close();
        } 
        catch (NumberFormatException b) { System.out.println(b.getMessage()); }
        catch (IOException c) { System.out.println(c.getMessage()); }
    }

    public void receberDadosTransferenciaBanco(String tipoOP, String inicio, String nomeBanco)
    {
        try
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            OPTransferenciaBanco o = new OPTransferenciaBanco(tipoOP, inicio, nomeBanco);
            System.out.println(o.toString());
            /*
            listaOP.add(o);
            listaOP.trimToSize();
            ef.escreverFich(listaOP, (listaOP.size()-1)); //para saber o indice do objecto recem adicionado
            fo.escreverFichOBJS(listaOP);
            */
            br.close();
        } 
        catch (NumberFormatException b) { System.out.println(b.getMessage()); }
        catch (IOException c) { System.out.println(c.getMessage()); }
    }

    public void receberDadosLevantamentoAgente(String tipoOP)
    {
        try
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            OPLevantamentoAgente o = new OPLevantamentoAgente(tipoOP);
            System.out.println(o.toString());
            /*
            listaOP.add(o);
            listaOP.trimToSize();
            ef.escreverFich(listaOP, (listaOP.size()-1)); //para saber o indice do objecto recem adicionado
            fo.escreverFichOBJS(listaOP);
            */
            br.close();
        } 
        catch (NumberFormatException b) { System.out.println(b.getMessage()); }
        catch (IOException c) { System.out.println(c.getMessage()); }
    }

    public void receberDadosLevantamentoATMSIMO(String tipoOP)
    {
        try
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            OPLevantamentoATMSIMO o = new OPLevantamentoATMSIMO(tipoOP);
            System.out.println(o.toString());
            /*
            listaOP.add(o);
            listaOP.trimToSize();
            ef.escreverFich(listaOP, (listaOP.size()-1)); //para saber o indice do objecto recem adicionado
            fo.escreverFichOBJS(listaOP);
            */
            br.close();
        } 
        catch (NumberFormatException b) { System.out.println(b.getMessage()); }
        catch (IOException c) { System.out.println(c.getMessage()); }
    }

    public void receberDadosLevantamentoATMPonto24(String tipoOP)
    {
        try
        {
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            OPLevantamentoATMPonto24 o = new OPLevantamentoATMPonto24(tipoOP);
            System.out.println(o.toString());
            /*
            listaOP.add(o);
            listaOP.trimToSize();
            ef.escreverFich(listaOP, (listaOP.size()-1)); //para saber o indice do objecto recem adicionado
            fo.escreverFichOBJS(listaOP);
            */
            br.close();
        } 
        catch (NumberFormatException b) { System.out.println(b.getMessage()); }
        catch (IOException c) { System.out.println(c.getMessage()); }
    }

}

/*
    import java.io.*;
    public class TodosTrabalhadores
    {
    private int n;
    
    public TodosTrabalhadores() throws IOException  
    {
        System.out.println("Introduza o numero de trabalhadores(>0):");
        n = validarInt();  
    }
    
    public void receberDados() throws IOException
    {
        int acumIdades = 0;
        int media;
        
        for(int i=0;i<n;i++)
        {
        System.out.println("Dados do "+(i+1)+" trabalhador:");
        Trabalhador t = new Trabalhador();
        
        System.out.println(t.toString());  //ou System.out.println(t);
        acumIdades += t.getIdade();  
        }
        
        media = Math.round(acumIdades/n);
        System.out.println("Media das idades:"+media);
    }
    
    public int validarInt() throws IOException
    {
        int z;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        do
        {
        z = Integer.parseInt(br.readLine());
        
        if(z<1)
            System.out.println("Erro!");
        } while(z<1);
        return z;
    }
    }
*/
