// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel;


// Referenced classes of package scala.collection.parallel:
//            Combiner

public interface CombinerFactory
{

    public abstract Combiner apply();

    public abstract boolean doesShareCombiners();
}
