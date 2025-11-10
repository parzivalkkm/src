// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            CPOperand, jasError, CP, ClassEnv, 
//            CodeAttr

class PaddedCPOperand extends CPOperand
{

    PaddedCPOperand(CP cpe)
    {
        super(cpe);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        super.write(e, ce, out);
        out.writeShort(0);
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return super.size(ce, code) + 2;
    }
}
