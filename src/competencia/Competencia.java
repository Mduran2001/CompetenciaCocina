package competencia;

import javax.swing.JOptionPane;

public class Competencia {

    public static void main(String[] args) {
        //Menu , se ingresa el (do while) ademas con el (switch), 
        //Primero se muestra en un mensaje las opciones a la cuales se puede ingresar 
        //Despues en el (switch) se llama a los metodos en otra clase
        int opt;
        do {
            opt = Integer.parseInt(JOptionPane.showInputDialog("""
                                                             1)	Agregar Participantes.
                                                             2)	Mostrar Participantes.
                                                             3)	Editar Participante.
                                                             4)	Final de la Competencia.
                                                             5)	Salir.
                                                             """));
            //Aqui se llama a la clase Gestion-acompañado de el metodo que se va a efectuar
            switch (opt) {
                case 1:
                    Gestion.agregarParticipante();
                    break;
                case 2:
                    Gestion.mostrarParticipantes();
                    break;
                case 3:
                    Gestion.editarParticipante();
                    break;
                case 4:
                    Gestion.finalCompetencia();
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, " Gracias por usar el sistema");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, " Opcion no valida ");
            }
        } while (opt != 5);

    }
}
