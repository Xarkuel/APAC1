package com.ieseljust.ad.figures;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;

class FileManager {

    public FileManager() {

    }


    private boolean validaInt(String s) {
        try {
            Integer.parseInt(s);
        } catch (NumberFormatException | NullPointerException e) {
            return false;
        }
        // only got here if we didn't return false
        return true;
    }

    public Boolean Exists(String file) {
        /**
         * **************************************
         * TO-DO: Mètode a implementar: * Retorna si el fitxer existeix o no *
         * ***************************************
         */

        // Comentar o elimina aquestes línies quan implementeu el mètode

        File f = new File(file);
        return f.exists() && !f.isDirectory();

    }

    public Escena importFromText(String file) {

        /**
         * *********************************************************
         * TO-DO: Mètode a implementar: * Llegirà el fitxer indicat, en format
         * text, i importarà * la llista de figures. *
         * **********************************************************
         */
        /*
            dimensions 500 500
            rectangle 10 10 480 480 #ccccee
            cercle 250 250 100 #aaaaaa
         */
        Escena escena = new Escena();
        try (BufferedReader reader =new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = reader.readLine()) != null){
                String[] parts = linea.split(" ");

                if (parts[0].equals("dimensions")) {
                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    escena.setTamX(x);
                    escena.setTamY(y);
                } else {
                    switch (parts[0]){
                        case "cercle" -> {
                            int x = Integer.parseInt(parts[1]);
                            int y = Integer.parseInt(parts[2]);
                            int radi = Integer.parseInt(parts[3]);
                            String color = parts[4];

                            Cercle cercle = new Cercle(x, y, radi, color);
                            escena.add(cercle);
                        }
                        case "rectangle" -> {
                            int x = Integer.parseInt(parts[1]);
                            int y = Integer.parseInt(parts[2]);
                            int alt = Integer.parseInt(parts[3]);
                            int llarg = Integer.parseInt(parts[4]);
                            String color = parts[5];

                            Rectangle rectangle = new Rectangle(x, y, alt, llarg, color);
                            escena.add(rectangle);
                        }
                        case "linia" -> {
                            int x = Integer.parseInt(parts[1]);
                            int y = Integer.parseInt(parts[2]);
                            int x2 = Integer.parseInt(parts[3]);
                            int y2 = Integer.parseInt(parts[4]);
                            String color = parts[5];

                            Linia linia = new Linia(x, y , x2, y2, color);
                            escena.add(linia);

                        }
                    }
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return escena;

    }

    public Escena importFromObj(String file)  {

        /**
         * **********************************************************************
         * TO-DO: Mètode a implementar: * Llegirà el fitxer indicat, en format
         * d'objectes seriats, i importa * la llista de figures. *
         * **********************************************************************
         */
        // Comentar o elimina aquestes línies quan implementeu el mètode
//       Escena escena = null;
//       return escena;



        Escena escena = null;
        try ( ObjectInputStream f = new ObjectInputStream(new FileInputStream(file))) {

                escena = (Escena) f.readObject();
                return escena;


        } catch (ClassNotFoundException | IOException e) {
            System.out.println("Error al importar el fitxer "+file);
            throw new RuntimeException(e);
        }

    }

    public Boolean exportText(Escena escena, String file) {

        /**
         * ************************************************
         * TO-DO: Mètode a implementar: * exporta l'escena donada a un fitxer de
         * text, * en format per poder ser importat posteriorment.*
         * ************************************************
         */
        // Comentar o elimina aquestes línies quan implementeu el mètode
       try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
           writer.println("dimensions " + escena.getX() + " " + escena.getY());
           for (Figura figura : escena.LlistaFigures) {
               writer.println(figura);
           }

           System.out.println("Figures guardades al fitxer: " + file);
           return true;

       }
       catch (IOException e){
           System.out.println("Error al escriure el fitxer de tecxt" + e.getMessage());
           return false;
       }

    }

    public Boolean exportObj(Escena escena, String file) {

        /*
         * **********************************************************
         * TO-DO: Mètode a implementar: * exporta l'escena donada a un fitxer
         * binari d'objectes, * per poder ser importat posteriorment. *
         * **********************************************************
         */
        // Comentar o elimina aquestes línies quan implementeu el mètode

//        ObjectOutputStream

        try (ObjectOutputStream f = new ObjectOutputStream(new FileOutputStream(file))){

            f.writeObject(escena);
            System.out.println("Fixter exportat correctament a "+ file);
            return true;

        } catch (IOException e) {

            System.out.println("Error al exportar el fitxer" + file);
            return false;

        }


//        boolean out = false;
//
//        return out;



    }

