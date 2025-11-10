// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassConstant.java

package soot.jimple;

import soot.*;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.StringTools;
import soot.util.Switch;

// Referenced classes of package soot.jimple:
//            Constant, ConstantSwitch

public class ClassConstant extends Constant
{

    protected ClassConstant(String s)
    {
        value = s;
    }

    public static ClassConstant v(String value)
    {
        if(value.indexOf('.') > -1)
            throw new RuntimeException("ClassConstants must use class names separated by '/', not '.'!");
        else
            return new ClassConstant(value);
    }

    public static ClassConstant fromType(Type tp)
    {
        return v(sootTypeToString(tp));
    }

    private static String sootTypeToString(Type tp)
    {
        if(tp instanceof RefType)
            return (new StringBuilder()).append("L").append(((RefType)tp).getClassName().replace('.', '/')).append(";").toString();
        if(tp instanceof ArrayType)
            return (new StringBuilder()).append("[").append(sootTypeToString(((ArrayType)tp).getElementType())).toString();
        if(tp instanceof PrimType)
        {
            if(tp instanceof IntType)
                return "I";
            if(tp instanceof ByteType)
                return "B";
            if(tp instanceof CharType)
                return "C";
            if(tp instanceof DoubleType)
                return "D";
            if(tp instanceof FloatType)
                return "F";
            if(tp instanceof LongType)
                return "J";
            if(tp instanceof ShortType)
                return "S";
            if(tp instanceof BooleanType)
                return "Z";
            else
                throw new RuntimeException("Unsupported primitive type");
        } else
        {
            throw new RuntimeException((new StringBuilder()).append("Unsupported type").append(tp).toString());
        }
    }

    public boolean isRefType()
    {
        String tmp = value;
        return !tmp.isEmpty() && tmp.charAt(0) == 'L' && tmp.charAt(tmp.length() - 1) == ';';
    }

    public Type toSootType()
    {
        int numDimensions = 0;
        String tmp;
        for(tmp = value; !tmp.isEmpty() && tmp.charAt(0) == '['; tmp = tmp.substring(1))
            numDimensions++;

        Type baseType = null;
        if(!tmp.isEmpty() && tmp.charAt(0) == 'L')
        {
            tmp = tmp.substring(1);
            int lastIdx = tmp.length() - 1;
            if(!tmp.isEmpty() && tmp.charAt(lastIdx) == ';')
                tmp = tmp.substring(0, lastIdx);
            tmp = tmp.replace('/', '.');
            baseType = RefType.v(tmp);
        } else
        {
            String s = tmp;
            byte byte0 = -1;
            switch(s.hashCode())
            {
            case 73: // 'I'
                if(s.equals("I"))
                    byte0 = 0;
                break;

            case 66: // 'B'
                if(s.equals("B"))
                    byte0 = 1;
                break;

            case 67: // 'C'
                if(s.equals("C"))
                    byte0 = 2;
                break;

            case 68: // 'D'
                if(s.equals("D"))
                    byte0 = 3;
                break;

            case 70: // 'F'
                if(s.equals("F"))
                    byte0 = 4;
                break;

            case 74: // 'J'
                if(s.equals("J"))
                    byte0 = 5;
                break;

            case 83: // 'S'
                if(s.equals("S"))
                    byte0 = 6;
                break;

            case 90: // 'Z'
                if(s.equals("Z"))
                    byte0 = 7;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
                baseType = IntType.v();
                break;

            case 1: // '\001'
                baseType = ByteType.v();
                break;

            case 2: // '\002'
                baseType = CharType.v();
                break;

            case 3: // '\003'
                baseType = DoubleType.v();
                break;

            case 4: // '\004'
                baseType = FloatType.v();
                break;

            case 5: // '\005'
                baseType = LongType.v();
                break;

            case 6: // '\006'
                baseType = ShortType.v();
                break;

            case 7: // '\007'
                baseType = BooleanType.v();
                break;

            default:
                throw new RuntimeException((new StringBuilder()).append("Unsupported class constant: ").append(value).toString());
            }
        }
        return ((Type) (numDimensions <= 0 ? baseType : ArrayType.v(baseType, numDimensions)));
    }

    public String toInternalString()
    {
        String internal;
        for(internal = value; !internal.isEmpty() && internal.charAt(0) == '['; internal = internal.substring(1));
        int lastIdx = internal.length() - 1;
        if(!internal.isEmpty() && internal.charAt(lastIdx) == ';')
        {
            internal = internal.substring(0, lastIdx);
            if(!internal.isEmpty() && internal.charAt(0) == 'L')
                internal = internal.substring(1);
        }
        return internal;
    }

    public boolean equals(Object c)
    {
        return (c instanceof ClassConstant) && ((ClassConstant)c).value.equals(value);
    }

    public int hashCode()
    {
        return value.hashCode();
    }

    public String toString()
    {
        return (new StringBuilder()).append("class ").append(StringTools.getQuotedStringOf(value)).toString();
    }

    public String getValue()
    {
        return value;
    }

    public Type getType()
    {
        if(Options.v().src_prec() == 7)
            return RefType.v("System.RuntimeTypeHandle");
        else
            return RefType.v("java.lang.Class");
    }

    public void apply(Switch sw)
    {
        ((ConstantSwitch)sw).caseClassConstant(this);
    }

    public final String value;
}
