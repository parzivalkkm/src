// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ActivityEntryPointInfo.java

package soot.jimple.infoflow.android.entryPointCreators.components;

import java.util.HashSet;
import java.util.Set;
import soot.SootField;
import soot.SootMethod;

// Referenced classes of package soot.jimple.infoflow.android.entryPointCreators.components:
//            ComponentEntryPointInfo

public class ActivityEntryPointInfo extends ComponentEntryPointInfo
{

    public ActivityEntryPointInfo(SootMethod entryPoint)
    {
        super(entryPoint);
    }

    void setResultIntentField(SootField resultIntentField)
    {
        this.resultIntentField = resultIntentField;
    }

    public SootField getResultIntentField()
    {
        return resultIntentField;
    }

    public Set getAdditionalFields()
    {
        Set fields = new HashSet(super.getAdditionalFields());
        if(resultIntentField != null)
            fields.add(resultIntentField);
        return fields;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = super.hashCode();
        result = 31 * result + (resultIntentField != null ? resultIntentField.hashCode() : 0);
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
        ActivityEntryPointInfo other = (ActivityEntryPointInfo)obj;
        if(resultIntentField == null)
        {
            if(other.resultIntentField != null)
                return false;
        } else
        if(!resultIntentField.equals(other.resultIntentField))
            return false;
        return true;
    }

    private SootField resultIntentField;
}
