// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SwitchBlock_c.java

package polyglot.ext.jl.ast;

import java.util.List;
import polyglot.ast.SwitchBlock;
import polyglot.types.Context;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.ast:
//            AbstractBlock_c

public class SwitchBlock_c extends AbstractBlock_c
    implements SwitchBlock
{

    public SwitchBlock_c(Position pos, List statements)
    {
        super(pos, statements);
    }

    public Context enterScope(Context c)
    {
        return c;
    }
}
