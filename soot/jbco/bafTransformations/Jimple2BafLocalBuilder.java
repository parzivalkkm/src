// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Jimple2BafLocalBuilder.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;

public class Jimple2BafLocalBuilder extends BodyTransformer
    implements IJbcoTransform
{

    public Jimple2BafLocalBuilder()
    {
    }

    public String[] getDependencies()
    {
        return dependancies;
    }

    public String getName()
    {
        return name;
    }

    public void outputSummary()
    {
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(Main.methods2JLocals.size() == 0)
        {
            if(!runOnce)
            {
                runOnce = true;
                out.println("[Jimple2BafLocalBuilder]:: Jimple Local Lists have not been built");
                out.println("                           Skipping Jimple To Baf Builder\n");
            }
            return;
        }
        Collection bLocals = b.getLocals();
        HashMap bafToJLocals = new HashMap();
        Iterator jlocIt = ((List)Main.methods2JLocals.get(b.getMethod())).iterator();
label0:
        do
        {
            if(!jlocIt.hasNext())
                break;
            Local jl = (Local)jlocIt.next();
            Iterator blocIt = bLocals.iterator();
            Local bl;
            do
            {
                if(!blocIt.hasNext())
                    continue label0;
                bl = (Local)blocIt.next();
            } while(!bl.getName().equals(jl.getName()));
            bafToJLocals.put(bl, jl);
        } while(true);
        Main.methods2Baf2JLocals.put(b.getMethod(), bafToJLocals);
    }

    public static String dependancies[] = {
        "jtp.jbco_jl", "bb.jbco_j2bl", "bb.lp"
    };
    public static String name = "bb.jbco_j2bl";
    private static boolean runOnce = false;

}
