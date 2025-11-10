// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSection.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import soot.SootMethod;
import soot.Value;
import soot.jimple.toolkits.pointer.CodeBlockRWSet;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            SynchronizedRegion, CriticalSectionGroup

class CriticalSection extends SynchronizedRegion
{

    CriticalSection(boolean wholeMethod, SootMethod method, int nestLevel)
    {
        IDNum = nextIDNum;
        nextIDNum++;
        this.nestLevel = nestLevel;
        read = new CodeBlockRWSet();
        write = new CodeBlockRWSet();
        invokes = new HashSet();
        units = new HashSet();
        unitToRWSet = new HashMap();
        unitToUses = new HashMap();
        this.wholeMethod = wholeMethod;
        this.method = method;
        setNumber = 0;
        group = null;
        edges = new HashSet();
        waits = new HashSet();
        notifys = new HashSet();
        transitiveTargets = null;
        lockObject = null;
        lockObjectArrayIndex = null;
        lockset = null;
    }

    CriticalSection(CriticalSection tn)
    {
        super(tn);
        IDNum = tn.IDNum;
        nestLevel = tn.nestLevel;
        origLock = tn.origLock;
        read = new CodeBlockRWSet();
        read.union(tn.read);
        write = new CodeBlockRWSet();
        write.union(tn.write);
        invokes = (HashSet)tn.invokes.clone();
        units = (HashSet)tn.units.clone();
        unitToRWSet = (HashMap)tn.unitToRWSet.clone();
        unitToUses = (HashMap)tn.unitToUses.clone();
        wholeMethod = tn.wholeMethod;
        method = tn.method;
        setNumber = tn.setNumber;
        group = tn.group;
        edges = (HashSet)tn.edges.clone();
        waits = (HashSet)tn.waits.clone();
        notifys = (HashSet)tn.notifys.clone();
        transitiveTargets = (HashSet)(HashSet)(tn.transitiveTargets != null ? tn.transitiveTargets.clone() : null);
        lockObject = tn.lockObject;
        lockObjectArrayIndex = tn.lockObjectArrayIndex;
        lockset = tn.lockset;
    }

    protected Object clone()
    {
        return new CriticalSection(this);
    }

    public String toString()
    {
        return name;
    }

    public static int nextIDNum = 1;
    public int IDNum;
    public int nestLevel;
    public String name;
    public Value origLock;
    public CodeBlockRWSet read;
    public CodeBlockRWSet write;
    public HashSet invokes;
    public HashSet units;
    public HashMap unitToRWSet;
    public HashMap unitToUses;
    public boolean wholeMethod;
    public SootMethod method;
    public int setNumber;
    public CriticalSectionGroup group;
    public HashSet edges;
    public HashSet waits;
    public HashSet notifys;
    public HashSet transitiveTargets;
    public Value lockObject;
    public Value lockObjectArrayIndex;
    public List lockset;

}
