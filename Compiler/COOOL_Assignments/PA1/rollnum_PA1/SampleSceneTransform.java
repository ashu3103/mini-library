import java.util.Map;
import java.lang.String;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import soot.SceneTransformer;
import soot.Scene;
import soot.SootClass;
import soot.SootField;
import soot.SootMethod;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.io.BufferedWriter;

    public class SampleSceneTransform extends SceneTransformer {


    /**
     * This method is invoked by Soot once the entire program has been loaded.
     * Implement your analysis logic here to iterate over all application classes
     * and print the required information in the specified format.
     */
    @Override
    protected void internalTransform(String phaseName, Map<String, String> options) {
        // get the path of the file
        Path path = Path.of("testcases/Test.txt");
        
        // get scene instance
        Scene scene = soot.Scene.v();
        
        List<String> class_names = new ArrayList<>(List.of()); 

        for (SootClass cl: scene.getApplicationClasses()) {
            String name = cl.getName();
            
            if (name == "Test") continue; // skip Test class
                    
            class_names.add(name);
        }
        
        Collections.sort(class_names); // inplace sort

        for (String cl_name: class_names) {
            SootClass cls = scene.loadClass(cl_name, SootClass.BODIES);
        
            System.out.println("CLASS " + cls.getName());
            System.out.println("FIELDS");
            // get fields
            for (SootField f: cls.getFields()) {
                System.out.println(f.getDeclaringClass().getName() + "::" + f.getType().toString() + " " + f.getName());                
            }
            
            System.out.println("METHODS");
            for (SootMethod m: cls.getMethods()) {
                int num_args = m.getParameterCount();
                String args = "";
                for (int i = 0; i < num_args; i++) {
                    if (i != 0) {
                        args += ", ";
                    }
                    args += m.getParameterType(i).toString();
                }
                System.out.println(m.getDeclaringClass().getName() + "::" + m.getReturnType().toString() + " " + m.getName() + "(" + args + ")");                
            }
        }
        
        //try {
          //  try (BufferedWriter writer = Files.newBufferedWriter(path,
            //    StandardOpenOption.CREATE,
              //  StandardOpenOption.TRUNCATE_EXISTING)) {
                    
            //}
        //} catch (IOException e) {
          //  System.err.println("An error occured: " + e.getMessage());
        //}
        
    }

    
}
