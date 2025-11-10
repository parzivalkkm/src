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

class InvokeinterfaceOperand extends InsnOperand
{

    InvokeinterfaceOperand(CP cpe, int nargs)
    {
        this.cpe = cpe;
        this.nargs = nargs;
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return 4;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(cpe);
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        out.writeShort(e.getCPIndex(cpe));
        out.writeByte((byte)(0xff & nargs));
        out.writeByte(0);
    }

    CP cpe;
    int nargs;
}
