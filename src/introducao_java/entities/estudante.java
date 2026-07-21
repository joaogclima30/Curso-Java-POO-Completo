package introducao_java.entities;

public class estudante {
    public double nota1;
    public double nota2;
    public double nota3;
    public double notafinal;

   public estudante (double nota1, double nota2, double nota3){
       this.nota1 = nota1;
       this.nota2 = nota2;
       this.nota3 = nota3;
   }

    public double notafinal (){
        double notafinal = nota1 + nota2 + nota3;
        return notafinal;
        }

        public String toString (){
        if (notafinal () > 60) {
            return ("Aprovado");
        }
        else
        {
         return ("Reprovado");
        }
        }

    }


