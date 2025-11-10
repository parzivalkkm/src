// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, RuntimeConstants, ClassEnv, CodeAttr

class IincOperand extends InsnOperand
    implements RuntimeConstants
{

    IincOperand(int vindex, int constt)
    {
        this.vindex = vindex;
        this.constt = constt;
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return vindex <= 255 && constt <= 127 && constt >= -128 ? 2 : 5;
    }

    void resolve(ClassEnv classenv)
    {
    }

    void writePrefix(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException
    {
        if(vindex > 255 || constt > 127 || constt < -128)
            out.writeByte(-60);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException
    {
        if(vindex > 255 || constt > 127 || constt < -128)
        {
            out.writeShort((short)(0xffff & vindex));
            out.writeShort((short)(0xffff & constt));
        } else
        {
            out.writeByte((byte)(0xff & vindex));
            out.writeByte((byte)(0xff & constt));
        }
    }

    int vindex;
    int constt;
}
