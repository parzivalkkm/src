// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   cp_info.java

package soot.coffi;

import java.util.StringTokenizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Value;

// Referenced classes of package soot.coffi:
//            CONSTANT_Fieldref_info, CONSTANT_Methodref_info, CONSTANT_InterfaceMethodref_info, CONSTANT_NameAndType_info, 
//            CONSTANT_Utf8_info, ClassFile

abstract class cp_info
{

    cp_info()
    {
    }

    public abstract int size();

    public abstract String toString(cp_info acp_info[]);

    public abstract String typeName();

    public abstract int compareTo(cp_info acp_info[], cp_info cp_info1, cp_info acp_info1[]);

    public static long ints2long(long high, long low)
    {
        long h = high;
        long l = low;
        return (h << 32) + l;
    }

    public static String printBits(int i)
    {
        String s = "";
        int k = 1;
        for(int j = 0; j < 32; j++)
        {
            if((i & k) != 0)
                s = (new StringBuilder()).append("1").append(s).toString();
            else
                s = (new StringBuilder()).append("0").append(s).toString();
            k <<= 1;
        }

        return s;
    }

    public static String printBits(long i)
    {
        String s = "";
        long k = 1L;
        for(long j = 0L; j < 64L; j++)
        {
            if((i & k) != 0L)
                s = (new StringBuilder()).append("1").append(s).toString();
            else
                s = (new StringBuilder()).append("0").append(s).toString();
            k <<= 1;
        }

        return s;
    }

    public static String getClassname(cp_info constant_pool[], int i)
    {
        cp_info c = constant_pool[i];
        switch(c.tag)
        {
        case 7: // '\007'
            return c.toString(constant_pool);

        case 9: // '\t'
            return getClassname(constant_pool, ((CONSTANT_Fieldref_info)c).class_index);

        case 10: // '\n'
            return getClassname(constant_pool, ((CONSTANT_Methodref_info)c).class_index);

        case 11: // '\013'
            return getClassname(constant_pool, ((CONSTANT_InterfaceMethodref_info)c).class_index);

        case 8: // '\b'
        default:
            logger.debug("Request for classname for non-class object!");
            break;
        }
        return "Can't find classname. Sorry.";
    }

    public static String getName(cp_info constant_pool[], int i)
    {
        cp_info c = constant_pool[i];
        switch(c.tag)
        {
        case 1: // '\001'
            return c.toString(constant_pool);

        case 12: // '\f'
            return getName(constant_pool, ((CONSTANT_NameAndType_info)c).name_index);

        case 9: // '\t'
            return getName(constant_pool, ((CONSTANT_Fieldref_info)c).name_and_type_index);

        case 10: // '\n'
            return getName(constant_pool, ((CONSTANT_Methodref_info)c).name_and_type_index);

        case 11: // '\013'
            return getName(constant_pool, ((CONSTANT_InterfaceMethodref_info)c).name_and_type_index);

        case 2: // '\002'
        case 3: // '\003'
        case 4: // '\004'
        case 5: // '\005'
        case 6: // '\006'
        case 7: // '\007'
        case 8: // '\b'
        default:
            logger.debug("Request for name for non-named object!");
            break;
        }
        return "Can't find name of that object. Sorry.";
    }

    public static int countParams(cp_info constant_pool[], int m)
    {
        String s = getTypeDescr(constant_pool, m);
        s = ClassFile.parseMethodDesc_params(s);
        StringTokenizer st = new StringTokenizer(s, ",", false);
        return st.countTokens();
    }

    public static String getTypeDescr(cp_info constant_pool[], int i)
    {
        cp_info c = constant_pool[i];
        if(c instanceof CONSTANT_Utf8_info)
            return c.toString(constant_pool);
        if(c instanceof CONSTANT_NameAndType_info)
            return getTypeDescr(constant_pool, ((CONSTANT_NameAndType_info)c).descriptor_index);
        if(c instanceof CONSTANT_Methodref_info)
            return getTypeDescr(constant_pool, ((CONSTANT_Methodref_info)c).name_and_type_index);
        if(c instanceof CONSTANT_InterfaceMethodref_info)
            return getTypeDescr(constant_pool, ((CONSTANT_InterfaceMethodref_info)c).name_and_type_index);
        if(c instanceof CONSTANT_Fieldref_info)
        {
            return getTypeDescr(constant_pool, ((CONSTANT_Fieldref_info)c).name_and_type_index);
        } else
        {
            logger.debug("Invalid request for type descr!");
            return "Invalid type descriptor request.";
        }
    }

    public static String fieldType(cp_info constant_pool[], int i)
    {
        return ClassFile.parseDesc(getTypeDescr(constant_pool, i), "");
    }

    public abstract Value createJimpleConstantValue(cp_info acp_info[]);

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/cp_info);
    public static final byte CONSTANT_Utf8 = 1;
    public static final byte CONSTANT_Integer = 3;
    public static final byte CONSTANT_Float = 4;
    public static final byte CONSTANT_Long = 5;
    public static final byte CONSTANT_Double = 6;
    public static final byte CONSTANT_Class = 7;
    public static final byte CONSTANT_String = 8;
    public static final byte CONSTANT_Fieldref = 9;
    public static final byte CONSTANT_Methodref = 10;
    public static final byte CONSTANT_InterfaceMethodref = 11;
    public static final byte CONSTANT_NameAndType = 12;
    public static final byte CONSTANT_MethodHandle = 15;
    public static final byte CONSTANT_MethodType = 16;
    public static final byte CONSTANT_InvokeDynamic = 18;
    public static final byte REF_getField = 1;
    public static final byte REF_getStatic = 2;
    public static final byte REF_putField = 3;
    public static final byte REF_putStatic = 4;
    public static final byte REF_invokeVirtual = 5;
    public static final byte REF_invokeStatic = 6;
    public static final byte REF_invokeSpecial = 7;
    public static final byte REF_newInvokeSpecial = 8;
    public static final byte REF_invokeInterface = 9;
    public static final byte REF_TO_CONSTANT[] = {
        -1, 9, 9, 9, 9, 10, 10, 10, 10, 11
    };
    public byte tag;

}
