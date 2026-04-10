/**
 * @author Zubear Nassimi
 */
package ReadingFromTextFiles.Object;

import java.io.*;
import java.util.*;

public class HashmapOutputObjectFile 
{
    public static void main(String[] args) throws IOException
    {
        File                md     = new File ("cities.bin");
        FileOutputStream    stream = new FileOutputStream (md);
        ObjectOutputStream  output = new ObjectOutputStream (stream);
        
        HashMap<String, Integer> cities = new HashMap<>();
        
        cities.put("Brampton   ", 500000);
        cities.put("Mississauga", 900000);
        cities.put("Toronto    ", 800000);
        
        output.writeObject(cities);
        
        output.close();
    }
}