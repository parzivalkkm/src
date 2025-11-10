// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Actor.java

package fj.control.parallel;

import fj.*;
import fj.function.Effect1;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

// Referenced classes of package fj.control.parallel:
//            Strategy, Promise

public final class Actor
{

    public static Actor queueActor(Strategy s, Effect1 ea)
    {
        return actor(Strategy.seqStrategy(), new _cls1(ea, s));
    }

    private Actor(final Strategy s, final F e)
    {
        this.s = s;
        f = new F() {

            public P1 f(Object a)
            {
                return s.par((P1)e.f(a));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final Strategy val$s;
            final F val$e;
            final Actor this$0;

            
            {
                this.this$0 = Actor.this;
                s = strategy;
                e = f1;
                super();
            }
        }
;
    }

    public static Actor actor(Strategy s, Effect1 e)
    {
        return new Actor(s, P1.curry(Effect.f(e)));
    }

    public static Actor actor(Strategy s, F e)
    {
        return new Actor(s, e);
    }

    public P1 act(Object a)
    {
        return (P1)f.f(a);
    }

    public Actor comap(final F f)
    {
        return actor(s, new F() {

            public P1 f(Object b)
            {
                return act(f.f(b));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final F val$f;
            final Actor this$0;

            
            {
                this.this$0 = Actor.this;
                f = f1;
                super();
            }
        }
);
    }

    public Actor promise()
    {
        return actor(s, new Effect1() {

            public void f(Promise b)
            {
                b.to(Actor.this);
            }

            public volatile void f(Object obj)
            {
                f((Promise)obj);
            }

            final Actor this$0;

            
            {
                this.this$0 = Actor.this;
                super();
            }
        }
);
    }

    private final Strategy s;
    private final F f;
}
