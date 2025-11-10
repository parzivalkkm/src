// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, jasError, ClassEnv, CodeAttr

class UnsignedByteOperand extends InsnOperand
{

    UnsignedByteOperand(int n)
    {
        val = n;
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return 1;
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        if(val >= 256)
        {
            throw new jasError((new StringBuilder()).append("Operand is too large (").append(val).append(") for this instruction").toString());
        } else
        {
            out.writeByte((byte)(0xff & val));
            return;
        }
    }

    void resolve(ClassEnv classenv)
    {
    }

    int val;
}
