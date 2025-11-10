// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PointedHedgeExp.scala

package scala.util.regexp;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.*;

// Referenced classes of package scala.util.regexp:
//            Base

/**
 * @deprecated Class PointedHedgeExp is deprecated
 */

public abstract class PointedHedgeExp extends Base
{
    public class Node. extends AbstractFunction2
        implements Serializable
    {

        public final String toString()
        {
            return "Node";
        }

        public Node apply(Object label, Base.RegExp r)
        {
            return $outer. new Node(label, r);
        }

        public Option unapply(Node x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.label(), x$0.r())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Node();
        }

        public volatile Object apply(Object v1, Object v2)
        {
            return apply(v1, (Base.RegExp)v2);
        }

        private final PointedHedgeExp $outer;

        public Node.()
        {
            if(PointedHedgeExp.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PointedHedgeExp.this;
                super();
                return;
            }
        }
    }

    public class Node extends Base.RegExp
        implements Product, Serializable
    {

        public Object label()
        {
            return label;
        }

        public Base.RegExp r()
        {
            return r;
        }

        public final boolean isNullable()
        {
            return false;
        }

        public Node copy(Object label, Base.RegExp r)
        {
            return scala$util$regexp$PointedHedgeExp$Node$$$outer(). new Node(label, r);
        }

        public Object copy$default$1()
        {
            return label();
        }

        public Base.RegExp copy$default$2()
        {
            return r();
        }

        public String productPrefix()
        {
            return "Node";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            r();
              goto _L4
_L2:
            label();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Node;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof Node) && ((Node)x$1).scala$util$regexp$PointedHedgeExp$Node$$$outer() == scala$util$regexp$PointedHedgeExp$Node$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Object obj;
            Object obj1;
            Node node;
            Object obj2;
            node = (Node)x$1;
            obj2 = label();
            obj1 = node.label();
            obj = obj2;
            if(obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) goto _L6; else goto _L5
_L5:
            Base.RegExp regexp;
            Base.RegExp regexp1 = r();
            regexp1;
            regexp1;
            regexp = node.r();
            JVM INSTR ifnonnull 144;
               goto _L7 _L8
_L7:
            JVM INSTR pop ;
            if(regexp == null) goto _L9; else goto _L6
_L8:
            regexp;
            equals();
            JVM INSTR ifeq 165;
               goto _L9 _L6
_L9:
            if(!node.canEqual(this)) goto _L6; else goto _L10
_L10:
            if(true) goto _L2; else goto _L4
_L6:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L11
_L4:
            false;
_L11:
            return;
        }

        public PointedHedgeExp scala$util$regexp$PointedHedgeExp$Node$$$outer()
        {
            return (PointedHedgeExp)$outer;
        }

        private final Object label;
        private final Base.RegExp r;
        private final boolean isNullable;

        public Node(Object label, Base.RegExp r)
        {
            this.label = label;
            this.r = r;
            super(PointedHedgeExp.this);
            scala.Product.class.$init$(this);
        }
    }

    public class Point. extends Base.RegExp
        implements Product, Serializable
    {

        public final boolean isNullable()
        {
            return false;
        }

        public String productPrefix()
        {
            return "Point";
        }

        public int productArity()
        {
            return 0;
        }

        public Object productElement(int x$1)
        {
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Point.;
        }

        public int hashCode()
        {
            return 0x49b6570;
        }

        public String toString()
        {
            return "Point";
        }

        private Object readResolve()
        {
            return scala$util$regexp$PointedHedgeExp$Point$$$outer().Point();
        }

        public PointedHedgeExp scala$util$regexp$PointedHedgeExp$Point$$$outer()
        {
            return (PointedHedgeExp)$outer;
        }

        private final boolean isNullable;

        public Point.()
        {
            scala.Product.class.$init$(this);
        }
    }

    public class TopIter. extends AbstractFunction2
        implements Serializable
    {

        public final String toString()
        {
            return "TopIter";
        }

        public TopIter apply(Base.RegExp r1, Base.RegExp r2)
        {
            return $outer. new TopIter(r1, r2);
        }

        public Option unapply(TopIter x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.r1(), x$0.r2())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.TopIter();
        }

        public volatile Object apply(Object v1, Object v2)
        {
            return apply((Base.RegExp)v1, (Base.RegExp)v2);
        }

        private final PointedHedgeExp $outer;

        public TopIter.()
        {
            if(PointedHedgeExp.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PointedHedgeExp.this;
                super();
                return;
            }
        }
    }

    public class TopIter extends Base.RegExp
        implements Product, Serializable
    {

        public Base.RegExp r1()
        {
            return r1;
        }

        public Base.RegExp r2()
        {
            return r2;
        }

        public final boolean isNullable()
        {
            return isNullable;
        }

        public TopIter copy(Base.RegExp r1, Base.RegExp r2)
        {
            return scala$util$regexp$PointedHedgeExp$TopIter$$$outer(). new TopIter(r1, r2);
        }

        public Base.RegExp copy$default$1()
        {
            return r1();
        }

        public Base.RegExp copy$default$2()
        {
            return r2();
        }

        public String productPrefix()
        {
            return "TopIter";
        }

        public int productArity()
        {
            return 2;
        }

        public Object productElement(int x$1)
        {
            x$1;
            JVM INSTR tableswitch 0 1: default 24
        //                       0 46
        //                       1 39;
               goto _L1 _L2 _L3
_L1:
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
_L3:
            r2();
              goto _L4
_L2:
            r1();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof TopIter;
        }

        public int hashCode()
        {
            return ScalaRunTime$.MODULE$._hashCode(this);
        }

        public String toString()
        {
            return ScalaRunTime$.MODULE$._toString(this);
        }

        public boolean equals(Object x$1)
        {
            if(this == x$1) goto _L2; else goto _L1
_L1:
            boolean flag;
            if((x$1 instanceof TopIter) && ((TopIter)x$1).scala$util$regexp$PointedHedgeExp$TopIter$$$outer() == scala$util$regexp$PointedHedgeExp$TopIter$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Base.RegExp regexp;
            TopIter topiter;
            Base.RegExp regexp2;
            topiter = (TopIter)x$1;
            regexp2 = r1();
            regexp2;
            regexp2;
            regexp = topiter.r1();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(regexp == null) goto _L8; else goto _L7
_L6:
            regexp;
            equals();
            JVM INSTR ifeq 117;
               goto _L8 _L7
_L8:
            Base.RegExp regexp1;
            Base.RegExp regexp3 = r2();
            regexp3;
            regexp3;
            regexp1 = topiter.r2();
            JVM INSTR ifnonnull 96;
               goto _L9 _L10
_L9:
            JVM INSTR pop ;
            if(regexp1 == null) goto _L11; else goto _L7
_L10:
            regexp1;
            equals();
            JVM INSTR ifeq 117;
               goto _L11 _L7
_L11:
            if(!topiter.canEqual(this)) goto _L7; else goto _L12
_L12:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L13
_L4:
            false;
_L13:
            return;
        }

        public PointedHedgeExp scala$util$regexp$PointedHedgeExp$TopIter$$$outer()
        {
            return (PointedHedgeExp)$outer;
        }

        private final Base.RegExp r1;
        private final Base.RegExp r2;
        private final boolean isNullable;

        public TopIter(Base.RegExp r1, Base.RegExp r2)
        {
            this.r1 = r1;
            this.r2 = r2;
            super(PointedHedgeExp.this);
            scala.Product.class.$init$(this);
            isNullable = r1.isNullable() && r2.isNullable();
        }
    }


    private Node. Node$lzycompute()
    {
        PointedHedgeExp pointedhedgeexp = this;
        JVM INSTR monitorenter ;
        if(Node$module == null)
            Node$module = new Node.();
        this;
        JVM INSTR monitorexit ;
        return Node$module;
        pointedhedgeexp;
        JVM INSTR monitorexit ;
        throw ;
    }

    private TopIter. TopIter$lzycompute()
    {
        PointedHedgeExp pointedhedgeexp = this;
        JVM INSTR monitorenter ;
        if(TopIter$module == null)
            TopIter$module = new TopIter.();
        this;
        JVM INSTR monitorexit ;
        return TopIter$module;
        pointedhedgeexp;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Point. Point$lzycompute()
    {
        PointedHedgeExp pointedhedgeexp = this;
        JVM INSTR monitorenter ;
        if(Point$module == null)
            Point$module = new Point.();
        this;
        JVM INSTR monitorexit ;
        return Point$module;
        pointedhedgeexp;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Node. Node()
    {
        return Node$module != null ? Node$module : Node$lzycompute();
    }

    public TopIter. TopIter()
    {
        return TopIter$module != null ? TopIter$module : TopIter$lzycompute();
    }

    public Point. Point()
    {
        return Point$module != null ? Point$module : Point$lzycompute();
    }

    public PointedHedgeExp()
    {
    }

    private volatile Node. Node$module;
    private volatile TopIter. TopIter$module;
    private volatile Point. Point$module;
}
