import java.util.Iterator;

void main() {
	/*El tipo String es inmutable.
	 * 
	 * INMUTABLE quiere decir que una vez construido no se puede modificar como 
	 * por ejemplo sí se puede modificar el tipo record.
	 * 
	 * En la mayoría de las ocasiones, utilizar un tipo string es correcto, pero si vamos a
	 * realizar algún tipo de operación de concatenación de cadenas de caracteres, utilizar
	 * un tipo String daría como resultado la generación de una gran cantidad de variables
	 * temporales que te podrían consumir mucha memoria, en cuyo caso, en lugar de utilizar 
	 * un tipo String, se debe usar un StringBuilder que sí es mutable y no genera variables 
	 * temporales que agotarían la memoria del equipo*/
	
	//Utilizar el tipo StringBuilder
	StringBuilder s = new StringBuilder("Victor");
	s.append("Rafael");
	s.append(" Machado");
	IO.println(s.toString());
	
	/*Para entender el ejemplo del uso de StringBuilder para concatenar, vamos a utilizar una
	 * sentencia que explicaremos en profundidad en breve, que es la sentencia de control de flujo
	 * for, que se utiliza para ejecutar un grupo de sentencias*/
	/*A modo de ejemplo, para entender la sentencia for, vamos a pedir por consola que se suministre
	 * una palabra y dicha palabra la vamos a ir concatenando en una variable de tipo String hasta 
	 * que llegue al valor de 10 o la palabra recibida sea EXIT*/
	
}
