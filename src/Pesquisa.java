/*public class Pesquisa
{
  private Validacoes v;
  public Pesquisa() { v = new Validacoes(); }
  
  public int pesquisarObjectoNum(Conta [] array, int cont)
  {
	long num = v.validarLong(819999999, 880000000,"Introduza o número de telefone (sem espaco entre os digitos): +258 ");
	long numProc = 258000000000L;
	numProc += num;

		for(int i=0;i<cont;i++)
		{
		  if(array[i].getNumero()==numProc)
			return i;  
		}
		return -1;
  }
}
  */
 /*
 IDEIA 
 Na classe operacoes, pesquisar numero no array de objectos ou arraylist e depois retornar o indice do numero pesquisado, nao sair do loop ate ter nr valido
 Na classe operacoes precisamos de numero, nome, saldo actual do numero pesquisado
  */