// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RevertibleHistory.scala

package scala.collection.mutable;

import scala.MatchError;
import scala.Tuple2;
import scala.collection.*;
import scala.collection.immutable.List;

// Referenced classes of package scala.collection.mutable:
//            History, Undoable, MutableList

public class RevertibleHistory extends History
    implements Undoable
{

    public void undo()
    {
        List old = log().toList().reverse();
        clear();
        List these1 = old;
        do
        {
            if(these1.isEmpty())
                return;
            Tuple2 tuple2 = (Tuple2)these1.head();
            if(tuple2 != null)
            {
                ((Undoable)tuple2._2()).undo();
                these1 = (List)these1.tail();
            } else
            {
                throw new MatchError(tuple2);
            }
        } while(true);
    }

    public RevertibleHistory()
    {
    }
}
