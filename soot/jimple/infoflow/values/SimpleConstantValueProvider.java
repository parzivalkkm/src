// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SimpleConstantValueProvider.java

package soot.jimple.infoflow.values;

import soot.SootMethod;
import soot.Value;
import soot.jimple.*;

// Referenced classes of package soot.jimple.infoflow.values:
//            IValueProvider

public class SimpleConstantValueProvider
    implements IValueProvider
{

    public SimpleConstantValueProvider()
    {
    }

    public Object getValue(SootMethod sm, Stmt stmt, Value value, Class type)
    {
        if(type == Integer.TYPE || type == java/lang/Integer)
        {
            if(value instanceof IntConstant)
                return Integer.valueOf(((IntConstant)value).value);
        } else
        if(type == Long.TYPE || type == java/lang/Long)
        {
            if(value instanceof LongConstant)
                return Long.valueOf(((LongConstant)value).value);
        } else
        if(type == Float.TYPE || type == java/lang/Float)
        {
            if(value instanceof FloatConstant)
                return Float.valueOf(((FloatConstant)value).value);
        } else
        if(type == Double.TYPE || type == java/lang/Double)
        {
            if(value instanceof DoubleConstant)
                return Double.valueOf(((DoubleConstant)value).value);
        } else
        if(type == java/lang/String && (value instanceof StringConstant))
            return ((StringConstant)value).value;
        return null;
    }
}
