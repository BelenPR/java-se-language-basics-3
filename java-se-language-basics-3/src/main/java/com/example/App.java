import java.util.Iterator;

void main() {
		
	/*Ejemplo de uso de StringBuilder para concatenar todas las letras del alfabeto en una variable
	 * y comprobar que no se generan variables temporales a diferencia de si se implementa con un 
	 * tipo String*/
	StringBuilder sb = new StringBuilder();
	
	for (char letra = 'a'; letra <= 'z'; letra++) {
		sb.append(letra);
	}
	
	IO.println(sb.toString());
}
