// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BadFields.java

package soot.tools;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.util.Chain;

public class BadFields extends SceneTransformer
{

    public BadFields()
    {
    }

    public static void main(String args[])
    {
        PackManager.v().getPack("cg").add(new Transform("cg.badfields", new BadFields()));
        Main.main(args);
    }

    protected void internalTransform(String phaseName, Map options)
    {
        lastClass = null;
        for(Iterator clIt = Scene.v().getApplicationClasses().iterator(); clIt.hasNext();)
        {
            SootClass cl = (SootClass)clIt.next();
            currentClass = cl;
            handleClass(cl);
            Iterator it = cl.methodIterator();
            while(it.hasNext()) 
                handleMethod((SootMethod)it.next());
        }

        Scene.v().setCallGraph(Scene.v().internalMakeCallGraph());
    }

    private void handleClass(SootClass cl)
    {
        Iterator fIt = cl.getFields().iterator();
        do
        {
            if(!fIt.hasNext())
                break;
            SootField f = (SootField)fIt.next();
            if(f.isStatic())
            {
                String typeName = f.getType().toString();
                if(!typeName.equals("java.lang.Class") && (!f.isFinal() || !(f.getType() instanceof PrimType) && !typeName.equals("java.io.PrintStream") && !typeName.equals("java.lang.String") && !typeName.equals(Scene.v().getObjectType().toString()) && !typeName.equals("java.lang.Integer") && !typeName.equals("java.lang.Boolean")))
                    warn((new StringBuilder()).append("Bad field ").append(f).toString());
            }
        } while(true);
    }

    private void warn(String warning)
    {
        if(lastClass != currentClass)
            logger.debug((new StringBuilder()).append("In class ").append(currentClass).toString());
        lastClass = currentClass;
        logger.debug((new StringBuilder()).append("  ").append(warning).toString());
    }

    private void handleMethod(SootMethod m)
    {
        if(!m.isConcrete())
            return;
        Iterator bIt = m.retrieveActiveBody().getUseAndDefBoxes().iterator();
        do
        {
            if(!bIt.hasNext())
                break;
            ValueBox b = (ValueBox)bIt.next();
            Value v = b.getValue();
            if(v instanceof StaticFieldRef)
            {
                StaticFieldRef sfr = (StaticFieldRef)v;
                SootField f = sfr.getField();
                if(f.getDeclaringClass().getName().equals("java.lang.System"))
                {
                    if(f.getName().equals("err"))
                        logger.debug((new StringBuilder()).append("Use of System.err in ").append(m).toString());
                    if(f.getName().equals("out"))
                        logger.debug((new StringBuilder()).append("Use of System.out in ").append(m).toString());
                }
            }
        } while(true);
        Iterator sIt = m.getActiveBody().getUnits().iterator();
        do
        {
            if(!sIt.hasNext())
                break;
            Stmt s = (Stmt)sIt.next();
            if(s.containsInvokeExpr())
            {
                InvokeExpr ie = s.getInvokeExpr();
                SootMethod target = ie.getMethod();
                if(target.getDeclaringClass().getName().equals("java.lang.System") && target.getName().equals("exit"))
                    warn((new StringBuilder()).append("").append(m).append(" calls System.exit").toString());
            }
        } while(true);
        if(m.getName().equals("<clinit>"))
        {
            sIt = m.getActiveBody().getUnits().iterator();
            do
            {
                if(!sIt.hasNext())
                    break;
                Stmt s = (Stmt)sIt.next();
                Iterator bIt = s.getUseBoxes().iterator();
                do
                {
                    if(!bIt.hasNext())
                        break;
                    ValueBox b = (ValueBox)bIt.next();
                    Value v = b.getValue();
                    if(v instanceof FieldRef)
                        warn((new StringBuilder()).append(m.getName()).append(" reads field ").append(v).toString());
                } while(true);
                if(s.containsInvokeExpr())
                {
                    InvokeExpr ie = s.getInvokeExpr();
                    SootMethod target = ie.getMethod();
                    calls(target);
                }
            } while(true);
        }
    }

    private void calls(SootMethod target)
    {
        if(target.getName().equals("<init>"))
        {
            if(target.getDeclaringClass().getName().equals("java.io.PrintStream") || target.getDeclaringClass().getName().equals("java.lang.Boolean") || target.getDeclaringClass().getName().equals("java.lang.Integer") || target.getDeclaringClass().getName().equals("java.lang.String"))
                return;
            if(target.getDeclaringClass().getName().equals(Scene.v().getObjectType().toString()))
                return;
        }
        if(target.getName().equals("getProperty") && target.getDeclaringClass().getName().equals("java.lang.System"))
            return;
        if(target.getName().equals("charAt") && target.getDeclaringClass().getName().equals("java.lang.String"))
        {
            return;
        } else
        {
            warn((new StringBuilder()).append("<clinit> invokes ").append(target).toString());
            return;
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/tools/BadFields);
    private SootClass lastClass;
    private SootClass currentClass;

}
