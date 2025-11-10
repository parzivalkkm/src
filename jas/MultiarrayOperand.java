// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, jasError, ClassEnv, CP, 
//            CodeAttr

class MultiarrayOperand extends InsnOperand
{

    MultiarrayOperand(CP cpe, int sz)
    {
        this.cpe = cpe;
        this.sz = sz;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(cpe);
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return 3;
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(cpe));
        out.writeByte((byte)(0xff & sz));
    }

    CP cpe;
    int sz;
}
