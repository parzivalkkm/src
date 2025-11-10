// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractFlowSinkSource.java

package soot.jimple.infoflow.methodSummary.data.sourceSink;

import java.util.HashMap;
import java.util.Map;
import soot.Local;
import soot.jimple.*;
import soot.jimple.infoflow.methodSummary.data.summary.GapDefinition;
import soot.jimple.infoflow.methodSummary.data.summary.SourceSinkType;
import soot.jimple.infoflow.methodSummary.taintWrappers.AccessPathFragment;
import soot.jimple.infoflow.methodSummary.xml.XMLConstants;

public abstract class AbstractFlowSinkSource
{

    public AbstractFlowSinkSource(SourceSinkType type, int parameterIdx, String baseType, boolean matchStrict)
    {
        this(type, parameterIdx, baseType, null, null, matchStrict);
    }

    public AbstractFlowSinkSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, boolean matchStrict)
    {
        this(type, parameterIdx, baseType, accessPath, null, matchStrict);
    }

    public AbstractFlowSinkSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap, boolean matchStrict)
    {
        this(type, parameterIdx, baseType, accessPath, gap, null, matchStrict);
    }

    public AbstractFlowSinkSource(SourceSinkType type, int parameterIdx, String baseType, AccessPathFragment accessPath, GapDefinition gap, Object userData, boolean matchStrict)
    {
        this.type = type;
        this.parameterIdx = parameterIdx;
        this.baseType = baseType;
        this.accessPath = accessPath;
        this.gap = gap;
        this.userData = userData;
        this.matchStrict = matchStrict;
    }

    public boolean isCoarserThan(AbstractFlowSinkSource other)
    {
        if(equals(other))
            return true;
        if(type != other.type || parameterIdx != other.parameterIdx || !safeCompare(baseType, other.baseType) || !safeCompare(gap, other.gap))
            return false;
        if(accessPath != null && other.accessPath != null)
        {
            if(accessPath.length() > other.accessPath.length())
                return false;
            for(int i = 0; i < accessPath.length(); i++)
                if(!accessPath.getField(i).equals(other.accessPath.getField(i)))
                    return false;

        }
        return true;
    }

    public boolean isParameter()
    {
        return type == SourceSinkType.Parameter;
    }

    public boolean isThis()
    {
        return type == SourceSinkType.Field && !hasAccessPath();
    }

    public boolean isCustom()
    {
        return type == SourceSinkType.Custom;
    }

    public int getParameterIndex()
    {
        return parameterIdx;
    }

    public String getBaseType()
    {
        return baseType;
    }

    public boolean isField()
    {
        return type == SourceSinkType.Field;
    }

    public AccessPathFragment getAccessPath()
    {
        return accessPath;
    }

    public boolean isReturn()
    {
        return type == SourceSinkType.Return;
    }

    public boolean isGapBaseObject()
    {
        return type == SourceSinkType.GapBaseObject;
    }

    public boolean hasAccessPath()
    {
        return accessPath != null && !accessPath.isEmpty();
    }

    public int getAccessPathLength()
    {
        return accessPath != null ? accessPath.length() : 0;
    }

    public SourceSinkType getType()
    {
        return type;
    }

    public GapDefinition getGap()
    {
        return gap;
    }

    public boolean hasGap()
    {
        return gap != null;
    }

    public String getLastFieldType()
    {
        if(accessPath == null || accessPath.isEmpty())
            return baseType;
        else
            return accessPath.getLastFieldType();
    }

    public boolean isMatchStrict()
    {
        return matchStrict;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (accessPath != null ? accessPath.hashCode() : 0);
        result = 31 * result + (baseType != null ? baseType.hashCode() : 0);
        result = 31 * result + (gap != null ? gap.hashCode() : 0);
        result = 31 * result + (matchStrict ? 1231 : '\u04D5');
        result = 31 * result + parameterIdx;
        result = 31 * result + (type != null ? type.hashCode() : 0);
        result = 31 * result + (userData != null ? userData.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AbstractFlowSinkSource other = (AbstractFlowSinkSource)obj;
        if(accessPath == null)
        {
            if(other.accessPath != null)
                return false;
        } else
        if(!accessPath.equals(other.accessPath))
            return false;
        if(baseType == null)
        {
            if(other.baseType != null)
                return false;
        } else
        if(!baseType.equals(other.baseType))
            return false;
        if(gap == null)
        {
            if(other.gap != null)
                return false;
        } else
        if(!gap.equals(other.gap))
            return false;
        if(matchStrict != other.matchStrict)
            return false;
        if(parameterIdx != other.parameterIdx)
            return false;
        if(type != other.type)
            return false;
        if(userData == null)
        {
            if(other.userData != null)
                return false;
        } else
        if(!userData.equals(other.userData))
            return false;
        return true;
    }

    protected boolean safeCompare(Object o1, Object o2)
    {
        if(o1 == null)
            return o2 == null;
        if(o2 == null)
            return o1 == null;
        else
            return o1.equals(o2);
    }

    public Map xmlAttributes()
    {
        Map res = new HashMap();
        if(isParameter())
        {
            res.put("sourceSinkType", "parameter");
            res.put("ParameterIndex", (new StringBuilder()).append(getParameterIndex()).append("").toString());
        } else
        if(isField())
            res.put("sourceSinkType", "field");
        else
        if(isReturn())
            res.put("sourceSinkType", "return");
        else
            throw new RuntimeException("Invalid source type");
        if(baseType != null)
            res.put("BaseType", baseType);
        if(hasAccessPath())
            res.put("AccessPath", getAccessPath().toString());
        if(gap != null)
            res.put("gap", (new StringBuilder()).append(getGap().getID()).append("").toString());
        return res;
    }

    public Object getUserData()
    {
        return userData;
    }

    public abstract AbstractFlowSinkSource replaceGaps(Map map);

    public Local getBaseLocal(Stmt stmt)
    {
        if(stmt.containsInvokeExpr())
        {
            InvokeExpr iexpr = stmt.getInvokeExpr();
            if(isField())
            {
                if(iexpr instanceof InstanceInvokeExpr)
                {
                    InstanceInvokeExpr iiexpr = (InstanceInvokeExpr)iexpr;
                    return (Local)iiexpr.getBase();
                }
            } else
            if(isParameter())
            {
                int idx = getParameterIndex();
                if(idx < iexpr.getArgCount())
                {
                    soot.Value val = iexpr.getArg(idx);
                    if(val instanceof Local)
                        return (Local)val;
                }
            } else
            if(isReturn() && (stmt instanceof AssignStmt))
            {
                AssignStmt assignStmt = (AssignStmt)stmt;
                soot.Value lop = assignStmt.getLeftOp();
                if(lop instanceof Local)
                    return (Local)lop;
            }
        }
        return null;
    }

    protected final SourceSinkType type;
    protected final int parameterIdx;
    protected final String baseType;
    protected final AccessPathFragment accessPath;
    protected final GapDefinition gap;
    protected final Object userData;
    protected final boolean matchStrict;
}
