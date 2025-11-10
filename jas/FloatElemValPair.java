// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FloatElemValPair.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            ElemValPair, FloatCP, jasError, ClassEnv

public class FloatElemValPair extends ElemValPair
{

    void resolve(ClassEnv e)
    {
        super.resolve(e);
        e.addCPItem(val);
    }

    public FloatElemValPair(String name, char kind, float val)
    {
        super(name, kind);
        this.val = new FloatCP(val);
    }

    int size()
    {
        return super.size() + 2;
    }

    void write(ClassEnv e, DataOutputStream out)
        throws IOException, jasError
    {
        super.write(e, out);
        out.writeShort(e.getCPIndex(val));
    }

    FloatCP val;
}
