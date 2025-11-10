// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ComponentEntryPointInfo.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.util.Collections;
import java.util.Set;
import soot.SootField;
import soot.SootMethod;

public class ComponentEntryPointInfo
{

    public ComponentEntryPointInfo(SootMethod entryPoint)
    {
        this.entryPoint = entryPoint;
    }

    public SootMethod getEntryPoint()
    {
        return entryPoint;
    }

    void setIntentField(SootField intentField)
    {
        this.intentField = intentField;
    }

    public SootField getIntentField()
    {
        return intentField;
    }

    public Set getAdditionalFields()
    {
        if(intentField == null)
            return Collections.emptySet();
        else
            return Collections.singleton(intentField);
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + (entryPoint != null ? entryPoint.hashCode() : 0);
        result = 31 * result + (intentField != null ? intentField.hashCode() : 0);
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
        ComponentEntryPointInfo other = (ComponentEntryPointInfo)obj;
        if(entryPoint == null)
        {
            if(other.entryPoint != null)
                return false;
        } else
        if(!entryPoint.equals(other.entryPoint))
            return false;
        if(intentField == null)
        {
            if(other.intentField != null)
                return false;
        } else
        if(!intentField.equals(other.intentField))
            return false;
        return true;
    }

    private final SootMethod entryPoint;
    private SootField intentField;
}
