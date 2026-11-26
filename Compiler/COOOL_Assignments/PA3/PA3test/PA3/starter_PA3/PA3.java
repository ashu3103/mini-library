import soot.*;
import soot.options.Options;

public class PA3 {
    public static void main(String[] args) {
        String classPath = "./testcases/" + args[0]; 

        // 1. Setting global options
        Options.v().set_whole_program(true);
        Options.v().set_keep_line_number(true);
        
        // 2. Add your transformer to the "wjtp" pack
        AnalysisTransformer analysisTransformer = new AnalysisTransformer();
        PackManager.v().getPack("jtp").add(new Transform("jtp.dfa", analysisTransformer));

        // 3. Prepare arguments
        String[] sootArgs = {
                "-cp", ".",
                "-pp",
                "-w",
                "-app",
                "-allow-phantom-refs",
                "-no-bodies-for-excluded",
                "-exclude", "java.*",
                "-exclude", "javax.*",
                "-exclude", "sun.*",
                "-exclude", "com.sun.*",
                "-exclude", "jdk.*",
                "-t", "1",
                "-process-dir", "tests",
                "-main-class", "Test"
        };

        // 4. Just call main. It will parse args, load classes, and run the packs.
        soot.Main.main(sootArgs);
    }
}
