// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SourceContextAndPath.java

package soot.jimple.infoflow.data;

import heros.solver.Pair;
import java.util.*;
import soot.jimple.Stmt;
import soot.jimple.infoflow.InfoflowConfiguration;
import soot.jimple.infoflow.sourcesSinks.definitions.ISourceSinkDefinition;
import soot.jimple.infoflow.util.extensiblelist.ExtensibleList;

// Referenced classes of package soot.jimple.infoflow.data:
//            SourceContext, Abstraction, AccessPath

public class SourceContextAndPath extends SourceContext
    implements Cloneable
{

    public SourceContextAndPath(ISourceSinkDefinition definition, AccessPath value, Stmt stmt)
    {
        this(definition, value, stmt, null);
    }

    public SourceContextAndPath(ISourceSinkDefinition definition, AccessPath value, Stmt stmt, Object userData)
    {
        super(definition, value, stmt, userData);
        path = null;
        callStack = null;
        neighborCounter = 0;
        hashCode = 0;
    }

    public List getPath()
    {
        if(path == null)
            return Collections.emptyList();
        List stmtPath = new ArrayList(path.size());
        Iterator it = path.reverseIterator();
        do
        {
            if(!it.hasNext())
                break;
            Abstraction abs = (Abstraction)it.next();
            if(abs.getCurrentStmt() != null)
                stmtPath.add(abs.getCurrentStmt());
        } while(true);
        return stmtPath;
    }

    public List getAbstractionPath()
    {
        if(path == null)
            return null;
        List reversePath = new ArrayList(path.size());
        for(Iterator it = path.reverseIterator(); it.hasNext(); reversePath.add(it.next()));
        return reversePath;
    }

    public SourceContextAndPath extendPath(Abstraction abs)
    {
        return extendPath(abs, null);
    }

    public SourceContextAndPath extendPath(Abstraction abs, soot.jimple.infoflow.InfoflowConfiguration.PathConfiguration pathConfig)
    {
        boolean trackPath;
label0:
        {
            if(abs == null)
                return this;
            if(abs.getCurrentStmt() == null && abs.getCorrespondingCallSite() == null)
                return this;
            trackPath = pathConfig != null ? pathConfig.getPathReconstructionMode().reconstructPaths() : true;
            if(abs.getCorrespondingCallSite() == null && !trackPath)
                return this;
            if(path == null)
                break label0;
            Iterator it = path.reverseIterator();
            Abstraction a;
            do
            {
                if(!it.hasNext())
                    break label0;
                a = (Abstraction)it.next();
            } while(a != abs);
            return null;
        }
        SourceContextAndPath scap = null;
        if(trackPath && abs.getCurrentStmt() != null)
        {
            if(path != null)
            {
                Abstraction topAbs = (Abstraction)path.getLast();
                if(topAbs.equals(abs) && topAbs.getCorrespondingCallSite() != null && topAbs.getCorrespondingCallSite() == abs.getCorrespondingCallSite() && topAbs.getCurrentStmt() != abs.getCurrentStmt())
                    return null;
            }
            scap = clone();
            if(scap.path == null)
                scap.path = new ExtensibleList();
            scap.path.add(abs);
            if(pathConfig != null && pathConfig.getMaxPathLength() > 0 && scap.path.size() > pathConfig.getMaxPathLength())
                return null;
        }
        if(abs.getCorrespondingCallSite() != null && abs.getCorrespondingCallSite() != abs.getCurrentStmt())
        {
            if(scap == null)
                scap = clone();
            if(scap.callStack == null)
                scap.callStack = new ExtensibleList();
            else
            if(pathConfig != null && pathConfig.getMaxCallStackSize() > 0 && scap.callStack.size() >= pathConfig.getMaxCallStackSize())
                return null;
            scap.callStack.add(abs.getCorrespondingCallSite());
        }
        neighborCounter = abs.getNeighbors() != null ? abs.getNeighbors().size() : 0;
        return scap != null ? scap : this;
    }

    public Pair popTopCallStackItem()
    {
        if(callStack == null || callStack.isEmpty())
            return null;
        SourceContextAndPath scap = clone();
        Stmt lastStmt = null;
        Object c = scap.callStack.removeLast();
        if(c instanceof ExtensibleList)
        {
            lastStmt = (Stmt)scap.callStack.getLast();
            scap.callStack = (ExtensibleList)c;
        } else
        {
            lastStmt = (Stmt)c;
        }
        if(scap.callStack.isEmpty())
            scap.callStack = null;
        return new Pair(scap, lastStmt);
    }

    public boolean isCallStackEmpty()
    {
        return callStack == null || callStack.isEmpty();
    }

    public void setNeighborCounter(int counter)
    {
        neighborCounter = counter;
    }

    public int getNeighborCounter()
    {
        return neighborCounter;
    }

    public boolean equals(Object other)
    {
        if(this == other)
            return true;
        if(other == null || !(other instanceof SourceContextAndPath))
            return false;
        SourceContextAndPath scap = (SourceContextAndPath)other;
        if(hashCode != 0 && scap.hashCode != 0 && hashCode != scap.hashCode)
            return false;
        boolean mergeDifferentPaths = !InfoflowConfiguration.getPathAgnosticResults() && path != null && scap.path != null;
        if(mergeDifferentPaths && path.size() != scap.path.size())
            return false;
        if(callStack == null || callStack.isEmpty())
        {
            if(scap.callStack != null && !scap.callStack.isEmpty())
                return false;
        } else
        {
            if(scap.callStack == null || scap.callStack.isEmpty())
                return false;
            if(callStack.size() != scap.callStack.size() || !callStack.equals(scap.callStack))
                return false;
        }
        if(mergeDifferentPaths && !path.equals(scap.path))
            return false;
        else
            return super.equals(other);
    }

    public int hashCode()
    {
        if(hashCode != 0)
            return hashCode;
        int prime = 31;
        int result = super.hashCode();
        if(!InfoflowConfiguration.getPathAgnosticResults())
            result = 31 * result + (path != null ? path.hashCode() : 0);
        result = 31 * result + (callStack != null ? callStack.hashCode() : 0);
        hashCode = result;
        return hashCode;
    }

    public SourceContextAndPath clone()
    {
        SourceContextAndPath scap = new SourceContextAndPath(definition, accessPath, stmt, userData);
        if(path != null)
            scap.path = new ExtensibleList(path);
        if(callStack != null)
            scap.callStack = new ExtensibleList(callStack);
        return scap;
    }

    public String toString()
    {
        return (new StringBuilder()).append(super.toString()).append("\n\ton Path: ").append(getAbstractionPath()).toString();
    }

    public volatile SourceContext clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    protected ExtensibleList path;
    protected ExtensibleList callStack;
    protected int neighborCounter;
    private int hashCode;
}
