// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, ClassEnv, CodeAttr

class ByteOperand extends InsnOperand
{

    ByteOperand(int n)
    {
        val = n;
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return 1;
    }

    void resolve(ClassEnv classenv)
    {
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException
    {
        out.writeByte((byte)val);
    }

    int val;
}
