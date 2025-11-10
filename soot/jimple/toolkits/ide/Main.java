// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package soot.jimple.toolkits.ide;

import java.util.Map;
import soot.Pack;
import soot.PackManager;
import soot.SceneTransformer;
import soot.Transform;
import soot.jimple.toolkits.ide.exampleproblems.IFDSPossibleTypes;
import soot.jimple.toolkits.ide.icfg.JimpleBasedInterproceduralCFG;

// Referenced classes of package soot.jimple.toolkits.ide:
//            JimpleIFDSSolver

public class Main
{

    public Main()
    {
    }

    public static void main(String args[])
    {
        PackManager.v().getPack("wjtp").add(new Transform("wjtp.ifds", new SceneTransformer() {

            protected void internalTransform(String phaseName, Map options)
            {
                heros.IFDSTabulationProblem problem = new IFDSPossibleTypes(new JimpleBasedInterproceduralCFG());
                JimpleIFDSSolver solver = new JimpleIFDSSolver(problem);
                solver.solve();
            }

        }
));
        soot.Main.main(args);
    }
}
