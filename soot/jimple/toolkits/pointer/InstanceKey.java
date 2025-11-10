// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InstanceKey.java

package soot.jimple.toolkits.pointer;

import soot.*;
import soot.jimple.Stmt;
import soot.jimple.spark.sets.EqualsSupportingPointsToSet;
import soot.jimple.spark.sets.PointsToSetEqualsWrapper;

// Referenced classes of package soot.jimple.toolkits.pointer:
//            LocalMustAliasAnalysis, LocalMustNotAliasAnalysis

public class InstanceKey
{

    public InstanceKey(Local local, Stmt stmt, SootMethod owner, LocalMustAliasAnalysis lmaa, LocalMustNotAliasAnalysis lmna)
    {
        assignedLocal = local;
        this.owner = owner;
        stmtAfterAssignStmt = stmt;
        this.lmaa = lmaa;
        lnma = lmna;
        PointsToAnalysis pta = Scene.v().getPointsToAnalysis();
        pts = new PointsToSetEqualsWrapper((EqualsSupportingPointsToSet)pta.reachingObjects(local));
    }

    public boolean mustAlias(InstanceKey otherKey)
    {
        if(stmtAfterAssignStmt == null || otherKey.stmtAfterAssignStmt == null)
            return false;
        else
            return lmaa.mustAlias(assignedLocal, stmtAfterAssignStmt, otherKey.assignedLocal, otherKey.stmtAfterAssignStmt);
    }

    public boolean mayNotAlias(InstanceKey otherKey)
    {
        if(owner.equals(otherKey.owner) && stmtAfterAssignStmt != null && otherKey.stmtAfterAssignStmt != null && lnma.notMayAlias(assignedLocal, stmtAfterAssignStmt, otherKey.assignedLocal, otherKey.stmtAfterAssignStmt))
            return true;
        if(Scene.v().getPointsToAnalysis() == null)
            return false;
        else
            return !pts.hasNonEmptyIntersection(otherKey.pts);
    }

    public PointsToSet getPointsToSet()
    {
        return pts;
    }

    public Local getLocal()
    {
        return assignedLocal;
    }

    public boolean haveLocalInformation()
    {
        return stmtAfterAssignStmt != null;
    }

    public String toString()
    {
        String instanceKeyString = stmtAfterAssignStmt == null ? (new StringBuilder()).append("pts(").append(hashCode).append(")").toString() : lmaa.instanceKeyString(assignedLocal, stmtAfterAssignStmt);
        return (new StringBuilder()).append(instanceKeyString).append("(").append(assignedLocal.getName()).append(")").toString();
    }

    public int hashCode()
    {
        return hashCode;
    }

    protected int computeHashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (owner != null ? owner.hashCode() : 0);
        if(stmtAfterAssignStmt != null && (assignedLocal.getType() instanceof RefLikeType))
            result = 31 * result + lmaa.instanceKeyString(assignedLocal, stmtAfterAssignStmt).hashCode();
        else
        if(stmtAfterAssignStmt == null)
            result = 31 * result + pts.hashCode();
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null || getClass() != obj.getClass())
            return false;
        InstanceKey other = (InstanceKey)obj;
        if(owner == null)
        {
            if(other.owner != null)
                return false;
        } else
        if(!owner.equals(other.owner))
            return false;
        if(mustAlias(other))
            return true;
        else
            return stmtAfterAssignStmt == null && other.stmtAfterAssignStmt == null && pts.equals(other.pts);
    }

    public boolean isOfReferenceType()
    {
        if(!$assertionsDisabled && !(assignedLocal.getType() instanceof RefLikeType))
            throw new AssertionError();
        else
            return true;
    }

    public SootMethod getOwner()
    {
        return owner;
    }

    public Stmt getStmt()
    {
        return stmtAfterAssignStmt;
    }

    protected final Local assignedLocal;
    protected final LocalMustAliasAnalysis lmaa;
    protected final LocalMustNotAliasAnalysis lnma;
    protected final Stmt stmtAfterAssignStmt;
    protected final SootMethod owner;
    protected final int hashCode = computeHashCode();
    protected final PointsToSet pts;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/pointer/InstanceKey.desiredAssertionStatus();

}
