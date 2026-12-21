import java.util.Iterator;

void main() {
		
	/*Para entender el ejemplo del uso de StringBuilder para concatenar, vamos a utilizar una
	 * sentencia que explicaremos en profundidad en breve, que es la sentencia de control de flujo
	 * for, que se utiliza para ejecutar un grupo de sentencias*/
	/*A modo de ejemplo, para entender la sentencia for, vamos a pedir por consola que se suministre
	 * una palabra y dicha palabra la vamos a ir concatenando en una variable de tipo String hasta 
	 * que llegue al valor de 5 o la palabra recibida sea EXIT*/
	
	String palabra = IO.readln("Suministre una palabra por favor:");
	String s = "";
	
	for (int i = 0; i < 5; i++) {
		
		if (palabra.equals("EXIT"))
			break;		
		s += palabra + " ";
		palabra = IO.readln("Suministre otra palabra por favor:");
	}
	IO.println("Las palabras suministrada son: " + s);
	
}
