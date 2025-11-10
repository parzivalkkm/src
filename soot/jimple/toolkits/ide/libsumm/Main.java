// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package soot.jimple.toolkits.ide.libsumm;

import java.io.PrintStream;
import java.util.Iterator;
import java.util.Map;
import soot.Body;
import soot.BodyTransformer;
import soot.Pack;
import soot.PackManager;
import soot.Transform;
import soot.Unit;
import soot.UnitPatchingChain;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;

// Referenced classes of package soot.jimple.toolkits.ide.libsumm:
//            FixedMethods

public class Main
{

    public Main()
    {
    }

    public static void main(String args[])
    {
        PackManager.v().getPack("jtp").add(new Transform("jtp.fixedie", new BodyTransformer() {

            protected void internalTransform(Body b, String phaseName, Map options)
            {
                Iterator iterator = b.getUnits().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break;
                    Unit u = (Unit)iterator.next();
                    Stmt s = (Stmt)u;
                    if(s.containsInvokeExpr())
                    {
                        InvokeExpr ie = s.getInvokeExpr();
                        if(FixedMethods.isFixed(ie))
                        {
                            System.err.println((new StringBuilder()).append("+++ ").append(ie).toString());
                            Main.yes++;
                        } else
                        {
                            System.err.println((new StringBuilder()).append(" -  ").append(ie).toString());
                            Main.no++;
                        }
                    }
                } while(true);
            }

        }
));
        soot.Main.main(args);
        System.err.println((new StringBuilder()).append("+++ ").append(yes).toString());
        System.err.println((new StringBuilder()).append(" -  ").append(no).toString());
    }

    static int yes = 0;
    static int no = 0;

}
