// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CONSTANT_Class_Info.java

package soot.JastAddJ;


// Referenced classes of package soot.JastAddJ:
//            CONSTANT_Info, CONSTANT_Utf8_Info, BytecodeTypeAccess, TypeAccess, 
//            BytecodeParser, Access

public class CONSTANT_Class_Info extends CONSTANT_Info
{

    public CONSTANT_Class_Info(BytecodeParser parser)
    {
        super(parser);
        name_index = p.u2();
    }

    public String toString()
    {
        return (new StringBuilder()).append("ClassInfo: ").append(name()).toString();
    }

    public String name()
    {
        String name = ((CONSTANT_Utf8_Info)p.constantPool[name_index]).string();
        name = name.replace('/', '.');
        return name;
    }

    public String simpleName()
    {
        String name = name();
        int pos = name.lastIndexOf('.');
        return name.substring(pos + 1, name.length());
    }

    public String packageDecl()
    {
        String name = name();
        int pos = name.lastIndexOf('.');
        if(pos == -1)
            return "";
        else
            return name.substring(0, pos);
    }

    public Access access()
    {
        String name = name();
        int pos = name.lastIndexOf('.');
        String typeName = name.substring(pos + 1, name.length());
        String packageName = pos != -1 ? name.substring(0, pos) : "";
        if(typeName.indexOf('$') != -1)
            return new BytecodeTypeAccess(packageName, typeName);
        else
            return new TypeAccess(packageName, typeName);
    }

    public int name_index;
}
