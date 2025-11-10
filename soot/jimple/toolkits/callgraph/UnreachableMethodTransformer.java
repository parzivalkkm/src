// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableMethodTransformer.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            ReachableMethods

public class UnreachableMethodTransformer extends BodyTransformer
{

    public UnreachableMethodTransformer()
    {
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        SootMethod method = b.getMethod();
        Scene scene = Scene.v();
        if(scene.getReachableMethods().contains(method))
        {
            return;
        } else
        {
            Jimple jimp = Jimple.v();
            List list = new Vector();
            soot.Local tmpRef = jimp.newLocal("tmpRef", RefType.v("java.io.PrintStream"));
            b.getLocals().add(tmpRef);
            list.add(jimp.newAssignStmt(tmpRef, jimp.newStaticFieldRef(scene.getField("<java.lang.System: java.io.PrintStream out>").makeRef())));
            SootMethod toCall = scene.getMethod("<java.lang.Thread: void dumpStack()>");
            list.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(toCall.makeRef())));
            toCall = scene.getMethod("<java.io.PrintStream: void println(java.lang.String)>");
            list.add(jimp.newInvokeStmt(jimp.newVirtualInvokeExpr(tmpRef, toCall.makeRef(), StringConstant.v("Executing supposedly unreachable method:"))));
            list.add(jimp.newInvokeStmt(jimp.newVirtualInvokeExpr(tmpRef, toCall.makeRef(), StringConstant.v((new StringBuilder()).append("\t").append(method.getDeclaringClass().getName()).append(".").append(method.getName()).toString()))));
            toCall = scene.getMethod("<java.lang.System: void exit(int)>");
            list.add(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(toCall.makeRef(), IntConstant.v(1))));
            UnitPatchingChain units = b.getUnits();
            units.insertBefore(list, units.getFirst());
            return;
        }
    }
}
