// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, ClassEnv, CodeAttr

class ShortOperand extends InsnOperand
{

    ShortOperand(int n)
    {
        offset = n;
    }

    void resolve(ClassEnv classenv)
    {
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return 2;
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException
    {
        out.writeShort((short)offset);
    }

    int offset;
}
