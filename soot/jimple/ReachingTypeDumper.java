// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReachingTypeDumper.java

package soot.jimple;

import java.io.*;
import java.util.*;
import soot.*;
import soot.util.Chain;

public class ReachingTypeDumper
{
    private static class StringComparator
        implements Comparator
    {

        public int compare(Object o1, Object o2)
        {
            return o1.toString().compareTo(o2.toString());
        }

        private StringComparator()
        {
        }

    }


    public ReachingTypeDumper(PointsToAnalysis pa, String output_dir)
    {
        this.pa = pa;
        this.output_dir = output_dir;
    }

    public void dump()
    {
        try
        {
            PrintWriter file = new PrintWriter(new FileOutputStream(new File(output_dir, "types")));
            SootClass cls;
            for(Iterator iterator = Scene.v().getApplicationClasses().iterator(); iterator.hasNext(); handleClass(file, cls))
                cls = (SootClass)iterator.next();

            SootClass cls;
            for(Iterator iterator1 = Scene.v().getLibraryClasses().iterator(); iterator1.hasNext(); handleClass(file, cls))
                cls = (SootClass)iterator1.next();

            file.close();
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Couldn't dump reaching types.").append(e).toString());
        }
    }

    protected void handleClass(PrintWriter out, SootClass c)
    {
        Iterator iterator = c.getMethods().iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            SootMethod m = (SootMethod)iterator.next();
            if(m.isConcrete())
            {
                Body b = m.retrieveActiveBody();
                Local sortedLocals[] = (Local[])b.getLocals().toArray(new Local[b.getLocalCount()]);
                Arrays.sort(sortedLocals, new StringComparator());
                Local alocal[] = sortedLocals;
                int i = alocal.length;
                int j = 0;
                while(j < i) 
                {
                    Local l = alocal[j];
                    out.println((new StringBuilder()).append("V ").append(m).append(l).toString());
                    if(l.getType() instanceof RefLikeType)
                    {
                        Set types = pa.reachingObjects(l).possibleTypes();
                        Type sortedTypes[] = (Type[])types.toArray(new Type[types.size()]);
                        Arrays.sort(sortedTypes, new StringComparator());
                        Type atype[] = sortedTypes;
                        int k = atype.length;
                        for(int i1 = 0; i1 < k; i1++)
                        {
                            Type type = atype[i1];
                            out.println((new StringBuilder()).append("T ").append(type).toString());
                        }

                    }
                    j++;
                }
            }
        } while(true);
    }

    protected PointsToAnalysis pa;
    protected String output_dir;
}
