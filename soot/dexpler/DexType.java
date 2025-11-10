// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexType.java

package soot.dexpler;

import org.jf.dexlib2.iface.reference.TypeReference;
import org.jf.dexlib2.immutable.reference.ImmutableTypeReference;
import soot.*;

// Referenced classes of package soot.dexpler:
//            Util

public class DexType
{

    public DexType(TypeReference type)
    {
        if(type == null)
        {
            throw new RuntimeException("error: type ref is null!");
        } else
        {
            this.type = type;
            name = type.getType();
            return;
        }
    }

    public DexType(String type)
    {
        if(type == null)
        {
            throw new RuntimeException("error: type is null!");
        } else
        {
            this.type = new ImmutableTypeReference(type);
            name = type;
            return;
        }
    }

    public String getName()
    {
        return name;
    }

    public boolean overwriteEquivalent(DexType field)
    {
        return name.equals(field.getName());
    }

    public TypeReference getType()
    {
        return type;
    }

    public Type toSoot()
    {
        return toSoot(type.getType(), 0);
    }

    public static Type toSoot(TypeReference type)
    {
        return toSoot(type.getType(), 0);
    }

    public static Type toSoot(String type)
    {
        return toSoot(type, 0);
    }

    public static boolean isWide(TypeReference typeReference)
    {
        String t = typeReference.getType();
        return isWide(t);
    }

    public static boolean isWide(String type)
    {
        return type.startsWith("J") || type.startsWith("D");
    }

    private static Type toSoot(String typeDescriptor, int pos)
    {
        char typeDesignator = typeDescriptor.charAt(pos);
        Type type;
        switch(typeDesignator)
        {
        case 90: // 'Z'
            type = BooleanType.v();
            break;

        case 66: // 'B'
            type = ByteType.v();
            break;

        case 83: // 'S'
            type = ShortType.v();
            break;

        case 67: // 'C'
            type = CharType.v();
            break;

        case 73: // 'I'
            type = IntType.v();
            break;

        case 74: // 'J'
            type = LongType.v();
            break;

        case 70: // 'F'
            type = FloatType.v();
            break;

        case 68: // 'D'
            type = DoubleType.v();
            break;

        case 76: // 'L'
            type = RefType.v(Util.dottedClassName(typeDescriptor));
            break;

        case 86: // 'V'
            type = VoidType.v();
            break;

        case 91: // '['
            type = toSoot(typeDescriptor, pos + 1).makeArrayType();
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
        case 87: // 'W'
        case 88: // 'X'
        case 89: // 'Y'
        default:
            type = UnknownType.v();
            break;
        }
        return type;
    }

    public static String toSootICAT(String type)
    {
        type = type.replace(".", "/");
        String r = "";
        String split1[] = type.split(";");
        String as[] = split1;
        int i = as.length;
        for(int j = 0; j < i; j++)
        {
            String s = as[j];
            if(s.startsWith("L"))
                s = s.replaceFirst("L", "");
            if(s.startsWith("<L"))
                s = s.replaceFirst("<L", "<");
            r = (new StringBuilder()).append(r).append(s).toString();
        }

        return r;
    }

    public static String toDalvikICAT(String type)
    {
        type = type.replaceAll("<", "<L");
        type = type.replaceAll(">", ">;");
        type = (new StringBuilder()).append("L").append(type).toString();
        type = type.replaceAll("L\\*;", "*");
        if(!type.endsWith(";"))
            type = (new StringBuilder()).append(type).append(";").toString();
        return type;
    }

    public static String toSootAT(String type)
    {
        return type;
    }

    public String toString()
    {
        return name;
    }

    protected String name;
    protected TypeReference type;
}
