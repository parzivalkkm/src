// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Try.java

package polyglot.ast;

import java.util.List;

// Referenced classes of package polyglot.ast:
//            CompoundStmt, Block

public interface Try
    extends CompoundStmt
{

    public abstract Block tryBlock();

    public abstract Try tryBlock(Block block);

    public abstract List catchBlocks();

    public abstract Try catchBlocks(List list);

    public abstract Block finallyBlock();

    public abstract Try finallyBlock(Block block);
}
