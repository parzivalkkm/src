// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InnerClassSpecAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            ClassCP, AsciiCP, jasError, ClassEnv

public class InnerClassSpecAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(new ClassCP(inner_class_name));
        if(!outer_class_name.equals("null"))
            e.addCPItem(new ClassCP(outer_class_name));
        if(!inner_name.equals("null"))
            e.addCPItem(new AsciiCP(inner_name));
    }

    public InnerClassSpecAttr(String a, String b, String c, short d)
    {
        inner_class_name = a;
        outer_class_name = b;
        inner_name = c;
        access = d;
    }

    int size()
    {
        return 8;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(new ClassCP(inner_class_name)));
        if(outer_class_name.equals("null"))
            out.writeShort(0);
        else
            out.writeShort(e.getCPIndex(new ClassCP(outer_class_name)));
        if(inner_name.equals("null"))
            out.writeShort(0);
        else
            out.writeShort(e.getCPIndex(new AsciiCP(inner_name)));
        out.writeShort(access);
    }

    String inner_class_name;
    String outer_class_name;
    String inner_name;
    short access;
}
