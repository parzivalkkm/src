// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Combiner.scala

package scala.collection.parallel;

import scala.collection.Parallel;
import scala.collection.generic.Sizing;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.parallel:
//            TaskSupport

public interface Combiner
    extends Builder, Sizing, Parallel
{

    public abstract TaskSupport _combinerTaskSupport();

    public abstract void _combinerTaskSupport_$eq(TaskSupport tasksupport);

    public abstract TaskSupport combinerTaskSupport();

    public abstract void combinerTaskSupport_$eq(TaskSupport tasksupport);

    public abstract Combiner combine(Combiner combiner);

    public abstract boolean canBeShared();

    public abstract Object resultWithTaskSupport();
}
