// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnOperand.java

package jas;

import java.io.DataOutputStream;
import java.io.IOException;

// Referenced classes of package jas:
//            InsnOperand, jasError, Label, Insn, 
//            ClassEnv, CodeAttr

class LabelOperand extends InsnOperand
{

    LabelOperand(Label l, Insn source)
    {
        target = l;
        this.source = source;
        wide = false;
    }

    LabelOperand(Label l, Insn source, boolean wide)
    {
        target = l;
        this.source = source;
        this.wide = wide;
    }

    int size(ClassEnv ce, CodeAttr code)
    {
        return !wide ? 2 : 4;
    }

    void resolve(ClassEnv classenv)
    {
    }

    void write(ClassEnv e, CodeAttr ce, DataOutputStream out)
        throws IOException, jasError
    {
        if(wide)
            target.writeWideOffset(ce, source, out);
        else
            target.writeOffset(ce, source, out);
    }

    Label target;
    Insn source;
    boolean wide;
}
