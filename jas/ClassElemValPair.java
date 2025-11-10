// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassElemValPair.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            ElemValPair, AsciiCP, jasError, ClassEnv

public class ClassElemValPair extends ElemValPair
{

    void resolve(ClassEnv e)
    {
        super.resolve(e);
        e.addCPItem(cval);
    }

    public ClassElemValPair(String name, char kind, String cval)
    {
        super(name, kind);
        this.cval = new AsciiCP(cval);
    }

    int size()
    {
        return super.size() + 2;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        super.write(e, out);
        out.writeShort(e.getCPIndex(cval));
    }

    AsciiCP cval;
}
