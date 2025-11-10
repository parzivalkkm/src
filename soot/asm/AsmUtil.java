// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsmUtil.java

package soot.asm;

import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.Opcodes;
import soot.*;
import soot.jimple.AssignStmt;
import soot.options.Options;

public class AsmUtil
{

    private static RefType makeRefType(String className, Optional moduleName)
    {
        if(ModuleUtil.module_mode())
            return ModuleRefType.v(className, moduleName);
        else
            return RefType.v(className);
    }

    public static boolean isDWord(Type type)
    {
        return (type instanceof LongType) || (type instanceof DoubleType);
    }

    public static Type toBaseType(String internal, Optional moduleName)
    {
        if(internal.charAt(0) == '[')
            internal = internal.substring(internal.lastIndexOf('[') + 1);
        if(internal.charAt(internal.length() - 1) == ';')
        {
            internal = internal.substring(0, internal.length() - 1);
            if(internal.charAt(0) == 'L')
                internal = internal.substring(1);
            internal = toQualifiedName(internal);
            return makeRefType(internal, moduleName);
        }
        switch(internal.charAt(0))
        {
        case 90: // 'Z'
            return BooleanType.v();

        case 66: // 'B'
            return ByteType.v();

        case 67: // 'C'
            return CharType.v();

        case 83: // 'S'
            return ShortType.v();

        case 73: // 'I'
            return IntType.v();

        case 70: // 'F'
            return FloatType.v();

        case 74: // 'J'
            return LongType.v();

        case 68: // 'D'
            return DoubleType.v();

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 76: // 'L'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            internal = toQualifiedName(internal);
            break;
        }
        return makeRefType(internal, moduleName);
    }

    public static String toQualifiedName(String internal)
    {
        return internal.replace('/', '.');
    }

    public static String toInternalName(String qual)
    {
        return qual.replace('.', '/');
    }

    public static String toInternalName(SootClass cls)
    {
        return toInternalName(cls.getName());
    }

    public static Type toJimpleRefType(String desc, Optional moduleName)
    {
        return ((Type) (desc.charAt(0) != '[' ? makeRefType(toQualifiedName(desc), moduleName) : toJimpleType(desc, moduleName)));
    }

    public static Type toJimpleType(String desc, Optional moduleName)
    {
        int idx = desc.lastIndexOf('[');
        int nrDims = idx + 1;
        if(nrDims > 0)
        {
            if(desc.charAt(0) != '[')
                throw new AssertionError((new StringBuilder()).append("Invalid array descriptor: ").append(desc).toString());
            desc = desc.substring(idx + 1);
        }
        Type baseType;
        switch(desc.charAt(0))
        {
        case 90: // 'Z'
            baseType = BooleanType.v();
            break;

        case 66: // 'B'
            baseType = ByteType.v();
            break;

        case 67: // 'C'
            baseType = CharType.v();
            break;

        case 83: // 'S'
            baseType = ShortType.v();
            break;

        case 73: // 'I'
            baseType = IntType.v();
            break;

        case 70: // 'F'
            baseType = FloatType.v();
            break;

        case 74: // 'J'
            baseType = LongType.v();
            break;

        case 68: // 'D'
            baseType = DoubleType.v();
            break;

        case 76: // 'L'
            if(desc.charAt(desc.length() - 1) != ';')
                throw new AssertionError((new StringBuilder()).append("Invalid reference descriptor: ").append(desc).toString());
            String name = desc.substring(1, desc.length() - 1);
            name = toQualifiedName(name);
            baseType = makeRefType(name, moduleName);
            break;

        case 69: // 'E'
        case 71: // 'G'
        case 72: // 'H'
        case 75: // 'K'
        case 77: // 'M'
        case 78: // 'N'
        case 79: // 'O'
        case 80: // 'P'
        case 81: // 'Q'
        case 82: // 'R'
        case 84: // 'T'
        case 85: // 'U'
        case 86: // 'V'
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            throw new AssertionError((new StringBuilder()).append("Unknown descriptor: ").append(desc).toString());
        }
        if(!(baseType instanceof RefLikeType) && desc.length() > 1)
            throw new AssertionError((new StringBuilder()).append("Invalid primitive type descriptor: ").append(desc).toString());
        else
            return ((Type) (nrDims <= 0 ? baseType : ArrayType.v(baseType, nrDims)));
    }

