// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FilterMonadic.scala

package scala.collection.generic;

import scala.Function1;

// Referenced classes of package scala.collection.generic:
//            CanBuildFrom

public interface FilterMonadic
{

    public abstract Object map(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract Object flatMap(Function1 function1, CanBuildFrom canbuildfrom);

    public abstract void foreach(Function1 function1);

    public abstract FilterMonadic withFilter(Function1 function1);
}
