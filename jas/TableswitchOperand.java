// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, jasError, ClassEnv, CodeAttr, 
//            Label, Insn

class TableswitchOperand extends InsnOperand
{

    TableswitchOperand(Insn s, int min, int max, Label def, Label j[])
    {
        this.min = min;
        this.max = max;
        dflt = def;
        jmp = j;
        source = s;
    }

    void resolve(ClassEnv classenv)
    {
    }

    int size(ClassEnv ce, CodeAttr code)
        throws jasError
    {
        int sz = 12;
        int source_pc = code.getPc(source);
        if((source_pc + 1) % 4 != 0)
            sz += 4 - (source_pc + 1) % 4;
        if(jmp != null)
            sz += 4 * jmp.length;
        return sz;
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        int source_pc = ce.getPc(source);
        if((source_pc + 1) % 4 != 0)
        {
            int pad = 4 - (source_pc + 1) % 4;
            for(int x = 0; x < pad; x++)
                out.writeByte(0);

        }
        dflt.writeWideOffset(ce, source, out);
        out.writeInt(min);
        out.writeInt(max);
        int cnt = jmp.length;
        for(int x = 0; x < cnt; x++)
            jmp[x].writeWideOffset(ce, source, out);

    }

    int min;
    int max;
    Label dflt;
    Label jmp[];
    Insn source;
}
