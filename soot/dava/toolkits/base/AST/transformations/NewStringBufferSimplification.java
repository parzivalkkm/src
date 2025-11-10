// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewStringBufferSimplification.java

package soot.dava.toolkits.base.AST.transformations;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.dava.internal.javaRep.DNewInvokeExpr;
import soot.dava.internal.javaRep.DVirtualInvokeExpr;
import soot.dava.toolkits.base.AST.analysis.DepthFirstAdapter;
import soot.grimp.internal.GAddExpr;

public class NewStringBufferSimplification extends DepthFirstAdapter
{

    public NewStringBufferSimplification()
    {
    }

    public NewStringBufferSimplification(boolean verbose)
    {
        super(verbose);
    }

    public void inExprOrRefValueBox(ValueBox argBox)
    {
        if(DEBUG)
            System.out.println((new StringBuilder()).append("ValBox is: ").append(argBox.toString()).toString());
        Value tempArgValue = argBox.getValue();
        if(DEBUG)
            System.out.println((new StringBuilder()).append("arg value is: ").append(tempArgValue).toString());
        if(!(tempArgValue instanceof DVirtualInvokeExpr))
        {
            if(DEBUG)
                System.out.println((new StringBuilder()).append("Not a DVirtualInvokeExpr").append(tempArgValue.getClass()).toString());
            return;
        }
        if(DEBUG)
            System.out.println("arg value is a virtual invokeExpr");
        DVirtualInvokeExpr vInvokeExpr = (DVirtualInvokeExpr)tempArgValue;
        try
        {
            if(!vInvokeExpr.getMethod().toString().equals("<java.lang.StringBuffer: java.lang.String toString()>"))
                return;
        }
        catch(Exception e)
        {
            return;
        }
        if(DEBUG)
            System.out.println("Ends in toString()");
        Value base = vInvokeExpr.getBase();
        List args = new ArrayList();
        for(; base instanceof DVirtualInvokeExpr; base = ((DVirtualInvokeExpr)base).getBase())
        {
            DVirtualInvokeExpr tempV = (DVirtualInvokeExpr)base;
            if(DEBUG)
                System.out.println((new StringBuilder()).append("base method is ").append(tempV.getMethod()).toString());
            if(!tempV.getMethod().toString().startsWith("<java.lang.StringBuffer: java.lang.StringBuffer append"))
            {
                if(DEBUG)
                    System.out.println((new StringBuilder()).append("Found a virtual invoke which is not a append").append(tempV.getMethod()).toString());
                return;
            }
            args.add(0, tempV.getArg(0));
        }

        if(!(base instanceof DNewInvokeExpr))
            return;
        if(DEBUG)
            System.out.println((new StringBuilder()).append("New expr is ").append(((DNewInvokeExpr)base).getMethod()).toString());
        if(!((DNewInvokeExpr)base).getMethod().toString().equals("<java.lang.StringBuffer: void <init>()>"))
            return;
        if(DEBUG)
            System.out.println("Found a new StringBuffer.append list in it");
        Iterator it = args.iterator();
        Value newVal = null;
        while(it.hasNext()) 
        {
            Value temp = (Value)it.next();
            if(newVal == null)
                newVal = temp;
            else
                newVal = new GAddExpr(newVal, temp);
        }
        if(DEBUG)
            System.out.println((new StringBuilder()).append("New expression for System.out.println is").append(newVal).toString());
        argBox.setValue(newVal);
    }

    public static boolean DEBUG = false;

}
