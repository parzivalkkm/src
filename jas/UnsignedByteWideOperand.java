// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, RuntimeConstants, ClassEnv, CodeAttr

class UnsignedByteWideOperand extends InsnOperand
    implements RuntimeConstants
{

    UnsignedByteWideOperand(int n)
    {
        val = n;
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return val < 256 ? 1 : 3;
    }

    void writePrefix(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException
    {
        if(val > 255)
            out.writeByte(-60);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException
    {
        if(val > 255)
            out.writeShort((short)(0xffff & val));
        else
            out.writeByte((byte)(val & 0xff));
    }

    void resolve(ClassEnv classenv)
    {
    }

    int val;
}