    public Boolean exportSVG(Escena escena, String file) {
        /*
         * **********************************************************
         * TO-DO: Mètode a implementar: * exporta l'escena donada a un fitxer
         * SVG (format XML). * El fitxer s'haurà de poder obrir amb Inkscape. *
         * **********************************************************
         */
        /*
            <?xmlversion="1.0"encoding="UTF-8"standalone="no"?> 2 <svgheight="500"width="500">
            <rect fill="#ccccee" height="480" width="480" x="10" y="10"/>
            <circle cx="250" cy="250" fill="#aaaaaa" r="100"/>
            <line stroke="#aaaaaa" stroke-width="3" x1="50" x2="450" y1="250" y2="250"/>
            <line stroke="#aaaaaa" stroke-width="3" x1="50" x2="50" y1="50" y2="
            450"/>
            <line stroke="#aaaaaa" stroke-width="3" x1="450" x2="450" y1="40" y2= "450"/>
            </svg>
         */

        // Comentar o elimina aquestes línies quan implementeu el mètode
//        boolean out = false;
//
//        return out;

        try(PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            writer.println("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"no\"?>");
            writer.println("<svg width=\"" + escena.getX() + "\" height=\"" + escena.getY() + "\" xmlns=\"http://www.w3.org/2000/svg\">");
            for ( Figura fig : escena.LlistaFigures ) {

                if (fig instanceof Cercle cercle) {

                    writer.println("<circle cx=\"" + cercle.getXini()+ "\" cy=\"" +cercle.getYini() + "\" r=\"" + cercle.getRadi() + "\" fill=\"" + cercle.color + "\" />" );

                } else if (fig instanceof Rectangle rectangle) {
                    writer.println("<rect x=\"" + rectangle.posicio.getX()+ "\" y=\"" + rectangle.posicio.getY() + "\" width=\"" + rectangle.getLlarg() + "\" height=\"" + rectangle.getAlt() + "\" fill=\"" + rectangle.color + "\" />" );
                } else if (fig instanceof Linia linia) {
                    writer.println("<line  x1=\"" + linia.posicio.getX()+ "\" y1=\"" + linia.posicio.getY() + "\" x2=\"" + linia.getVectorX() + "\" y2=\"" + linia.getVectorY() + "\" stroke=\"" + linia.color + "\" />" );

                }

            }
            writer.println("</svg>");
            return true;
        } catch (IOException e) {

            return false;
        }

    }

    public Boolean exportJSON(Escena escena, String filename) {

        /*
         * **********************************************
         * TO-DO: Mètode a implementar: * exporta l'escena donada a un fitxer
         * JSON. * **********************************************
         */
        // Comentar o elimina aquestes línies quan implementeu el mètode
//        boolean out = false;
//
//        return out;
        JSONObject arrelJSN = new JSONObject();
        JSONObject escenaJSN = new JSONObject();
        JSONObject dimJSN = new JSONObject();

        dimJSN.put("x", escena.getX());
        dimJSN.put("y", escena.getY());

        JSONArray figuresJSN = new JSONArray();

        for ( Figura fig : escena.LlistaFigures ) {
                JSONObject fig_json = new JSONObject();

                if (fig instanceof Cercle cercle) {
                    fig_json.put("tipo", "cercle");
                    fig_json.put("x", cercle.posicio.getX());
                    fig_json.put("y", cercle.posicio.getY());
                    fig_json.put("radi", cercle.getRadi());
                    fig_json.put("color", cercle.color);

                } else if (fig instanceof Rectangle rectangle) {
                    fig_json.put("tipo", "rectangle");
                    fig_json.put("x", rectangle.posicio.getX());
                    fig_json.put("y", rectangle.posicio.getY());
                    fig_json.put("llarg", rectangle.getLlarg());
                    fig_json.put("alt", rectangle.getAlt());
                    fig_json.put("color", rectangle.color);
                } else if (fig instanceof Linia linia) {
                    fig_json.put("tipo", "linia");
                    fig_json.put("x", linia.posicio.getX());
                    fig_json.put("y", linia.posicio.getY());
                    fig_json.put("x2", linia.getVectorX());
                    fig_json.put("y2", linia.getVectorY());
                    fig_json.put("color", linia.color);
                }

                figuresJSN.put(fig_json);

        }
        try(FileWriter file = new FileWriter(filename)) {

            arrelJSN.put("escena", escenaJSN);
            escenaJSN.put("dimensions",dimJSN);
            escenaJSN.put("figures", figuresJSN);

            file.write(arrelJSN.toString(4));
            return true;
        } catch (IOException e){
            return false;
        }
    }

}
