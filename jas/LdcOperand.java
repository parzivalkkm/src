// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, RuntimeConstants, ClassCP, jasError, 
//            ClassEnv, Insn, CP, CodeAttr

class LdcOperand extends InsnOperand
    implements RuntimeConstants
{

    int size(ClassEnv ce, CodeAttr code)
        throws jasError
    {
        if(wide)
            return 2;
        int idx = ce.getCPIndex(cpe);
        if(idx > 255)
        {
            wide = true;
            source.opc = 19;
            return 2;
        } else
        {
            return 1;
        }
    }

    LdcOperand(Insn s, CP cpe)
    {
        source = s;
        this.cpe = cpe;
        wide = true;
    }

    LdcOperand(Insn s, CP cpe, boolean wide)
    {
        source = s;
        this.cpe = cpe;
        this.wide = wide;
    }

    void resolve(ClassEnv e)
    {
        e.addCPItem(cpe);
        if(cpe instanceof ClassCP)
            e.requireJava5();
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
    Insn source;
    boolean wide;
}
