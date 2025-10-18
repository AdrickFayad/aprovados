package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Student;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Quantos alunos serão digitados? ");
		int n = sc.nextInt();
		Student [] vect = new Student[n];
		
		for(int i =0; i<n; i++) {
			System.out.println("Digite nome, primeira e segunda nota do "+(i+1)+"o aluno:");
		
			String name = sc.next();
			double n1 = sc.nextDouble();
			double n2 = sc.nextDouble();
			vect[i]= new Student(name, n1, n2);
		}
		System.out.println("Alunos aprovados:");
		for (int i =0; i<n; i++) {
			double media = (vect[i].getN1() + vect[i].getN2())/2;
			if (media >= 6.0) {
				System.out.println(vect[i].getName());
			}
		}
		
		sc.close();
		}

}
