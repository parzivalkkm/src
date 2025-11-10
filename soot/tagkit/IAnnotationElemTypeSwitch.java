// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IAnnotationElemTypeSwitch.java

package soot.tagkit;

import soot.util.Switch;

// Referenced classes of package soot.tagkit:
//            AnnotationAnnotationElem, AnnotationArrayElem, AnnotationBooleanElem, AnnotationClassElem, 
//            AnnotationDoubleElem, AnnotationEnumElem, AnnotationFloatElem, AnnotationIntElem, 
//            AnnotationLongElem, AnnotationStringElem

public interface IAnnotationElemTypeSwitch
    extends Switch
{

    public abstract void caseAnnotationAnnotationElem(AnnotationAnnotationElem annotationannotationelem);

    public abstract void caseAnnotationArrayElem(AnnotationArrayElem annotationarrayelem);

    public abstract void caseAnnotationBooleanElem(AnnotationBooleanElem annotationbooleanelem);

    public abstract void caseAnnotationClassElem(AnnotationClassElem annotationclasselem);

    public abstract void caseAnnotationDoubleElem(AnnotationDoubleElem annotationdoubleelem);

    public abstract void caseAnnotationEnumElem(AnnotationEnumElem annotationenumelem);

    public abstract void caseAnnotationFloatElem(AnnotationFloatElem annotationfloatelem);

    public abstract void caseAnnotationIntElem(AnnotationIntElem annotationintelem);

    public abstract void caseAnnotationLongElem(AnnotationLongElem annotationlongelem);

    public abstract void caseAnnotationStringElem(AnnotationStringElem annotationstringelem);

    public abstract void defaultCase(Object obj);
}
