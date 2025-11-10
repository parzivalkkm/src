// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NumLit_c.java

package polyglot.ext.jl.ast;

import polyglot.ast.NumLit;
import polyglot.util.CodeWriter;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.ast:
//            Lit_c

public abstract class NumLit_c extends Lit_c
    implements NumLit
{

    public NumLit_c(Position pos, long value)
    {
        super(pos);
        this.value = value;
    }

    public long longValue()
    {
        return value;
    }

    public void dump(CodeWriter w)
    {
        super.dump(w);
        w.allowBreak(4, " ");
        w.begin(0);
        w.write("(value " + value + ")");
        w.end();
    }

    protected long value;
}
