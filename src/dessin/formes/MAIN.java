package dessin.formes;

public class MAIN {
	 public static void main(String[] args) {
	        Forme[] formes = new Forme[] {
	            new Cercle("Rouge", 5.0),
	            new Rectangle("Bleu", 4.0, 3.0),
	            new Triangle("Vert", 6.0, 2.5),
	            new Forme("Noir")
	        };

	        for (Forme f : formes) {
	            f.dessiner();
	        }
	    }
	}

	class Forme {
	    protected String couleur;

	    public Forme(String couleur) {
	        this.couleur = couleur;
	    }

	    public void dessiner() {
	        System.out.println("Dessiner une forme de couleur " + couleur);
	    }
	}

	class Cercle extends Forme {
	    private double rayon;

	    public Cercle(String couleur, double rayon) {
	        super(couleur);
	        this.rayon = rayon;
	    }

	    public void dessiner() {
	        System.out.println("Dessiner un cercle de couleur " + couleur + " et de rayon " + rayon);
	    }
	}

	class Rectangle extends Forme {
	    private double largeur, hauteur;

	    public Rectangle(String couleur, double largeur, double hauteur) {
	        super(couleur);
	        this.largeur = largeur;
	        this.hauteur = hauteur;
	    }

	
	    public void dessiner() {
	        System.out.println("Dessiner un rectangle de couleur " + couleur + ", largeur=" + largeur + ", hauteur=" + hauteur);
	    }
	}

	class Triangle extends Forme {
	    private double base, hauteur;

	    public Triangle(String couleur, double base, double hauteur) {
	        super(couleur);
	        this.base = base;
	        this.hauteur = hauteur;
	    }

	 
	    public void dessiner() {
	        System.out.println("Dessiner un triangle de couleur " + couleur + ", base=" + base + ", hauteur=" + hauteur);
	    }
	}

