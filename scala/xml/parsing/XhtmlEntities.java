// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XhtmlEntities.scala

package scala.xml.parsing;

import scala.*;
import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.xml.dtd.IntDef;
import scala.xml.dtd.ParsedEntityDecl;

// Referenced classes of package scala.xml.parsing:
//            XhtmlEntities$

public final class XhtmlEntities
{

    public static List apply()
    {
        return XhtmlEntities$.MODULE$.apply();
    }

    public static List entities()
    {
        return XhtmlEntities$.MODULE$.entities();
    }

    public static Map entMap()
    {
        return XhtmlEntities$.MODULE$.entMap();
    }

    public static List entList()
    {
        return XhtmlEntities$.MODULE$.entList();
    }

    // Unreferenced inner class scala/xml/parsing/XhtmlEntities$$anonfun$1

/* anonymous class */
    public static class .anonfun._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(Tuple2 x0$2)
        {
            if(x0$2 != null)
                return new Tuple2(x0$2._1(), BoxesRunTime.boxToCharacter((char)x0$2._2$mcI$sp()));
            else
                throw new MatchError(x0$2);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/xml/parsing/XhtmlEntities$$anonfun$2

/* anonymous class */
    public static class .anonfun._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Tuple2 apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return new Tuple2(x0$1._1(), new ParsedEntityDecl((String)x0$1._1(), new IntDef(BoxesRunTime.boxToCharacter((char)x0$1._2$mcI$sp()).toString())));
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;

    }

}
