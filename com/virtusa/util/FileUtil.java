package com.virtusa.util;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {

    private static final String FOLDER = "data/";  

    public static void writeHeader(String fileName, String header){

        try{

         
            File folder = new File(FOLDER);
            if(!folder.exists()){
                folder.mkdirs();
            }

            File file = new File(FOLDER + fileName);
            if(!file.exists()){

                FileWriter writer = new FileWriter(file);
                writer.write(header + "\n");
                writer.close();
            }

        }
        catch(IOException e){
            System.out.println("Error writing header");
        }
    }

    public static void save(String data, String fileName){

        try{

            FileWriter writer = new FileWriter(FOLDER + fileName, true);
            writer.write(data + "\n");
            writer.close();

        }
        catch(IOException e){
            System.out.println("Error writing file");
        }
    }
}