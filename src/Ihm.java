import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;

public class Ihm {
    public static void main(String[] args) {
        try {
            Path chemin = Paths.get("source.bin");
            int taille = aleatoire(5,90);
            System.out.println(taille);
            double[] doubles = new double[taille];
            for (int i = 0; i < taille; i++) {
                doubles[i] = aleatoire(5,90) * 0.25;
            }
            OutputStream os = Files.newOutputStream(chemin);
            BufferedOutputStream bw = new BufferedOutputStream(os);
            DataOutputStream dos = new DataOutputStream(bw);
            dos.writeInt(taille);
            for (int i = 0; i < doubles.length; i++) {
                dos.writeDouble(doubles[i]);
            }
            dos.close();
            InputStream is = Files.newInputStream(chemin);
            BufferedInputStream br = new BufferedInputStream(is);
            DataInputStream dis = new DataInputStream(br);
            int nbrDouble = dis.readInt();
            double mini = Double.MAX_VALUE;
            double maxi = Double.MIN_VALUE;
            double totale = 0;


            for (int i = 0; i < nbrDouble; i++) {
                double doubleActuelle = dis.readDouble();
                System.out.printf("%-10.2f %-5d \n",doubleActuelle, (i+1));
                totale += doubleActuelle;
                if  (doubleActuelle < mini) {
                    mini = doubleActuelle;
                } else if (doubleActuelle > maxi) {
                    maxi = doubleActuelle;
                }

            }
            System.out.println("Min : " + mini + " Max : " + maxi + " Moyenne " + (float)totale/nbrDouble);
            /*while(dis.available() > 0) {
                double toto =  dis.readDouble();
                list.add(toto);
                System.out.println(toto);
            }
            dis.close();
            list.sort(Double::compareTo);
            System.out.println("Le premier double est :" + list.getFirst());
            System.out.println("Le dernier double est : " + list.getLast());

            double moyenne = 0;
            for(Double d : list) {
                moyenne += d;
            }
            System.out.println("La moyenne est:  " + moyenne/list.size());*/
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static int aleatoire (int min, int max) {
        return (int)(Math.random() * (max - min + 1)) + min;
    }
}
