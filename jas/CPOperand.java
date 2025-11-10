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

class CPOperand extends InsnOperand
{

    int size(ClassEnv ce, CodeAttr code)
    {
        return !wide ? 1 : 2;
    }

    CPOperand(CP cpe)
    {
        this.cpe = cpe;
        wide = true;
    }

    CPOperand(CP cpe, boolean wide)
    {
        this.cpe = cpe;
        this.wide = wide;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(cpe);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        int idx = e.getCPIndex(cpe);
        if(wide)
        {
            out.writeShort((short)idx);
        } else
        {
            if(idx > 255)
                throw new jasError((new StringBuilder()).append("exceeded size for small cpidx").append(cpe).toString());
            out.writeByte((byte)(0xff & idx));
        }
    }

    CP cpe;
    boolean wide;
}
