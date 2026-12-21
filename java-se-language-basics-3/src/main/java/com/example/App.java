void main() {
	/*Tipos de dato y operadores*/
	
	byte a = 20;
	short b = 20;
	
	/*La expresión siguiente causa un error porque los operandos se convierten al tipo int y no se puede
	 *  almacenar un int en un short. Para solucionarlo, se debe hacer un Type Casting, que en castellano 
	 *  en las empresas se le denomina CASTEO (forzar a convertir a un tipo de dato concreto)*/
	//short resultado = a + b;
	
	//La expresión anterior con un Type Casting o un CASTEO sería:
	short resultado = (short) (a+b);
	
	//Las sentencias de asignación compuestas (compound statements)
	int x = 4;
	x = x + 6;
	
	IO.println(x);
	
	/*x = x + 6; esta sentencia no lo vamos a encontrar así en el cdigo de java pues, aunque es perfectamente
	 *  válido, utilkizar una sentencia de asignación compuesta es lo sugerido, no porque sea mas compacta, 
	 *  sino por la conversión de tipo implicita que hace que se evite el CASTEO*/
	x += 6;
	
	short xx = 40;
	long yy = 20L;
	/*xx = xx + yy; Esto daría error porque el resultado lo convierte en un long y lo intenta almacenar en 
	 * un shor que no tiene capacidad para almacenar un long, sin embargo, la siguiente expresión no dará error
	 *  ya que hace un casteo automático: */
	xx += yy;
	
	/*El casteo debe ser evitado en la medida de lo posible ya que no redondea, trunca la cifra mas grande
	 * para que entre en un tipo de dato más pequeño, perdiendo datos en el proceso*/
	
	
	/*OPERADOR DE AUTO INCREMENTO Y AUTO DECREMENTO
	 * 
	 * Para su explicación utilizaremos una herramienta que se llama JSHELL que antes no existia en java.
	 * En Python ha existido siempre, pero en java está disponible solo desde hace algunas versiones.
	 * JSHELL ermite evaluar expresiones complejas sin tener que crear métodos main ni clases*/
	/*Cuando es operador de autoincremento (++) o auto decremento (--) está solo en una expresión, da 
	 * exactamente igual que vaya delante o detrás del número o variable, sin embargo, no es así caundo 
	 * está en una expresión conjuntamente con otros operadores*/
	int z = 1;
	//En estos 2 casos da igual que el ++ esté delante o detrás:
	++z;
	z++;
	
	//En una expresión sí que importa donde esté el ++:
	int j = 3 + ++z; //Puesto que z vale 3, con el ++ su valor es 4 y el resultado de esa operación es 7
	j = 3 + z++; //En este caso se hace primero la operación por lo que, puesto que z valía 4, j vadría 7 otra vez, pero z ahora vele 5 
}
