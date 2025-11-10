// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Main.java

package fj.test.reflect;

import fj.P2;
import fj.Show;
import fj.data.Array;
import fj.data.List;
import fj.function.Effect1;
import fj.test.CheckResult;
import java.io.PrintStream;

// Referenced classes of package fj.test.reflect:
//            Check

public final class Main
{

    private Main()
    {
        throw new UnsupportedOperationException();
    }

    public static transient void main(String args[])
    {
        if(args.length == 0)
        {
            System.err.println("<class> [category]*");
            System.exit(441);
        } else
        {
            try
            {
                Check.check(Class.forName(args[0]), Array.array(args).toList().tail()).foreachDoEffect(new Effect1() {

                    public void f(P2 r)
                    {
                        CheckResult.summary.print(r._2());
                        System.out.println((new StringBuilder()).append(" (").append((String)r._1()).append(')').toString());
                    }

                    public volatile void f(Object obj)
                    {
                        f((P2)obj);
                    }

                }
);
            }
            catch(ClassNotFoundException e)
            {
                System.err.println(e);
                System.exit(144);
            }
        }
    }
}
