// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ServiceEntryPointInfo.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.util.HashSet;
import java.util.Set;
import soot.SootField;
import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            ComponentEntryPointInfo

public class ServiceEntryPointInfo extends ComponentEntryPointInfo
{

    public ServiceEntryPointInfo(SootMethod entryPoint)
    {
        super(entryPoint);
    }

    void setBinderField(SootField binderField)
    {
        this.binderField = binderField;
    }

    public SootField getBinderField()
    {
        return binderField;
    }

    public Set getAdditionalFields()
    {
        Set fields = new HashSet(super.getAdditionalFields());
        if(binderField != null)
            fields.add(binderField);
        return fields;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (binderField != null ? binderField.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(!super.equals(obj))
            return false;
        if(getClass() != obj.getClass())
            return false;
        ServiceEntryPointInfo other = (ServiceEntryPointInfo)obj;
        if(binderField == null)
        {
            if(other.binderField != null)
                return false;
        } else
        if(!binderField.equals(other.binderField))
            return false;
        return true;
    }

    private SootField binderField;
}
