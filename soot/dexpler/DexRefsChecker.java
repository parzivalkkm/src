// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexRefsChecker.java

package soot.dexpler;

import java.io.PrintStream;
import java.util.*;
import soot.*;
import soot.jimple.FieldRef;
import soot.jimple.Stmt;

// Referenced classes of package soot.dexpler:
//            DexTransformer

public class DexRefsChecker extends DexTransformer
{

    public DexRefsChecker()
    {
        l = null;
    }

    public static DexRefsChecker v()
    {
        return new DexRefsChecker();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        Iterator iterator = getRefCandidates(body).iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Stmt s = (Stmt)u;
            boolean hasField = false;
            FieldRef fr = null;
            SootField sf = null;
            if(s.containsFieldRef())
            {
                fr = s.getFieldRef();
                sf = fr.getField();
                if(sf != null)
                    hasField = true;
            } else
            {
                throw new RuntimeException((new StringBuilder()).append("Unit '").append(u).append("' does not contain array ref nor field ref.").toString());
            }
            if(!hasField)
            {
                System.out.println((new StringBuilder()).append("Warning: add missing field '").append(fr).append("' to class!").toString());
                SootClass sc = null;
                String frStr = fr.toString();
                if(frStr.contains(".<"))
                    sc = Scene.v().getSootClass(frStr.split(".<")[1].split(" ")[0].split(":")[0]);
                else
                    sc = Scene.v().getSootClass(frStr.split(":")[0].replaceAll("^<", ""));
                String fname = fr.toString().split(">")[0].split(" ")[2];
                int modifiers = 1;
                soot.Type ftype = fr.getType();
                sc.addField(Scene.v().makeSootField(fname, ftype, modifiers));
            }
        } while(true);
    }

    private Set getRefCandidates(Body body)
    {
        Set candidates = new HashSet();
        Iterator i = body.getUnits().iterator();
        do
        {
            if(!i.hasNext())
                break;
            Unit u = (Unit)i.next();
            Stmt s = (Stmt)u;
            if(s.containsFieldRef())
                candidates.add(u);
        } while(true);
        return candidates;
    }

    Local l;
}
