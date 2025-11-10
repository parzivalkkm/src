// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Position.scala

package scala.io;

import scala.collection.mutable.StringBuilder;
import scala.math.package$;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.io:
//            Position$

/**
 * @deprecated Class Position is deprecated
 */

public abstract class Position
{

    public static int FIRSTPOS()
    {
        return Position$.MODULE$.FIRSTPOS();
    }

    public static int NOPOS()
    {
        return Position$.MODULE$.NOPOS();
    }

    public abstract void checkInput(int i, int j);

    public final int LINE_BITS()
    {
        return 20;
    }

    public final int COLUMN_BITS()
    {
        return 11;
    }

    public final int LINE_MASK()
    {
        return 0xfffff;
    }

    public final int COLUMN_MASK()
    {
        return 2047;
    }

    public final int encode(int line, int column)
    {
        checkInput(line, column);
        return line < 0xfffff ? line << 11 | package$.MODULE$.min(2047, column) : 0x7ffff800;
    }

    public final int line(int pos)
    {
        return pos >> 11 & 0xfffff;
    }

    public final int column(int pos)
    {
        return pos & 0x7ff;
    }

    public String toString(int pos)
    {
        return (new StringBuilder()).append(line(pos)).append(":").append(BoxesRunTime.boxToInteger(column(pos))).toString();
    }

    public Position()
    {
    }

    private final int LINE_BITS;
    private final int COLUMN_BITS;
    private final int LINE_MASK;
    private final int COLUMN_MASK;
}
