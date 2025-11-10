// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractAnnotationElemTypeSwitch.java

package soot.tagkit;


// Referenced classes of package soot.tagkit:
//            IAnnotationElemTypeSwitch, AnnotationAnnotationElem, AnnotationArrayElem, AnnotationBooleanElem, 
//            AnnotationClassElem, AnnotationDoubleElem, AnnotationEnumElem, AnnotationFloatElem, 
//            AnnotationIntElem, AnnotationLongElem, AnnotationStringElem

public abstract class AbstractAnnotationElemTypeSwitch
    implements IAnnotationElemTypeSwitch
{

    public AbstractAnnotationElemTypeSwitch()
    {
    }

    public void caseAnnotationAnnotationElem(AnnotationAnnotationElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationArrayElem(AnnotationArrayElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationBooleanElem(AnnotationBooleanElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationClassElem(AnnotationClassElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationDoubleElem(AnnotationDoubleElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationEnumElem(AnnotationEnumElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationFloatElem(AnnotationFloatElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationIntElem(AnnotationIntElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationLongElem(AnnotationLongElem v)
    {
        defaultCase(v);
    }

    public void caseAnnotationStringElem(AnnotationStringElem v)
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
