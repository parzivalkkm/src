// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnumElemValPair.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            ElemValPair, AsciiCP, jasError, ClassEnv

public class EnumElemValPair extends ElemValPair
{

    void resolve(ClassEnv e)
    {
        super.resolve(e);
        e.addCPItem(tval);
        e.addCPItem(cval);
    }

    public EnumElemValPair(String name, char kind, String tval, String cval)
    {
        super(name, kind);
        this.tval = new AsciiCP(tval);
        this.cval = new AsciiCP(cval);
    }

    int size()
    {
        return super.size() + 4;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        super.write(e, out);
        out.writeShort(e.getCPIndex(tval));
        out.writeShort(e.getCPIndex(cval));
    }

    AsciiCP tval;
    AsciiCP cval;
}
