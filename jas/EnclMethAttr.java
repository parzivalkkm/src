// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnclMethAttr.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            ClassCP, NameTypeCP, AsciiCP, ClassEnv, 
//            jasError, CP

public class EnclMethAttr
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(attr);
        e.addCPItem(cls);
        if(null != meth)
            e.addCPItem(meth);
    }

    public EnclMethAttr(String a, String b, String c)
    {
        cls = new ClassCP(a);
        if(!b.isEmpty() && !c.isEmpty())
            meth = new NameTypeCP(b, c);
    }

    int size()
    {
        return 4;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(attr));
        out.writeInt(4);
        out.writeShort(e.getCPIndex(cls));
        out.writeShort(null != meth ? e.getCPIndex(meth) : 0);
    }

    static CP attr = new AsciiCP("EnclosingMethod");
    ClassCP cls;
    NameTypeCP meth;

}
