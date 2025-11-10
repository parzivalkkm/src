// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RefSwitch.java

package soot.jimple;

import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            ArrayRef, StaticFieldRef, InstanceFieldRef, ParameterRef, 
//            CaughtExceptionRef, ThisRef

public interface RefSwitch
    extends Switch
{

    public abstract void caseArrayRef(ArrayRef arrayref);

    public abstract void caseStaticFieldRef(StaticFieldRef staticfieldref);

    public abstract void caseInstanceFieldRef(InstanceFieldRef instancefieldref);

    public abstract void caseParameterRef(ParameterRef parameterref);

    public abstract void caseCaughtExceptionRef(CaughtExceptionRef caughtexceptionref);

    public abstract void caseThisRef(ThisRef thisref);

    public abstract void defaultCase(Object obj);
}
