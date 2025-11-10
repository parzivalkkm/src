// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CriticalSectionInterferenceGraph.java

package soot.jimple.toolkits.thread.synchronization;

import java.util.*;
import soot.*;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.jimple.toolkits.pointer.CodeBlockRWSet;
import soot.jimple.toolkits.thread.mhp.MhpTester;

// Referenced classes of package soot.jimple.toolkits.thread.synchronization:
//            CriticalSectionGroup, CriticalSection, CriticalSectionDataDependency

public class CriticalSectionInterferenceGraph
{

    public CriticalSectionInterferenceGraph(List criticalSections, MhpTester mhp, boolean optionOneGlobalLock, boolean optionLeaveOriginalLocks, boolean optionIncludeEmptyPossibleEdges)
    {
        this.optionOneGlobalLock = false;
        this.optionLeaveOriginalLocks = false;
        this.optionIncludeEmptyPossibleEdges = false;
        this.criticalSections = criticalSections;
        this.mhp = mhp;
        pta = Scene.v().getPointsToAnalysis();
        this.optionOneGlobalLock = optionOneGlobalLock;
        this.optionLeaveOriginalLocks = optionLeaveOriginalLocks;
        this.optionIncludeEmptyPossibleEdges = optionIncludeEmptyPossibleEdges;
        calculateGroups();
    }

    public int groupCount()
    {
        return nextGroup;
    }

    public List groups()
    {
        return groups;
    }

    public void calculateGroups()
    {
        nextGroup = 1;
        groups = new ArrayList();
        groups.add(new CriticalSectionGroup(0));
        if(optionOneGlobalLock)
        {
            CriticalSectionGroup onlyGroup = new CriticalSectionGroup(nextGroup);
            CriticalSection tn1;
            for(Iterator tnIt1 = criticalSections.iterator(); tnIt1.hasNext(); onlyGroup.add(tn1))
                tn1 = (CriticalSection)tnIt1.next();

            nextGroup++;
            groups.add(onlyGroup);
        } else
        {
            Iterator tnIt1 = criticalSections.iterator();
            do
            {
                if(!tnIt1.hasNext())
                    break;
                CriticalSection tn1 = (CriticalSection)tnIt1.next();
                if(tn1.setNumber != -1)
                    if(tn1.read.size() == 0 && tn1.write.size() == 0 && !optionLeaveOriginalLocks)
                    {
                        tn1.setNumber = -1;
                    } else
                    {
                        Iterator tnIt2 = criticalSections.iterator();
                        do
                        {
                            if(!tnIt2.hasNext())
                                break;
                            CriticalSection tn2 = (CriticalSection)tnIt2.next();
                            if(tn2.setNumber != -1 && mayHappenInParallel(tn1, tn2))
                            {
                                SootClass classOne = null;
                                SootClass classTwo = null;
                                boolean typeCompatible = false;
                                boolean emptyEdge = false;
                                if(tn1.origLock != null && tn2.origLock != null)
                                {
                                    if(tn1.origLock == null || tn2.origLock == null)
                                        emptyEdge = true;
                                    else
                                    if(!(tn1.origLock instanceof Local) || !(tn2.origLock instanceof Local))
                                        emptyEdge = !tn1.origLock.equals(tn2.origLock);
                                    else
                                        emptyEdge = !pta.reachingObjects((Local)tn1.origLock).hasNonEmptyIntersection(pta.reachingObjects((Local)tn2.origLock));
                                    RefLikeType typeOne = (RefLikeType)tn1.origLock.getType();
                                    RefLikeType typeTwo = (RefLikeType)tn2.origLock.getType();
                                    classOne = (typeOne instanceof RefType) ? ((RefType)typeOne).getSootClass() : null;
                                    classTwo = (typeTwo instanceof RefType) ? ((RefType)typeTwo).getSootClass() : null;
                                    if(classOne != null && classTwo != null)
                                    {
                                        Hierarchy h = Scene.v().getActiveHierarchy();
                                        if(classOne.isInterface())
                                        {
                                            if(classTwo.isInterface())
                                                typeCompatible = h.getSubinterfacesOfIncluding(classOne).contains(classTwo) || h.getSubinterfacesOfIncluding(classTwo).contains(classOne);
                                            else
                                                typeCompatible = h.getImplementersOf(classOne).contains(classTwo);
                                        } else
                                        if(classTwo.isInterface())
                                            typeCompatible = h.getImplementersOf(classTwo).contains(classOne);
                                        else
                                            typeCompatible = classOne != null && Scene.v().getActiveHierarchy().getSubclassesOfIncluding(classOne).contains(classTwo) || classTwo != null && Scene.v().getActiveHierarchy().getSubclassesOfIncluding(classTwo).contains(classOne);
                                    }
                                }
                                if(!optionLeaveOriginalLocks && (tn1.write.hasNonEmptyIntersection(tn2.write) || tn1.write.hasNonEmptyIntersection(tn2.read) || tn1.read.hasNonEmptyIntersection(tn2.write)) || optionLeaveOriginalLocks && typeCompatible && (optionIncludeEmptyPossibleEdges || !emptyEdge))
                                {
                                    CodeBlockRWSet rw = null;
                                    int size;
                                    if(optionLeaveOriginalLocks)
                                    {
                                        rw = new CodeBlockRWSet();
                                        size = emptyEdge ? 0 : 1;
                                    } else
                                    {
                                        rw = tn1.write.intersection(tn2.write);
                                        rw.union(tn1.write.intersection(tn2.read));
                                        rw.union(tn1.read.intersection(tn2.write));
                                        size = rw.size();
                                    }
                                    tn1.edges.add(new CriticalSectionDataDependency(tn2, size, rw));
                                    if(size > 0)
                                        if(tn1.setNumber > 0)
                                        {
                                            if(tn2.setNumber == 0)
                                                tn1.group.add(tn2);
                                            else
                                            if(tn2.setNumber > 0 && tn1.setNumber != tn2.setNumber)
                                                tn1.group.mergeGroups(tn2.group);
                                        } else
                                        if(tn1.setNumber == 0)
                                            if(tn2.setNumber == 0)
                                            {
                                                CriticalSectionGroup newGroup = new CriticalSectionGroup(nextGroup);
                                                newGroup.add(tn1);
                                                newGroup.add(tn2);
                                                groups.add(newGroup);
                                                nextGroup++;
                                            } else
                                            if(tn2.setNumber > 0)
                                                tn2.group.add(tn1);
                                }
                            }
                        } while(true);
                        if(tn1.setNumber == 0)
                            tn1.setNumber = -1;
                    }
            } while(true);
        }
    }

    public boolean mayHappenInParallel(CriticalSection tn1, CriticalSection tn2)
    {
        if(mhp == null)
        {
            if(optionLeaveOriginalLocks)
                return true;
            ReachableMethods rm = Scene.v().getReachableMethods();
            return rm.contains(tn1.method) && rm.contains(tn2.method);
        } else
        {
            return mhp.mayHappenInParallel(tn1.method, tn2.method);
        }
    }

    int nextGroup;
    List groups;
    List criticalSections;
    MhpTester mhp;
    PointsToAnalysis pta;
    boolean optionOneGlobalLock;
    boolean optionLeaveOriginalLocks;
    boolean optionIncludeEmptyPossibleEdges;
}
