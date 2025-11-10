// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ASMBackendUtils.java

package soot.util.backend;

import java.util.Iterator;
import java.util.List;
import org.objectweb.asm.ByteVector;
import org.objectweb.asm.ClassWriter;
import soot.ArrayType;
import soot.BooleanType;
import soot.ByteType;
import soot.CharType;
import soot.DoubleType;
import soot.FloatType;
import soot.IntType;
import soot.LongType;
import soot.RefType;
import soot.ShortType;
import soot.SootClass;
import soot.SootField;
import soot.SootMethodRef;
import soot.Type;
import soot.TypeSwitch;
import soot.VoidType;
import soot.baf.DoubleWordType;
import soot.options.Options;
import soot.tagkit.Attribute;
import soot.tagkit.DoubleConstantValueTag;
import soot.tagkit.FloatConstantValueTag;
import soot.tagkit.IntegerConstantValueTag;
import soot.tagkit.LongConstantValueTag;
import soot.tagkit.StringConstantValueTag;
import soot.tagkit.Tag;

public class ASMBackendUtils
{

    public ASMBackendUtils()
    {
    }

    public static String slashify(String s)
    {
        if(s == null)
            return null;
        else
            return s.replace('.', '/');
    }

    public static String toTypeDesc(SootMethodRef m)
    {
        return toTypeDesc(m.parameterTypes(), m.returnType());
    }

    public static String toTypeDesc(List parameterTypes, Type returnType)
    {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        Type t;
        for(Iterator iterator = parameterTypes.iterator(); iterator.hasNext(); sb.append(toTypeDesc(t)))
            t = (Type)iterator.next();

        sb.append(')');
        sb.append(toTypeDesc(returnType));
        return sb.toString();
    }

    public static String toTypeDesc(Type type)
    {
        StringBuilder sb = new StringBuilder(1);
        type.apply(new TypeSwitch(sb) {

            public void defaultCase(Type t)
            {
                throw new RuntimeException((new StringBuilder()).append("Invalid type ").append(t.toString()).toString());
            }

            public void caseDoubleType(DoubleType t)
            {
                sb.append('D');
            }

            public void caseFloatType(FloatType t)
            {
                sb.append('F');
            }

            public void caseIntType(IntType t)
            {
                sb.append('I');
            }

            public void caseByteType(ByteType t)
            {
                sb.append('B');
            }

            public void caseShortType(ShortType t)
            {
                sb.append('S');
            }

            public void caseCharType(CharType t)
            {
                sb.append('C');
            }

            public void caseBooleanType(BooleanType t)
            {
                sb.append('Z');
            }

            public void caseLongType(LongType t)
            {
                sb.append('J');
            }

            public void caseArrayType(ArrayType t)
            {
                sb.append('[');
                t.getElementType().apply(this);
            }

            public void caseRefType(RefType t)
            {
                sb.append('L');
                sb.append(ASMBackendUtils.slashify(t.getClassName()));
                sb.append(';');
            }

            public void caseVoidType(VoidType t)
            {
                sb.append('V');
            }

            final StringBuilder val$sb;

            
            {
                sb = stringbuilder;
                super();
            }
        }
);
        return sb.toString();
    }

    public static Object getDefaultValue(SootField field)
    {
        Iterator iterator = field.getTags().iterator();
_L10:
        Tag t;
        byte byte0;
        if(!iterator.hasNext())
            break; /* Loop/switch isn't completed */
        t = (Tag)iterator.next();
        String s = t.getName();
        byte0 = -1;
        switch(s.hashCode())
        {
        case 897661291: 
            if(s.equals("IntegerConstantValueTag"))
                byte0 = 0;
            break;

        case -890200343: 
            if(s.equals("LongConstantValueTag"))
                byte0 = 1;
            break;

        case 1312183945: 
            if(s.equals("FloatConstantValueTag"))
                byte0 = 2;
            break;

        case 2039841342: 
            if(s.equals("DoubleConstantValueTag"))
                byte0 = 3;
            break;

        case -1381833090: 
            if(s.equals("StringConstantValueTag"))
                byte0 = 4;
            break;
        }
        byte0;
        JVM INSTR tableswitch 0 4: default 259
    //                   0 200
    //                   1 211
    //                   2 222
    //                   3 233
    //                   4 244;
           goto _L1 _L2 _L3 _L4 _L5 _L6
_L1:
        break; /* Loop/switch isn't completed */
_L2:
        return Integer.valueOf(((IntegerConstantValueTag)t).getIntValue());
_L3:
        return Long.valueOf(((LongConstantValueTag)t).getLongValue());
_L4:
        return Float.valueOf(((FloatConstantValueTag)t).getFloatValue());
_L5:
        return Double.valueOf(((DoubleConstantValueTag)t).getDoubleValue());
_L6:
        if(!acceptsStringInitialValue(field)) goto _L8; else goto _L7
_L8:
        if(true) goto _L10; else goto _L9
_L7:
        return ((StringConstantValueTag)t).getStringValue();
_L9:
        return null;
    }

    public static boolean acceptsStringInitialValue(SootField field)
    {
        if(field.getType() instanceof RefType)
        {
            SootClass fieldClass = ((RefType)field.getType()).getSootClass();
            return fieldClass.getName().equals("java.lang.String");
        } else
        {
            return false;
        }
    }

    public static int sizeOfType(Type t)
    {
        if((t instanceof DoubleWordType) || (t instanceof LongType) || (t instanceof DoubleType))
            return 2;
        return !(t instanceof VoidType) ? 1 : 0;
    }

    public static org.objectweb.asm.Attribute createASMAttribute(Attribute attr)
    {
        Attribute a = attr;
        return new org.objectweb.asm.Attribute(attr.getName(), a) {

            protected ByteVector write(ClassWriter cw, byte code[], int len, int maxStack, int maxLocals)
            {
                ByteVector result = new ByteVector();
                result.putByteArray(a.getValue(), 0, a.getValue().length);
                return result;
            }

            final Attribute val$a;

            
            {
                a = attribute;
                super(x0);
            }
        }
;
    }

    public static String translateJavaVersion(int javaVersion)
    {
        if(javaVersion == 1)
            return "1.0";
        else
            return (new StringBuilder()).append("1.").append(javaVersion - 1).toString();
    }
}
