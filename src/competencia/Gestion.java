package competencia;

import javax.swing.JOptionPane;

public class Gestion {

    private static Cocinero cocineros[] = new Cocinero[5];

    // En este metodo se agregan Nombre, edad y tipo de Cocinero(Novato, Amateur, Profecional, Experto)
    public static void agregarParticipante() {

        for (int i = 0; i < cocineros.length; i++) {
            String nombreCocinero = JOptionPane.showInputDialog("Ingrese el nombre del cocinero #:" + (i + 1));
            int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad del cocinero #:" + (i + 1)));
            TipoCocinero tipo = getTipoCocinero(i + 1);
            cocineros[i] = new Cocinero(nombreCocinero, edad, tipo);
        }
        JOptionPane.showMessageDialog(null, " Cocineros agregados con exito.");
    }
    // En este metodo se muestran los participantes , Nombre, edad y tipo de Cocinero(Novato, Amateur, Profecional, Experto)
    //Ademas de que se muestra en el - if(cocineros[0]==null) - que si no hay participantes ingresados no se puede mostrar nada y que debes ingresarlos
    public static void mostrarParticipantes() {
        if (cocineros[0] == null) {
            JOptionPane.showMessageDialog(null, "En este momento no se encuentra ningun cocinero registrado , debera agregarlo primero .");
            return;
        }
        //Aqui se muestran los participantes
        for (int i = 0; i < cocineros.length; i++) {
            System.out.println("**********Participante #" + (i + 1) + "**********" + "\n"
                    + "Nombre:" + cocineros[i].getNombre() + "\n"
                    + "Edad:" + cocineros[i].getEdad() + "\n"
                    + "Tipo de Cocinero:" + cocineros[i].getTipo() + "\n"
            );
            System.out.println("Puntos:");
            cocineros[i].mostrarPuntos();
        }

    }
    //En este metodo se editan los participantes , Nombre, edad y tipo de Cocinero(Novato, Amateur, Profesional, Experto)
    //Con la misma condicion de que si no hay participantes debes ingresarlos .
    public static void editarParticipante() {
        if (cocineros[0] == null) {
            JOptionPane.showMessageDialog(null, "No hay cocineros en el sistema");
            return;
        }
        String nombreCocinero = JOptionPane.showInputDialog("Ingrese el nombre del cocinero que desea editar");
        boolean encontrado = false;
        for (int i = 0; i < cocineros.length; i++) {
            if (cocineros[i].getNombre().equalsIgnoreCase(nombreCocinero)) {
                int valorBtn = JOptionPane.showOptionDialog(
                        null,
                        "Seleccione que dato desea actualizar",
                        "Actualizar",
                        JOptionPane.DEFAULT_OPTION,
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        new String[]{"Nombre", "Edad", "Tipo de Cocinero"},
                        "Nombre");
                switch (valorBtn) {
                    case 0:
                        String nombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre #:" + (i + 1));
                        cocineros[i].setNombre(nombre);
                        break;
                    case 1:
                        int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la nueva edad #:" + (i + 1)));
                        cocineros[i].setEdad(edad);
                        break;
                    case 2:
                        TipoCocinero tipo = getTipoCocinero(i + 1);
                        cocineros[i].setTipo(tipo);
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "No se edito ningun dato");
                }
                encontrado = true;
            }
        }
        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontro ningun cocinero con el nombre :" + nombreCocinero);
        }
    }
// En este metodo se muestra toda la informacion antes solicitada , mas que lleva la suma y multiplicacion de los puntos
    public static void finalCompetencia() {
         if (cocineros[0] == null) {
            JOptionPane.showMessageDialog(null, "No hay cocineros en el sistema");
            return;
    }
         for (int i = 0; i < cocineros.length; i++) {
             System.out.println("*************Participantes # "+(i+1)+" **********");
             System.out.println("Nombre :"+cocineros[i].getNombre()+".");
             System.out.println("Puntos Totales :"+cocineros[i].getPuntosTotales()+"/90.");
             System.out.println("Bono por tipo :"+cocineros[i].getTipo()+" es de :"+cocineros[i].getBono());
             System.out.println("Puntos Finales :"+ cocineros[i].getPuntosFinales());
             
        }
    }

    //En este metodo se genera para seleccionar el tipo de Cocinero (Novato, Amateur, Profesional, Experto)
    private static TipoCocinero getTipoCocinero(int num) {
        TipoCocinero tipo = TipoCocinero.Amateur;

        int valorBtn = JOptionPane.showOptionDialog(
                null,
                "Seleccione un tipo de cocinero #" + num,
                "Tipo de Cocinero",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                new String[]{"Novat", "Amateur", "Profesional", "Experto"},
                "Novato");

        switch (valorBtn) {
            case 0:
                return TipoCocinero.Novato;
            case 1:
                return TipoCocinero.Amateur;
            case 2:
                return TipoCocinero.Profesional;
            case 3:
                return TipoCocinero.Experto;
            default:
                return TipoCocinero.Amateur;
        }
    }
}
