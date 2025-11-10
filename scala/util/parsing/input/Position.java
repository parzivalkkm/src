// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Position.scala

package scala.util.parsing.input;

import scala.Serializable;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

public interface Position
{

    public abstract int line();

    public abstract int column();

    public abstract String lineContents();

    public abstract String toString();

    public abstract String longString();

    public abstract boolean $less(Position position);

    // Unreferenced inner class scala/util/parsing/input/Position$$anonfun$longString$1

/* anonymous class */
    public class .anonfun.longString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final char apply(char x)
        {
            return x != '\t' ? 32 : x;
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToCharacter(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;

    }

}
