// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Position.scala

package scala.io;

import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.io:
//            Position

/**
 * @deprecated Class Position$ is deprecated
 */

public final class Position$ extends Position
{

    /**
     * @deprecated Method NOPOS is deprecated
     */

    public final int NOPOS()
    {
        return 0;
    }

    /**
     * @deprecated Method FIRSTPOS is deprecated
     */

    public final int FIRSTPOS()
    {
        return FIRSTPOS;
    }

    public void checkInput(int line, int column)
    {
        if(line < 0)
            throw new IllegalArgumentException((new StringBuilder()).append(line).append(" < 0").toString());
        if(line == 0 && column != 0)
            throw new IllegalArgumentException((new StringBuilder()).append(line).append(",").append(BoxesRunTime.boxToInteger(column)).append(" not allowed").toString());
        if(column < 0)
            throw new IllegalArgumentException((new StringBuilder()).append(line).append(",").append(BoxesRunTime.boxToInteger(column)).append(" not allowed").toString());
        else
            return;
    }

    private Position$()
    {
    }

    public static final Position$ MODULE$ = this;
    private final int NOPOS;
    private final int FIRSTPOS = encode(1, 1);

    static 
    {
        new Position$();
    }
}
