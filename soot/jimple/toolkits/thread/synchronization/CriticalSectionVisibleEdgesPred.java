// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSectionVisibleEdgesPred.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import soot.SootClass;
import soot.SootMethod;
import soot.jimple.toolkits.callgraph.Edge;
import soot.jimple.toolkits.callgraph.EdgePredicate;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSection

public class CriticalSectionVisibleEdgesPred
    implements EdgePredicate
{

    public CriticalSectionVisibleEdgesPred(Collection tns)
    {
        this.tns = tns;
    }

    public void setExemptTransaction(CriticalSection exemptTn)
    {
        this.exemptTn = exemptTn;
    }

    public boolean want(Edge e)
    {
label0:
        {
            String tgtMethod = e.tgt().toString();
            String tgtClass = e.tgt().getDeclaringClass().toString();
            String srcMethod = e.src().toString();
            String srcClass = e.src().getDeclaringClass().toString();
            if(tgtClass.startsWith("sun.") || tgtClass.startsWith("com.sun.") || tgtMethod.endsWith("void <clinit>()>"))
                return false;
            if((tgtClass.startsWith("java.") || tgtClass.startsWith("javax.")) && e.tgt().toString().endsWith("boolean equals(java.lang.Object)>"))
                return false;
            if(tgtClass.startsWith("java.util") || srcClass.startsWith("java.util") || tgtClass.startsWith("java.lang") || srcClass.startsWith("java.lang"))
                return false;
            if(tgtClass.startsWith("java"))
                return false;
            if(e.tgt().isSynchronized())
                return false;
            if(tns == null)
                break label0;
            Iterator tnIt = tns.iterator();
            CriticalSection tn;
            do
            {
                if(!tnIt.hasNext())
                    break label0;
                tn = (CriticalSection)tnIt.next();
            } while(tn == exemptTn || !tn.units.contains(e.srcStmt()));
            return false;
        }
        return true;
    }

    Collection tns;
    CriticalSection exemptTn;
}
