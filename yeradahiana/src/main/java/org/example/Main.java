import java.util.Scanner;

public claMain{
    public static void main(String[] args) {
        String correo = "leagotty28";
        String contraseña = "feliz24";
        Integer contador = 0;
        while (contador < 4) ;

        Scanner leerteclado = new Scanner(System.in);
        System.out.println("comfirme su usuario 🤷‍♀️");
        String nombredigitado = leerteclado.nextLine();
        System.out.println("confirma tu contraseña👍");
        String contraseñadigitada = leerteclado.nextLine();

        if (nombredigitado.equals(nombredigitado) && contraseñadigitada.equals(contraseñadigitada)) {
            System.out.println("exitos bienvenido");



        }else{
            System.out.println("datos malos no puedes ingresar");
            contador++;
        }

    }

    }

