// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootToDexUtils.java

package soot.toDex;

import java.util.*;
import org.jf.dexlib2.Opcode;
import soot.*;
import soot.jimple.InvokeExpr;
import soot.jimple.Stmt;

// Referenced classes of package soot.toDex:
//            Register

public class SootToDexUtils
{

    public SootToDexUtils()
    {
    }

    public static String getDexTypeDescriptor(Type sootType)
    {
        if(sootType == null)
            throw new NullPointerException("Soot type was null");
        String typeDesc;
        if(sootType instanceof RefType)
            typeDesc = getDexClassName(((RefType)sootType).getClassName());
        else
        if(sootType instanceof ArrayType)
            typeDesc = getDexArrayTypeDescriptor((ArrayType)sootType);
        else
            typeDesc = (String)sootToDexTypeDescriptor.get(sootType.getClass());
        if(typeDesc == null || typeDesc.isEmpty())
            throw new RuntimeException((new StringBuilder()).append("Could not create type descriptor for class ").append(sootType).toString());
        else
            return typeDesc;
    }

    public static String getDexClassName(String dottedClassName)
    {
        if(dottedClassName == null || dottedClassName.isEmpty())
            throw new RuntimeException("Empty class name detected");
        String slashedName = dottedClassName.replace('.', '/');
        if(slashedName.startsWith("L") && slashedName.endsWith(";"))
            return slashedName;
        else
            return (new StringBuilder()).append("L").append(slashedName).append(";").toString();
    }

    public static int getDexAccessFlags(SootMethod m)
    {
        int dexAccessFlags = m.getModifiers();
        if(m.isConstructor() || m.getName().equals("<clinit>"))
            dexAccessFlags |= 0x10000;
        if(m.isSynchronized())
        {
            dexAccessFlags |= 0x20000;
            if(!m.isNative())
                dexAccessFlags &= 0xffffffdf;
        }
        return dexAccessFlags;
    }

    public static String getArrayTypeDescriptor(ArrayType type)
    {
        Type baseType;
        if(type.numDimensions > 1)
            baseType = ArrayType.v(type.baseType, 1);
        else
            baseType = type.baseType;
        return getDexTypeDescriptor(baseType);
    }

    private static String getDexArrayTypeDescriptor(ArrayType sootArray)
    {
        if(sootArray.numDimensions > 255)
            throw new RuntimeException((new StringBuilder()).append("dex does not support more than 255 dimensions! ").append(sootArray).append(" has ").append(sootArray.numDimensions).toString());
        String baseTypeDescriptor = getDexTypeDescriptor(sootArray.baseType);
        StringBuilder sb = new StringBuilder(sootArray.numDimensions + baseTypeDescriptor.length());
        for(int i = 0; i < sootArray.numDimensions; i++)
            sb.append('[');

        sb.append(baseTypeDescriptor);
        return sb.toString();
    }

    public static boolean isObject(String typeDescriptor)
    {
        if(typeDescriptor.isEmpty())
        {
            return false;
        } else
        {
            char first = typeDescriptor.charAt(0);
            return first == 'L' || first == '[';
        }
    }

    public static boolean isObject(Type sootType)
    {
        return sootType instanceof RefLikeType;
    }

    public static boolean isWide(String typeDescriptor)
    {
        return typeDescriptor.equals("J") || typeDescriptor.equals("D");
    }

    public static boolean isWide(Type sootType)
    {
        return (sootType instanceof LongType) || (sootType instanceof DoubleType);
    }

    public static int getRealRegCount(List regs)
    {
        int regCount = 0;
        for(Iterator iterator = regs.iterator(); iterator.hasNext();)
        {
            Register r = (Register)iterator.next();
            Type regType = r.getType();
            regCount += getDexWords(regType);
        }

        return regCount;
    }

    public static int getDexWords(Type sootType)
    {
        return isWide(sootType) ? 2 : 1;
    }

    public static int getDexWords(List sootTypes)
    {
        int dexWords = 0;
        for(Iterator iterator = sootTypes.iterator(); iterator.hasNext();)
        {
            Type t = (Type)iterator.next();
            dexWords += getDexWords(t);
        }

        return dexWords;
    }

    public static int getOutWordCount(Collection units)
    {
        int outWords = 0;
        Iterator iterator = units.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            Stmt stmt = (Stmt)u;
            if(stmt.containsInvokeExpr())
            {
                int wordsForParameters = 0;
                InvokeExpr invocation = stmt.getInvokeExpr();
                List args = invocation.getArgs();
                for(Iterator iterator1 = args.iterator(); iterator1.hasNext();)
                {
                    Value arg = (Value)iterator1.next();
                    wordsForParameters += getDexWords(arg.getType());
                }

                if(!invocation.getMethod().isStatic())
                    wordsForParameters++;
                if(wordsForParameters > outWords)
                    outWords = wordsForParameters;
            }
        } while(true);
        return outWords;
    }

    public static boolean fitsSigned4(long literal)
    {
        return literal >= -8L && literal <= 7L;
    }

    public static boolean fitsSigned8(long literal)
    {
        return literal >= -128L && literal <= 127L;
    }

    public static boolean fitsSigned16(long literal)
    {
        return literal >= -32768L && literal <= 32767L;
    }

    public static boolean fitsSigned32(long literal)
    {
        return literal >= 0xffffffff80000000L && literal <= 0x7fffffffL;
    }

    public static boolean isNormalMove(Opcode opc)
    {
        return opc.name.startsWith("move") && !opc.name.startsWith("move-result");
    }

    public static List splitSignature(String sig)
    {
        List split = new ArrayList();
        int len = sig.length();
        int i = 0;
        int j = 0;
        for(; i < len; i = j)
        {
            char c = sig.charAt(i);
            if(c == 'L')
            {
                j = i + 1;
                do
                {
                    if(j >= len)
                        break;
                    c = sig.charAt(j);
                    if(c == ';')
                    {
                        j++;
                        break;
                    }
                    if(c == '<')
                        break;
                    j++;
                } while(true);
            } else
            {
                for(j = i + 1; j < len && sig.charAt(j) != 'L'; j++);
            }
            split.add(sig.substring(i, j));
        }

        return split;
    }

    private static final Map sootToDexTypeDescriptor;

    static 
    {
        sootToDexTypeDescriptor = new HashMap();
        sootToDexTypeDescriptor.put(soot/BooleanType, "Z");
        sootToDexTypeDescriptor.put(soot/ByteType, "B");
        sootToDexTypeDescriptor.put(soot/CharType, "C");
        sootToDexTypeDescriptor.put(soot/DoubleType, "D");
        sootToDexTypeDescriptor.put(soot/FloatType, "F");
        sootToDexTypeDescriptor.put(soot/IntType, "I");
        sootToDexTypeDescriptor.put(soot/LongType, "J");
        sootToDexTypeDescriptor.put(soot/ShortType, "S");
        sootToDexTypeDescriptor.put(soot/VoidType, "V");
    }
}
