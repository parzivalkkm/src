// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   method_info.java

package soot.coffi;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.SootMethod;

// Referenced classes of package soot.coffi:
//            CONSTANT_Utf8_info, Code_attribute, attribute_info, ClassFile, 
//            cp_info, ByteCode, Instruction, CFG

public class method_info
{

    public method_info()
    {
    }

    public String toName(cp_info constant_pool[])
    {
        CONSTANT_Utf8_info ci = (CONSTANT_Utf8_info)(CONSTANT_Utf8_info)constant_pool[name_index];
        return ci.convert();
    }

    Code_attribute locate_code_attribute()
    {
        for(int i = 0; i < attributes_count; i++)
        {
            attribute_info ai = attributes[i];
            if(ai instanceof Code_attribute)
                return (Code_attribute)ai;
        }

        return null;
    }

    public String prototype(cp_info constant_pool[])
    {
        Code_attribute c = locate_code_attribute();
        String access = ClassFile.access_string(access_flags, " ");
        String rt = ClassFile.parseMethodDesc_return(cp_info.getTypeDescr(constant_pool, descriptor_index));
        String name = toName(constant_pool);
        String params = ClassFile.parseMethodDesc_params(cp_info.getTypeDescr(constant_pool, descriptor_index));
        if(access.length() > 0)
            return (new StringBuilder()).append(access).append(" ").append(rt).append(" ").append(name).append("(").append(params).append(")").toString();
        else
            return (new StringBuilder()).append(rt).append(" ").append(name).append("(").append(params).append(")").toString();
    }

    void print(cp_info constant_pool[])
    {
        logger.debug((new StringBuilder()).append("").append(prototype(constant_pool)).toString());
        ByteCode.showCode(instructions, constant_pool);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/coffi/method_info);
    public int access_flags;
    public int name_index;
    public int descriptor_index;
    public int attributes_count;
    public attribute_info attributes[];
    public Code_attribute code_attr;
    public Instruction instructions;
    public CFG cfg;
    public SootMethod jmethod;
    List instructionList;

}
