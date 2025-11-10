// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractRefSwitch.java

package soot.jimple;


// Referenced classes of package soot.jimple:
//            RefSwitch, ArrayRef, StaticFieldRef, InstanceFieldRef, 
//            ParameterRef, CaughtExceptionRef, ThisRef

public abstract class AbstractRefSwitch
    implements RefSwitch
{

    public AbstractRefSwitch()
    {
    }

    public void caseArrayRef(ArrayRef v)
    {
        defaultCase(v);
    }

    public void caseStaticFieldRef(StaticFieldRef v)
    {
        defaultCase(v);
    }

    public void caseInstanceFieldRef(InstanceFieldRef v)
    {
        defaultCase(v);
    }

    public void caseParameterRef(ParameterRef v)
    {
        defaultCase(v);
    }

    public void caseCaughtExceptionRef(CaughtExceptionRef v)
    {
        defaultCase(v);
    }

    public void caseThisRef(ThisRef v)
    {
        defaultCase(v);
    }

    public void defaultCase(Object obj1)
    {
    }

    public void setResult(Object result)
    {
        this.result = result;
    }

    public Object getResult()
    {
        return result;
    }

    Object result;
}
