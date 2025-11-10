// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BAFPrintout.java

package soot.jbco.bafTransformations;

import java.io.PrintStream;
import java.util.Map;
import soot.*;
import soot.jbco.IJbcoTransform;
import soot.jbco.Main;
import soot.jbco.util.Debugger;

// Referenced classes of package soot.jbco.bafTransformations:
//            StackTypeHeightCalculator

public class BAFPrintout extends BodyTransformer
    implements IJbcoTransform
{

    public void outputSummary()
    {
    }

    public String[] getDependencies()
    {
        return new String[0];
    }

    public String getName()
    {
        return name;
    }

    public BAFPrintout()
    {
    }

    public BAFPrintout(String newname, boolean print_stack)
    {
        name = newname;
        stack = print_stack;
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        System.out.println((new StringBuilder()).append("\n").append(b.getMethod().getSignature()).toString());
        if(stack)
        {
            Map stacks = null;
            Map b2j = (Map)Main.methods2Baf2JLocals.get(b.getMethod());
            try
            {
                if(b2j == null)
                    stacks = StackTypeHeightCalculator.calculateStackHeights(b);
                else
                    stacks = StackTypeHeightCalculator.calculateStackHeights(b, b2j);
                StackTypeHeightCalculator.printStack(b.getUnits(), stacks, true);
            }
            catch(Exception exc)
            {
                System.out.println((new StringBuilder()).append("\n**************Exception calculating height ").append(exc).append(", printing plain bytecode now\n\n").toString());
                Debugger.printUnits(b, "  FINAL");
            }
        } else
        {
            Debugger.printUnits(b, "  FINAL");
        }
        System.out.println();
    }

    public static String name = "bb.printout";
    static boolean stack = false;

}
