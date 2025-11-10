// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSectionGroup.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import soot.Value;
import soot.jimple.toolkits.pointer.CodeBlockRWSet;
import soot.jimple.toolkits.pointer.RWSet;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSection

class CriticalSectionGroup
    implements Iterable
{

    public CriticalSectionGroup(int groupNum)
    {
        this.groupNum = groupNum;
        criticalSections = new ArrayList();
        rwSet = new CodeBlockRWSet();
        isDynamicLock = false;
        useDynamicLock = false;
        lockObject = null;
        useLocksets = false;
    }

    public int num()
    {
        return groupNum;
    }

    public int size()
    {
        return criticalSections.size();
    }

    public void add(CriticalSection tn)
    {
        tn.setNumber = groupNum;
        tn.group = this;
        if(!criticalSections.contains(tn))
            criticalSections.add(tn);
    }

    public boolean contains(CriticalSection tn)
    {
        return criticalSections.contains(tn);
    }

    public Iterator iterator()
    {
        return criticalSections.iterator();
    }

    public void mergeGroups(CriticalSectionGroup other)
    {
        if(other == this)
            return;
        CriticalSection tn;
        for(Iterator tnIt = other.criticalSections.iterator(); tnIt.hasNext(); add(tn))
            tn = (CriticalSection)tnIt.next();

        other.criticalSections.clear();
    }

    int groupNum;
    List criticalSections;
    RWSet rwSet;
    public boolean isDynamicLock;
    public boolean useDynamicLock;
    public Value lockObject;
    public boolean useLocksets;
}
