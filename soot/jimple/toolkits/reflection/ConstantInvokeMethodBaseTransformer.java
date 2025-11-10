// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstantInvokeMethodBaseTransformer.java

package soot.jimple.toolkits.reflection;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class ConstantInvokeMethodBaseTransformer extends SceneTransformer
{

    public ConstantInvokeMethodBaseTransformer(soot.Singletons.Global g)
    {
    }

    public static ConstantInvokeMethodBaseTransformer v()
    {
        return G.v().soot_jimple_toolkits_reflection_ConstantInvokeMethodBaseTransformer();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        boolean verbose = options.containsKey("verbose");
        Jimple jimp = Jimple.v();
        for(Iterator iterator1 = Scene.v().getApplicationClasses().iterator(); iterator1.hasNext();)
        {
            SootClass sootClass = (SootClass)iterator1.next();
            if(sootClass.resolvingLevel() >= 3)
            {
                Iterator iterator2 = sootClass.getMethods().iterator();
                while(iterator2.hasNext()) 
                {
                    SootMethod sootMethod = (SootMethod)iterator2.next();
                    Body body = sootMethod.retrieveActiveBody();
                    Chain locals = body.getLocals();
                    Chain units = body.getUnits();
                    Iterator iterator = units.snapshotIterator();
                    while(iterator.hasNext()) 
                    {
                        Stmt s = (Stmt)iterator.next();
                        if(s.containsInvokeExpr())
                        {
                            InvokeExpr invokeExpr = s.getInvokeExpr();
                            if("<java.lang.reflect.Method: java.lang.Object invoke(java.lang.Object,java.lang.Object[])>".equals(invokeExpr.getMethod().getSignature()))
                            {
                                Value arg0 = invokeExpr.getArg(0);
                                if(arg0 instanceof StringConstant)
                                {
                                    soot.Local newLocal = jimp.newLocal((new StringBuilder()).append("sc").append(locals.size()).toString(), arg0.getType());
                                    locals.add(newLocal);
                                    units.insertBefore(jimp.newAssignStmt(newLocal, (StringConstant)arg0), s);
                                    invokeExpr.setArg(0, newLocal);
                                    if(verbose)
                                        logger.debug((new StringBuilder()).append("Replaced constant base object of Method.invoke() by local in: ").append(sootMethod.toString()).toString());
                                }
                            }
                        }
                    }
                }
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/reflection/ConstantInvokeMethodBaseTransformer);
    private static final String INVOKE_SIG = "<java.lang.reflect.Method: java.lang.Object invoke(java.lang.Object,java.lang.Object[])>";

}
