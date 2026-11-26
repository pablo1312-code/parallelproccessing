package ejerciciorepaso; 

import java.io.*;

public class CopiarArchivo {

    public static void copiar(String origen, String destino, boolean reemplazar) throws IOException {
        File o = new File(origen);
        File d = new File(destino);

        if (d.isDirectory()) {
            d = new File(d, o.getName());
        }
        if (d.exists() && !reemplazar) {
            throw new IOException("El destino ya existe");
        }

        FileInputStream in = new FileInputStream(o);
        FileOutputStream out = new FileOutputStream(d);
        int b;
        while ((b = in.read()) != -1) {
            out.write(b);
        }
        in.close();
        out.close();
    }

    public static void main(String[] args) {
        try {
            FileWriter w = new FileWriter("datos.txt");
            w.write("hola");
            w.close();
            new File("copias").mkdir();

            copiar("datos.txt", "copias", true);
            System.out.println("Copiado");

            copiar("datos.txt", "copias", false);
            System.out.println("Esto no sale");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
