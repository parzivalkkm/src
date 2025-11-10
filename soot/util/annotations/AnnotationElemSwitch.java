// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationElemSwitch.java

package soot.util.annotations;

import java.util.ArrayList;
import java.util.Iterator;
import soot.tagkit.*;

// Referenced classes of package soot.util.annotations:
//            AnnotationInstanceCreator, ClassLoaderUtils

public class AnnotationElemSwitch extends AbstractAnnotationElemTypeSwitch
{
    public static class AnnotationElemResult
    {

        public String getKey()
        {
            return name;
        }

        public Object getValue()
        {
            return value;
        }

        private final String name;
        private final Object value;

        public AnnotationElemResult(String name, Object value)
        {
            this.name = name;
            this.value = value;
        }
    }


    public AnnotationElemSwitch()
    {
    }

    public void caseAnnotationAnnotationElem(AnnotationAnnotationElem v)
    {
        AnnotationInstanceCreator aic = new AnnotationInstanceCreator();
        Object result = aic.create(v.getValue());
        setResult(new AnnotationElemResult(v.getName(), result));
    }

    public void caseAnnotationArrayElem(AnnotationArrayElem v)
    {
        Object result[] = new Object[v.getNumValues()];
        int i = 0;
        for(Iterator iterator = v.getValues().iterator(); iterator.hasNext();)
        {
            AnnotationElem elem = (AnnotationElem)iterator.next();
            AnnotationElemSwitch sw = new AnnotationElemSwitch();
            elem.apply(sw);
            result[i] = ((AnnotationElemResult)sw.getResult()).getValue();
            i++;
        }

        setResult(new AnnotationElemResult(v.getName(), ((Object) (result))));
    }

    public void caseAnnotationBooleanElem(AnnotationBooleanElem v)
    {
        setResult(new AnnotationElemResult(v.getName(), Boolean.valueOf(v.getValue())));
    }

    public void caseAnnotationClassElem(AnnotationClassElem v)
    {
        try
        {
            Class clazz = ClassLoaderUtils.loadClass(v.getDesc().replace('/', '.'));
            setResult(new AnnotationElemResult(v.getName(), clazz));
        }
        catch(ClassNotFoundException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Could not load class: ").append(v.getDesc()).toString());
        }
    }

    public void caseAnnotationDoubleElem(AnnotationDoubleElem v)
    {
        setResult(new AnnotationElemResult(v.getName(), Double.valueOf(v.getValue())));
    }

    public void caseAnnotationEnumElem(AnnotationEnumElem v)
    {
        Enum result;
        Object aobj[];
        int i;
        int j;
        Class clazz = ClassLoaderUtils.loadClass(v.getTypeName().replace('/', '.'));
        result = null;
        aobj = clazz.getEnumConstants();
        i = aobj.length;
        j = 0;
_L2:
        Object o;
        if(j >= i)
            break; /* Loop/switch isn't completed */
        o = aobj[j];
        Enum t = (Enum)o;
        ClassCastException e;
        if(t.name().equals(v.getConstantName()))
        {
            result = t;
            break; /* Loop/switch isn't completed */
        }
        j++;
        continue; /* Loop/switch isn't completed */
        e;
        throw new RuntimeException((new StringBuilder()).append("Class ").append(v.getTypeName()).append(" is no Enum").toString());
        if(true) goto _L2; else goto _L1
_L1:
        if(result == null)
            throw new RuntimeException((new StringBuilder()).append(v.getConstantName()).append(" is not a EnumConstant of ").append(v.getTypeName()).toString());
        setResult(new AnnotationElemResult(v.getName(), result));
        break MISSING_BLOCK_LABEL_210;
        ClassNotFoundException e;
        e;
        throw new RuntimeException((new StringBuilder()).append("Could not load class: ").append(v.getTypeName()).toString());
    }

    public void caseAnnotationFloatElem(AnnotationFloatElem v)
    {
        setResult(new AnnotationElemResult(v.getName(), Float.valueOf(v.getValue())));
    }

    public void caseAnnotationIntElem(AnnotationIntElem v)
    {
        setResult(new AnnotationElemResult(v.getName(), Integer.valueOf(v.getValue())));
    }

    public void caseAnnotationLongElem(AnnotationLongElem v)
    {
        setResult(new AnnotationElemResult(v.getName(), Long.valueOf(v.getValue())));
    }

    public void caseAnnotationStringElem(AnnotationStringElem v)
    {
        setResult(new AnnotationElemResult(v.getName(), v.getValue()));
    }

    public void defaultCase(Object object)
    {
        throw new RuntimeException("Unexpected AnnotationElem");
    }
}
