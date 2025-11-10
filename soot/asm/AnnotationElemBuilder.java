// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AnnotationElemBuilder.java

package soot.asm;

import java.util.ArrayList;
import org.objectweb.asm.*;
import soot.tagkit.*;

abstract class AnnotationElemBuilder extends AnnotationVisitor
{

    AnnotationElemBuilder(int expected)
    {
        super(0x50000);
        elems = new ArrayList(expected);
    }

    AnnotationElemBuilder()
    {
        this(4);
    }

    public AnnotationElem getAnnotationElement(String name, Object value)
    {
        AnnotationElem elem;
        if(value instanceof Byte)
            elem = new AnnotationIntElem(((Byte)value).byteValue(), 'B', name);
        else
        if(value instanceof Boolean)
            elem = new AnnotationIntElem(((Boolean)value).booleanValue() ? 1 : 0, 'Z', name);
        else
        if(value instanceof Character)
            elem = new AnnotationIntElem(((Character)value).charValue(), 'C', name);
        else
        if(value instanceof Short)
            elem = new AnnotationIntElem(((Short)value).shortValue(), 'S', name);
        else
        if(value instanceof Integer)
            elem = new AnnotationIntElem(((Integer)value).intValue(), 'I', name);
        else
        if(value instanceof Long)
            elem = new AnnotationLongElem(((Long)value).longValue(), 'J', name);
        else
        if(value instanceof Float)
            elem = new AnnotationFloatElem(((Float)value).floatValue(), 'F', name);
        else
        if(value instanceof Double)
            elem = new AnnotationDoubleElem(((Double)value).doubleValue(), 'D', name);
        else
        if(value instanceof String)
            elem = new AnnotationStringElem(value.toString(), 's', name);
        else
        if(value instanceof Type)
        {
            Type t = (Type)value;
            elem = new AnnotationClassElem(t.getDescriptor(), 'c', name);
        } else
        if(value.getClass().isArray())
        {
            ArrayList annotationArray = new ArrayList();
            if(value instanceof byte[])
            {
                byte abyte0[] = (byte[])(byte[])value;
                int i = abyte0.length;
                for(int k2 = 0; k2 < i; k2++)
                {
                    Object element = Byte.valueOf(abyte0[k2]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof boolean[])
            {
                boolean aflag[] = (boolean[])(boolean[])value;
                int j = aflag.length;
                for(int l2 = 0; l2 < j; l2++)
                {
                    Object element = Boolean.valueOf(aflag[l2]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof char[])
            {
                char ac[] = (char[])(char[])value;
                int k = ac.length;
                for(int i3 = 0; i3 < k; i3++)
                {
                    Object element = Character.valueOf(ac[i3]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof short[])
            {
                short aword0[] = (short[])(short[])value;
                int l = aword0.length;
                for(int j3 = 0; j3 < l; j3++)
                {
                    Object element = Short.valueOf(aword0[j3]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof int[])
            {
                int ai[] = (int[])(int[])value;
                int i1 = ai.length;
                for(int k3 = 0; k3 < i1; k3++)
                {
                    Object element = Integer.valueOf(ai[k3]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof long[])
            {
                long al[] = (long[])(long[])value;
                int j1 = al.length;
                for(int l3 = 0; l3 < j1; l3++)
                {
                    Object element = Long.valueOf(al[l3]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof float[])
            {
                float af[] = (float[])(float[])value;
                int k1 = af.length;
                for(int i4 = 0; i4 < k1; i4++)
                {
                    Object element = Float.valueOf(af[i4]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof double[])
            {
                double ad[] = (double[])(double[])value;
                int l1 = ad.length;
                for(int j4 = 0; j4 < l1; j4++)
                {
                    Object element = Double.valueOf(ad[j4]);
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof String[])
            {
                String as[] = (String[])(String[])value;
                int i2 = as.length;
                for(int k4 = 0; k4 < i2; k4++)
                {
                    Object element = as[k4];
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            if(value instanceof Type[])
            {
                Type atype[] = (Type[])(Type[])value;
                int j2 = atype.length;
                for(int l4 = 0; l4 < j2; l4++)
                {
                    Object element = atype[l4];
                    annotationArray.add(getAnnotationElement(name, element));
                }

            } else
            {
                throw new UnsupportedOperationException((new StringBuilder()).append("Unsupported array value type: ").append(value.getClass()).toString());
            }
            elem = new AnnotationArrayElem(annotationArray, '[', name);
        } else
        {
            throw new UnsupportedOperationException((new StringBuilder()).append("Unsupported value type: ").append(value.getClass()).toString());
        }
        return elem;
    }

    public void visit(String name, Object value)
    {
        AnnotationElem elem = getAnnotationElement(name, value);
        elems.add(elem);
    }

    public void visitEnum(String name, String desc, String value)
    {
        elems.add(new AnnotationEnumElem(desc, value, 'e', name));
    }

    public AnnotationVisitor visitArray(final String name)
    {
        return new AnnotationElemBuilder() {

            public void visitEnd()
            {
                String ename = name;
                if(ename == null)
                    ename = "default";
                elems.add(new AnnotationArrayElem(elems, '[', ename));
            }

            final String val$name;
            final AnnotationElemBuilder this$0;

            
            {
                this.this$0 = AnnotationElemBuilder.this;
                name = s;
                super();
            }
        }
;
    }

    public AnnotationVisitor visitAnnotation(final String name, final String desc)
    {
        return new AnnotationElemBuilder() {

            public void visitEnd()
            {
                AnnotationTag tag = new AnnotationTag(desc, elems);
                elems.add(new AnnotationAnnotationElem(tag, '@', name));
            }

            final String val$desc;
            final String val$name;
            final AnnotationElemBuilder this$0;

            
            {
                this.this$0 = AnnotationElemBuilder.this;
                desc = s;
                name = s1;
                super();
            }
        }
;
    }

    public abstract void visitEnd();

    protected final ArrayList elems;
}
