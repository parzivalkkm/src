// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Positional.scala

package scala.util.parsing.input;


// Referenced classes of package scala.util.parsing.input:
//            Position

public interface Positional
{

    public abstract Position pos();

    public abstract void pos_$eq(Position position);

    public abstract Positional setPos(Position position);
}
