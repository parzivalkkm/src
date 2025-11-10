// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Node.java

package fj.data.fingertrees;

import fj.*;
import fj.data.vector.V2;
import fj.data.vector.V3;

// Referenced classes of package fj.data.fingertrees:
//            Measured, Digit, Node3, Node2

public abstract class Node
{

    public abstract Object foldRight(F f, Object obj);

    public abstract Object foldLeft(F f, Object obj);

    public static F foldLeft_(F bff)
    {
        return Function.curry(new F2(bff) {

            public Object f(Object b, Node node)
            {
                return node.foldLeft(bff, b);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Node)obj1);
            }

            final F val$bff;

            
            {
                bff = f1;
                super();
            }
        }
);
    }

    public static F foldRight_(F aff)
    {
        return Function.curry(new F2(aff) {

            public Object f(Object b, Node node)
            {
                return node.foldRight(aff, b);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, (Node)obj1);
            }

            final F val$aff;

            
            {
                aff = f1;
                super();
            }
        }
);
    }

    public final Node map(final F f, final Measured m)
    {
        return (Node)match(new F() {

            public Node f(Node2 node2)
            {
                return new Node2(m, node2.toVector().map(f));
            }

            public volatile Object f(Object obj)
            {
                return f((Node2)obj);
            }

            final Measured val$m;
            final F val$f;
            final Node this$0;

            
            {
                this.this$0 = Node.this;
                m = measured1;
                f = f1;
                super();
            }
        }
, new F() {

            public Node f(Node3 node3)
            {
                return new Node3(m, node3.toVector().map(f));
            }

            public volatile Object f(Object obj)
            {
                return f((Node3)obj);
            }

            final Measured val$m;
            final F val$f;
            final Node this$0;

            
            {
                this.this$0 = Node.this;
                m = measured1;
                f = f1;
                super();
            }
        }
);
    }

    public static F liftM(F f, Measured m)
    {
        return new F(f, m) {

            public Node f(Node node)
            {
                return node.map(f, m);
            }

            public volatile Object f(Object obj)
            {
                return f((Node)obj);
            }

            final F val$f;
            final Measured val$m;

            
            {
                f = f1;
                m = measured1;
                super();
            }
        }
;
    }

    public abstract Digit toDigit();

    Node(Measured m, Object measure)
    {
        this.m = m;
        this.measure = measure;
    }

    public final Object measure()
    {
        return measure;
    }

    Measured measured()
    {
        return m;
    }

    public abstract P2 lookup(F f, int i);

    public abstract Object match(F f, F f1);

    private final Measured m;
    private final Object measure;
}
