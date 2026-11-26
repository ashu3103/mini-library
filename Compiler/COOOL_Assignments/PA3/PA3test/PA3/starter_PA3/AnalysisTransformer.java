import java.util.*;
import soot.*;
import soot.jimple.AnyNewExpr;
import soot.jimple.Ref;
import soot.jimple.internal.JAssignStmt;
import soot.jimple.internal.JNewExpr;
import soot.toolkits.graph.*;
import soot.toolkits.scalar.BackwardFlowAnalysis;
import soot.toolkits.scalar.FlowSet;
import soot.jimple.Stmt;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.Edge;
import java.util.Iterator;
import soot.tagkit.LineNumberTag;
import soot.tagkit.Tag;

public class AnalysisTransformer extends BodyTransformer {
    @Override
    protected void internalTransform(Body body, String phaseName, Map<String, String> options) {
        // 1. Get the Call Graph from the Scene
        CallGraph cg = Scene.v().getCallGraph();
        
        // 2. Iterate through all statements (units) in the method body
        for (Unit u : body.getUnits()) {
            Stmt stmt = (Stmt) u;
            LineNumberTag tag = (LineNumberTag) stmt.getTag("LineNumberTag");
            
            // 3. Check if the statement contains a method call
            if (stmt.containsInvokeExpr()) {
                int lineNumber = -1;
                if (tag != null) {
                    lineNumber = tag.getLineNumber();
                }
                System.out.println("Call site found: " + stmt + "@" + lineNumber);
                
                // 4. Get all possible targets (edges out of this statement)
                Iterator<Edge> targets = cg.edgesOutOf(stmt);
                
                while (targets.hasNext()) {
                    Edge edge = targets.next();
                    SootMethod targetMethod = edge.tgt();
                    System.out.println("  -> Potential target: " + targetMethod.getSignature());
                }
            }
        }

    }
}
