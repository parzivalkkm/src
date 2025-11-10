// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Methodref_info.java

package soot.coffi;

import java.util.ArrayList;
import java.util.List;
import soot.Scene;
import soot.Value;
import soot.jimple.Jimple;

// Referenced classes of package soot.coffi:
//            cp_info, CONSTANT_Class_info, CONSTANT_NameAndType_info, ICONSTANT_Methodref_info, 
//            Util

class CONSTANT_Methodref_info extends cp_info
    implements ICONSTANT_Methodref_info
{

    CONSTANT_Methodref_info()
    {
    }

    public int size()
    {
        return 5;
    }

    public String toString(cp_info constant_pool[])
    {
        CONSTANT_Class_info cc = (CONSTANT_Class_info)(CONSTANT_Class_info)constant_pool[class_index];
        CONSTANT_NameAndType_info cn = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[name_and_type_index];
        return (new StringBuilder()).append(cc.toString(constant_pool)).append(".").append(cn.toString(constant_pool)).toString();
    }

    public String typeName()
    {
        return "methodref";
    }

    public int compareTo(cp_info constant_pool[], cp_info cp, cp_info cp_constant_pool[])
    {
        if(tag != cp.tag)
            return tag - cp.tag;
        CONSTANT_Methodref_info cu = (CONSTANT_Methodref_info)cp;
        int i = constant_pool[class_index].compareTo(constant_pool, cp_constant_pool[cu.class_index], cp_constant_pool);
        if(i != 0)
            return i;
        else
            return constant_pool[name_and_type_index].compareTo(constant_pool, cp_constant_pool[cu.name_and_type_index], cp_constant_pool);
    }

    public Value createJimpleConstantValue(cp_info constant_pool[])
    {
        CONSTANT_Class_info cc = (CONSTANT_Class_info)(CONSTANT_Class_info)constant_pool[class_index];
        CONSTANT_NameAndType_info cn = (CONSTANT_NameAndType_info)(CONSTANT_NameAndType_info)constant_pool[name_and_type_index];
        String className = cc.toString(constant_pool);
        String nameAndType = cn.toString(constant_pool);
        String name = nameAndType.substring(0, nameAndType.indexOf(":"));
        String typeName = nameAndType.substring(nameAndType.indexOf(":") + 1);
        soot.Type types[] = Util.v().jimpleTypesOfFieldOrMethodDescriptor(typeName);
        List parameterTypes = new ArrayList();
        for(int k = 0; k < types.length - 1; k++)
            parameterTypes.add(types[k]);

        soot.Type returnType = types[types.length - 1];
        return Jimple.v().newStaticInvokeExpr(Scene.v().makeMethodRef(Scene.v().getSootClass(className), name, parameterTypes, returnType, true));
    }

    public int getClassIndex()
    {
        return class_index;
    }

    public int getNameAndTypeIndex()
    {
        return name_and_type_index;
    }

    public int class_index;
    public int name_and_type_index;
}
