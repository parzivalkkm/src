// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ElemValPair.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            AsciiCP, jasError, ClassEnv

public class ElemValPair
{

    void resolve(ClassEnv e)
    {
        e.addCPItem(name);
    }

    public ElemValPair(String name, char kind)
    {
        this.name = new AsciiCP(name);
        this.kind = (byte)kind;
    }

    int size()
    {
        return !noName ? 3 : 1;
    }

    public void setNoName()
    {
        noName = true;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        if(!noName)
            out.writeShort(e.getCPIndex(name));
        out.writeByte(kind);
    }

    AsciiCP name;
    byte kind;
    boolean noName;
}