    public static List toJimpleDesc(String desc, Optional moduleName)
    {
        ArrayList types = new ArrayList(2);
        int len = desc.length();
        int idx = 0;
label0:
        do
        {
            if(idx == len)
                break;
            int nrDims = 0;
            Type baseType = null;
label1:
            do
            {
                if(idx == len)
                    break;
                char c = desc.charAt(idx++);
                switch(c)
                {
                case 40: // '('
                case 41: // ')'
                    continue label0;

                case 91: // '['
                    nrDims++;
                    break;

                case 90: // 'Z'
                    baseType = BooleanType.v();
                    break label1;

                case 66: // 'B'
                    baseType = ByteType.v();
                    break label1;

                case 67: // 'C'
                    baseType = CharType.v();
                    break label1;

                case 83: // 'S'
                    baseType = ShortType.v();
                    break label1;

                case 73: // 'I'
                    baseType = IntType.v();
                    break label1;

                case 70: // 'F'
                    baseType = FloatType.v();
                    break label1;

                case 74: // 'J'
                    baseType = LongType.v();
                    break label1;

                case 68: // 'D'
                    baseType = DoubleType.v();
                    break label1;

                case 86: // 'V'
                    baseType = VoidType.v();
                    break label1;

                case 76: // 'L'
                    int begin = idx;
                    while(desc.charAt(++idx) != ';') ;
                    String cls = desc.substring(begin, idx++);
                    baseType = makeRefType(toQualifiedName(cls), moduleName);
                    break label1;

                case 42: // '*'
                case 43: // '+'
                case 44: // ','
                case 45: // '-'
                case 46: // '.'
                case 47: // '/'
                case 48: // '0'
                case 49: // '1'
                case 50: // '2'
                case 51: // '3'
                case 52: // '4'
                case 53: // '5'
                case 54: // '6'
                case 55: // '7'
                case 56: // '8'
                case 57: // '9'
                case 58: // ':'
                case 59: // ';'
                case 60: // '<'
                case 61: // '='
                case 62: // '>'
                case 63: // '?'
                case 64: // '@'
                case 65: // 'A'
                case 69: // 'E'
                case 71: // 'G'
                case 72: // 'H'
                case 75: // 'K'
                case 77: // 'M'
                case 78: // 'N'
                case 79: // 'O'
                case 80: // 'P'
                case 81: // 'Q'
                case 82: // 'R'
                case 84: // 'T'
                case 85: // 'U'
                case 87: // 'W'
                case 88: // 'X'
                case 89: // 'Y'
                default:
                    throw new AssertionError((new StringBuilder()).append("Unknown type: ").append(c).toString());
                }
            } while(true);
            if(baseType != null && nrDims > 0)
                types.add(ArrayType.v(baseType, nrDims));
            else
                types.add(baseType);
        } while(true);
        return types;
    }

    public static String baseTypeName(String s)
    {
        int index = s.indexOf("[");
        if(index < 0)
            return s;
        else
            return s.substring(0, index);
    }

    private AsmUtil()
    {
    }

    public static int byteCodeToJavaVersion(int bytecodeVersion)
    {
        int javaVersion;
        switch(bytecodeVersion)
        {
        case 49: // '1'
            javaVersion = 6;
            break;

        case 50: // '2'
            javaVersion = 7;
            break;

        case 51: // '3'
            javaVersion = 8;
            break;

        case 52: // '4'
            javaVersion = 9;
            break;

        case 53: // '5'
            javaVersion = 10;
            break;

        case 54: // '6'
            javaVersion = 11;
            break;

        case 55: // '7'
            javaVersion = 12;
            break;

        case 56: // '8'
            javaVersion = 13;
            break;

        default:
            javaVersion = 1;
            break;
        }
        return javaVersion;
    }

    public static int javaToBytecodeVersion(int javaVersion)
    {
        int bytecodeVersion;
        switch(javaVersion)
        {
        case 2: // '\002'
            bytecodeVersion = 0x3002d;
            break;

        case 3: // '\003'
            bytecodeVersion = 46;
            break;

        case 4: // '\004'
            bytecodeVersion = 47;
            break;

        case 5: // '\005'
            bytecodeVersion = 48;
            break;

        case 6: // '\006'
            bytecodeVersion = 49;
            break;

        case 7: // '\007'
            bytecodeVersion = 50;
            break;

        case 8: // '\b'
            bytecodeVersion = 51;
            break;

        case 9: // '\t'
            bytecodeVersion = 52;
            break;

        case 10: // '\n'
            bytecodeVersion = 53;
            break;

        case 11: // '\013'
            bytecodeVersion = 54;
            break;

        case 12: // '\f'
            bytecodeVersion = 55;
            break;

        case 13: // '\r'
            bytecodeVersion = 56;
            break;

        default:
            bytecodeVersion = 51;
            break;
        }
        return bytecodeVersion;
    }

    static boolean alreadyExists(Unit prev, Object left, Object right)
    {
        if(prev instanceof AssignStmt)
        {
            AssignStmt prevAsign = (AssignStmt)prev;
            if(prevAsign.getLeftOp().equivTo(left) && prevAsign.getRightOp().equivTo(right))
                return true;
        }
        return false;
    }
}
