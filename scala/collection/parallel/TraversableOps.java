// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.Function0;
import scala.Function1;
import scala.collection.parallel.mutable.ParArray;

// Referenced classes of package scala.collection.parallel:
//            ParIterable, ParSeq

public interface TraversableOps
{
    public interface Otherwise
    {

        public abstract Object otherwise(Function0 function0);
    }


    public abstract boolean isParallel();

    public abstract boolean isParIterable();

    public abstract ParIterable asParIterable();

    public abstract boolean isParSeq();

    public abstract ParSeq asParSeq();

    public abstract Otherwise ifParSeq(Function1 function1);

    public abstract ParArray toParArray();
}
