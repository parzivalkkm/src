// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;

import scala.Function0;
import scala.Function1;
import scala.collection.generic.CanCombineFrom;

public interface FactoryOps
{
    public interface Otherwise
    {

        public abstract Object otherwise(Function0 function0);
    }


    public abstract boolean isParallel();

    public abstract CanCombineFrom asParallel();

    public abstract Otherwise ifParallel(Function1 function1);
}
