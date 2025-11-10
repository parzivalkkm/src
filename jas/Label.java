// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Label.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            Insn, RuntimeConstants, jasError, CodeAttr, 
//            ClassEnv

public class Label extends Insn
    implements RuntimeConstants
{

    public Label(String tag)
    {
        id = tag.intern();
        opc = -1;
        operand = null;
    }

    void write(ClassEnv classenv, CodeAttr codeattr, DataOutputStream dataoutputstream)
    {
    }

    int size(ClassEnv e, CodeAttr ce)
    {
        return 0;
    }

    void writeOffset(CodeAttr ce, Insn source, DataOutputStream out)
        throws jasError, IOException
    {
        int pc = ce.getPc(this);
        int tpc;
        if(source == null)
            tpc = 0;
        else
            tpc = ce.getPc(source);
        short offset = (short)(pc - tpc);
        out.writeShort(offset);
    }

    void writeWideOffset(CodeAttr ce, Insn source, DataOutputStream out)
        throws IOException, jasError
    {
        int pc = ce.getPc(this);
        int tpc;
        if(source == null)
            tpc = 0;
        else
            tpc = ce.getPc(source);
        out.writeInt(pc - tpc);
    }

    public String toString()
    {
        return (new StringBuilder()).append("Label: ").append(id).toString();
    }

    String id;
}
