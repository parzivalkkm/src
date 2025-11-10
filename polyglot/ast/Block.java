// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Block.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            CompoundStmt, Stmt

public interface Block
    extends CompoundStmt
{

    public abstract List statements();

    public abstract Block statements(List list);

    public abstract Block append(Stmt stmt);

    public abstract Block prepend(Stmt stmt);
}
