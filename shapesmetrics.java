import java.util.Scanner;

class Rectangle {
	//// Instance variables for length, width, and area
	int l;		// length of rectangle
	int w;		// width of rectangle   
	int a;		// area of rectangle
	
	// Constructor initializes length and width, then calculates area
	public Rectangle(int length, int width) {
		
		this.l = length;	// assign parameter length to instance variable l
		this.w = width;		// assign parameter width to instance variable w
		this.a = this.l * this.w;	// calculate and store area
	}
} 

class Cylinder {
	// Instance variables for height, radius, pi, and volume
	double h;		 // height of cylinder
	double p;		 // value of pi
	double r;		 // radius of cylinder
	double cylinder_volume;		// volume of cylinder
	
	// Constructor initializes values and calculates volume
	public Cylinder(double height, double radius, double pi) {
		this.h = height;		// assign height
		this.p = pi;			// assign pi value
		this.r = radius;		// radius of cylinder
		this.cylinder_volume = (this.p * Math.pow(this.r,2) * this.h);		// volume of cylinder
	}
}

class Cube {
	// Instance variables for side length and volume
	int s;		// side length of cube
	int cube_volume;	// volume of cube
	
	// Constructor initializes side and calculates volume
	public Cube(int side) {
		this.s = side;		// assign side length
		this.cube_volume = this.s * this.s * this.s;	// calculate volume
	}
}
class Sphere {
	// Instance variables for radius, pi, and volume
	double sphere_radius;		// radius of sphere
	double sphere_volume;		// volume of sphere
	double pi_sphere;			// value of pi
	
	// Constructor initializes values and calculates volume
	public Sphere(double radius,double pi) {
	this.sphere_radius = radius;		// assign radius
	this.pi_sphere = pi;				// assign pi value
	this.sphere_volume = (4.0/3.0) * this.pi_sphere * Math.pow(this.sphere_radius, 3); // calculate volume
	}
}


public class shapesmetrics {
	//main method 
	public static void main(String[] args) {
		//Scanner object to collect data from users in the program
		Scanner value_reader = new Scanner(System.in);
		//while loop which lets the program run infinitely to test different values
		while(true) {			
			//string to ask user to enter a length value for the Rectangle class 
			System.out.print("Enter an integer for Rectangle length: ");
			//int value collected to pass into 
			int rect_length = value_reader.nextInt();
			System.out.print("Enter an Integer for rectangle width: ");
			int rect_width = value_reader.nextInt();
			//while loop to allow program to fun infinitely to test different values out
			//-------------------------------------------------------------------------------------
			//double variable assigned the value of 3.14 to represent pi
			double pi = 3.14;
			//ask user to enter a cylinder radius
			System.out.print("Enter a radius: ");
			double cylinder_radius = value_reader.nextDouble();
			//ask user to enter a cylinder height value
			System.out.print("Enter a height: ");
			//variable that stores the cylinder height collected from user input
			double cylinder_height = value_reader.nextDouble();
			//ask the user to enter a cube length 
			System.out.print("Enter an int for length of sides of a cube: ");
			//variable that stores the cube length once collected from user input 
			int cube_length = value_reader.nextInt();
			//ask user to enter sphere radius
			System.out.print("Enter radius of the sphere: ");
			//varibale that stores the sphere radius once collected from user input 
			double sphere_Radius = value_reader.nextDouble();
			//Rectangle class instance object with values collected from user input
			Rectangle myRect = new Rectangle(rect_length, rect_width);
			//prints the area of the rectangle
			System.out.println("The area of the rectangle is: " + myRect.a);
			//Cylinder class instance object with values collected from user input
			Cylinder myCylinder = new Cylinder(cylinder_height, cylinder_radius, pi);
			//prints the volume of the cylinder 
			System.out.println("The volume of the cylinder is: " + myCylinder.cylinder_volume);
			//Cube class instance object with values collected from user input
			Cube myCube = new Cube(cube_length);
			//prints the volume of the cube
			System.out.println("The volume of the cube is: " + myCube.cube_volume);
			//Sphere class instance object with values collected at user input
			Sphere mySphere = new Sphere(sphere_Radius, pi);
			//prints the volume of the sphere
			System.out.println("The volume of the sphere is: " + mySphere.sphere_volume + '\n');
		}
	}

}