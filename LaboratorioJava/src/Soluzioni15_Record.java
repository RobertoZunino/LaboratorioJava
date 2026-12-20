
public class Soluzioni15_Record {
	
	public static void main(String[] args) {
	}
	
	record Punto(double x, double y) {}
	record Triangolo(Punto a, Punto b, Punto c) {}
	
	static double esercizioDistanza(Punto p, Punto q) {
		// Calcolate la distanza tra due punti.
		// Usate Math.sqrt() per la radice.
				
		return Math.sqrt((p.x-q.x)*(p.x-q.x) + (p.y-q.y)*(p.y-q.y));
	}
	
	static Punto esercizioPuntoVicino(Punto centro, Punto[] v) {
		// Trovate il punto nel vettore più vicino al centro.
		// Potete assumere che il vettore sia non vuoto.
		
		Punto p = v[0];
		int i;
		for (i = 1 ; i < v.length ; i++) {
			if (esercizioDistanza(centro, v[i])	< esercizioDistanza(centro, p)) {
				p = v[i];
			}
		}
		
		return p;
	}
	
	static double esercizioPerimetro(Triangolo t) {
		// Calcolate il perimetro.
		
		return esercizioDistanza(t.a, t.b)
			+ esercizioDistanza(t.b, t.c)
			+ esercizioDistanza(t.c, t.a);
	}

	static Punto esercizioRotazione(Punto p, double angolo) {
		// Ruotate il punto attorno all'origine del piano.
		// L'angolo è in radianti, in senso antiorario.
		// Potete usare Math.sin() e Math.cos()
		
		return new Punto(
			p.x * Math.cos(angolo) - p.y * Math.sin(angolo),
			p.x * Math.sin(angolo) + p.y * Math.cos(angolo)
		);
	}
	
	static Triangolo esercizioRotazione(Triangolo t, double angolo) {
		// Ruotate il triangolo attorno all'origine del piano, in modo
		// analogo all'esercizio precedente.
		
		return new Triangolo(
			esercizioRotazione(t.a, angolo),
			esercizioRotazione(t.b, angolo),
			esercizioRotazione(t.c, angolo)
		);
	}
	
	static void esercizioTestRotazione() {
		// Provate a ruotare qualche triangolo e stampate il perimetro
		// prima e dopo la rotazione. Se avete fatto giusto, il perimetro
		// non dovrebbe cambiare (a meno di errori di arrotondamento).
		
		Triangolo t1 = new Triangolo(
			new Punto(1.4 , 5.6),
			new Punto(10.2 , 7.7),
			new Punto(5.9 , 20.1)
		);
		System.out.println("Triangolo t1 = " + t1);
		System.out.println("Perimetro di t1 = " + esercizioPerimetro(t1));
		
		Triangolo t2 = esercizioRotazione(t1, Math.PI/4);
		System.out.println("Triangolo t2 = " + t2);
		System.out.println("Perimetro di t2 = " + esercizioPerimetro(t2));
	}
	
	// ---------------------------------------------------------------------
	
	record Metri(double valore) {}
	record Secondi(double valore) {}
	
	// La somma di Metri
	static Metri somma(Metri x, Metri y) {
		return new Metri(x.valore + y.valore);
	}
	
	// La somma di Secondi
	static Secondi somma(Secondi x, Secondi y) {
		return new Secondi(x.valore + y.valore);
	}
	
	record MetriAlSecondo(double valore) {}
	
	static MetriAlSecondo somma(MetriAlSecondo x, MetriAlSecondo y) {
		return new MetriAlSecondo(x.valore + y.valore);
	}
	
	static Metri prodotto(MetriAlSecondo x, Secondi y) {
		return new Metri(x.valore * y.valore);
	}
	
	static Metri prodotto(Secondi x, MetriAlSecondo y) {
		return new Metri(x.valore * y.valore);
	}
	
	static MetriAlSecondo divisione(Metri x, Secondi y) {
		return new MetriAlSecondo(x.valore / y.valore);
	}
	
	static void esercizioVelocità() {
		// Aggiungete un record Velocità che rappresenta metri al secondo.
		// Create opportune operazioni per consentire somme, prodotti
		// e divisioni dove ha senso farlo (e non dove non avrebbe senso).
		// Fate qualche test per le vostre nuove funzioni.
		
		MetriAlSecondo v1 = divisione(new Metri(4), new Secondi(10));
		MetriAlSecondo v2 = divisione(new Metri(6), new Secondi(5));
		MetriAlSecondo v3 = somma(v1, v2);
		Metri m = prodotto(v3, new Secondi(123));
		
		System.out.println(v1);
		System.out.println(v2);
		System.out.println(v3);
		System.out.println(m);
	}
}
