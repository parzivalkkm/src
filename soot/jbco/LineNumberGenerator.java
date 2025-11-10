// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNumberGenerator.java

package soot.jbco;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.Map;
import soot.*;
import soot.tagkit.LineNumberTag;

public class LineNumberGenerator
{
    protected static class BafLineNumberer extends BodyTransformer
    {

        protected void internalTransform(Body b, String phaseName, Map options)
        {
            System.out.println((new StringBuilder()).append("Printing Line Numbers for: ").append(b.getMethod().getSignature()).toString());
            for(Iterator iterator = b.getUnits().iterator(); iterator.hasNext();)
            {
                Unit u = (Unit)iterator.next();
                LineNumberTag tag = (LineNumberTag)u.getTag("LineNumberTag");
                if(tag != null)
                    System.out.println((new StringBuilder()).append(u).append(" has Line Number: ").append(tag.getLineNumber()).toString());
                else
                    System.out.println((new StringBuilder()).append(u).append(" has no Line Number").toString());
            }

            System.out.println("\n");
        }

        protected BafLineNumberer()
        {
        }
    }


    public LineNumberGenerator()
    {
        bln = new BafLineNumberer();
    }

    public static void main(String argv[])
    {
        PackManager.v().getPack("jtp").add(new Transform("jtp.lnprinter", (new LineNumberGenerator()).bln));
        PackManager.v().getPack("bb").add(new Transform("bb.lnprinter", (new LineNumberGenerator()).bln));
        Main.main(argv);
    }

    BafLineNumberer bln;
}
