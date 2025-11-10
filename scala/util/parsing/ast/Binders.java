// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Binders.scala

package scala.util.parsing.ast;

import scala.Console$;
import scala.Function0;
import scala.Function1;
import scala.MatchError;
import scala.None$;
import scala.Option;
import scala.Predef;
import scala.Predef$;
import scala.Product;
import scala.Proxy;
import scala.Serializable;
import scala.Some;
import scala.Tuple2;
import scala.collection.AbstractIterable;
import scala.collection.IterableLike;
import scala.collection.Iterator;
import scala.collection.LinearSeqOptimized;
import scala.collection.TraversableOnce;
import scala.collection.immutable.List;
import scala.collection.mutable.LinkedHashMap;
import scala.collection.mutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;
import scala.runtime.NonLocalReturnControl;
import scala.runtime.ScalaRunTime$;
import scala.runtime.StringAdd$;
import scala.util.parsing.input.Position;
import scala.util.parsing.input.Positional;

// Referenced classes of package scala.util.parsing.ast:
//            AbstractSyntax, Mappable

public interface Binders
    extends AbstractSyntax, Mappable
{
    public class Scope extends AbstractIterable
    {

        private Map substitution()
        {
            return substitution;
        }

        public int id()
        {
            return id;
        }

        public Iterator iterator()
        {
            return substitution().keysIterator();
        }

        public AbstractSyntax.NameElement apply(int i)
        {
            return (AbstractSyntax.NameElement)iterator().toList().apply(i);
        }

        public boolean binds(AbstractSyntax.NameElement b)
        {
            return substitution().contains(b);
        }

        public Option indexFor(AbstractSyntax.NameElement b)
        {
            Object obj = new Object();
            Iterator iter = iterator().zipWithIndex();
            iter.withFilter(new Serializable() {

                public final boolean apply(Tuple2 check$ifrefutable$1)
                {
                    boolean flag;
                    if(check$ifrefutable$1 != null)
                        flag = true;
                    else
                        flag = false;
                    return flag;
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply((Tuple2)v1));
                }

                public static final long serialVersionUID = 0L;

            }
).foreach(new Serializable(b, obj) {

                public final void apply(Tuple2 x$1)
                {
                    String s;
                    String s1;
                    if(x$1 == null)
                        break MISSING_BLOCK_LABEL_118;
                    s1 = ((AbstractSyntax.NameElement)x$1._1()).name();
                    s1;
                    s1;
                    s = b$1.name();
                    JVM INSTR ifnonnull 38;
                       goto _L1 _L2
_L1:
                    break MISSING_BLOCK_LABEL_30;
_L2:
                    break MISSING_BLOCK_LABEL_38;
                    JVM INSTR pop ;
                    if(s != null)
                        break MISSING_BLOCK_LABEL_73;
                    break MISSING_BLOCK_LABEL_45;
                    s;
                    equals();
                    JVM INSTR ifeq 73;
                       goto _L3 _L4
_L3:
                    break MISSING_BLOCK_LABEL_45;
_L4:
                    break MISSING_BLOCK_LABEL_73;
                    throw new NonLocalReturnControl(nonLocalReturnKey1$1, new Some(BoxesRunTime.boxToInteger(x$1._2$mcI$sp() + 1)));
                    Console$.MODULE$.println((new StringBuilder()).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(x$1._1()), "!=")).append(b$1).toString());
                    return;
                    throw new MatchError(x$1);
                }

                public final volatile Object apply(Object v1)
                {
                    apply((Tuple2)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final AbstractSyntax.NameElement b$1;
                private final Object nonLocalReturnKey1$1;

                public 
                {
                    this.b$1 = b$1;
                    this.nonLocalReturnKey1$1 = nonLocalReturnKey1$1;
                    super();
                }
            }
);
            None$.MODULE$;
              goto _L1
            JVM INSTR dup ;
            NonLocalReturnControl nonlocalreturncontrol;
            nonlocalreturncontrol;
            key();
            obj;
            JVM INSTR if_acmpne 72;
               goto _L2 _L3
_L2:
            (Option)nonlocalreturncontrol.value();
_L1:
            return;
_L3:
            throw nonlocalreturncontrol;
        }

        public void addBinder(AbstractSyntax.NameElement b)
        {
            substitution().$plus$eq(scala.Predef.Pair..MODULE$.apply(b, b));
        }

        public boolean canAddBinder(AbstractSyntax.NameElement b)
        {
            return !binds(b);
        }

        public void substitute(AbstractSyntax.NameElement b, AbstractSyntax.Element value)
        {
            substitution().update(b, value);
        }

        public AbstractSyntax.Element getElementFor(AbstractSyntax.NameElement b)
        {
            return (AbstractSyntax.Element)substitution().apply(b);
        }

        public String toString()
        {
            return (new StringBuilder()).append(iterator().toList().mkString("[", ", ", "]")).append("!").append(BoxesRunTime.boxToInteger(id())).toString();
        }

        public List bindersToString()
        {
            return iterator().map(new Serializable() {

                public final String apply(AbstractSyntax.NameElement b)
                {
                    return (new StringBuilder()).append(StringAdd$.MODULE$.$plus$extension(Predef$.MODULE$.any2stringadd(b), "!")).append(BoxesRunTime.boxToInteger($outer.id())).toString();
                }

                public final volatile Object apply(Object v1)
                {
                    return apply((AbstractSyntax.NameElement)v1);
                }

                public static final long serialVersionUID = 0L;
                private final Scope $outer;

                public 
                {
                    if(Scope.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = Scope.this;
                        super();
                        return;
                    }
                }
            }
).toList();
        }

        public Scope allowForwardRef()
        {
            return this;
        }

        public Scope nested()
        {
            return this;
        }

        public void onEnter()
        {
        }

        public void onLeft()
        {
        }

        public Binders scala$util$parsing$ast$Binders$Scope$$$outer()
        {
            return $outer;
        }

        private final Map substitution;
        private final int id;
        public final Binders $outer;

        public Scope()
        {
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                substitution = new LinkedHashMap();
                id = scala$util$parsing$ast$Binders$$_Binder().genId();
                return;
            }
        }
    }

    public class _Binder.
    {

        public int scala$util$parsing$ast$Binders$_Binder$$currentId()
        {
            return scala$util$parsing$ast$Binders$_Binder$$currentId;
        }

        public void scala$util$parsing$ast$Binders$_Binder$$currentId_$eq(int x$1)
        {
            scala$util$parsing$ast$Binders$_Binder$$currentId = x$1;
        }

        public int genId()
        {
            return BoxesRunTime.unboxToInt($outer.return_(BoxesRunTime.boxToInteger(scala$util$parsing$ast$Binders$_Binder$$currentId())).andDo(new Serializable(this) {

                public final void apply()
                {
                    $outer.eq($outer.currentId() + 1);
                }

                public void apply$mcV$sp()
                {
                    $outer.eq($outer.currentId() + 1);
                }

                public final volatile Object apply()
                {
                    apply();
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                public final _Binder. $outer;

                public 
                {
                    if($outer == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = $outer;
                        super();
                        return;
                    }
                }
            }
));
        }

        private int scala$util$parsing$ast$Binders$_Binder$$currentId;
        private final Binders $outer;

        public _Binder.()
        {
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                scala$util$parsing$ast$Binders$_Binder$$currentId = 0;
                return;
            }
        }
    }

    public abstract class BinderEnv
    {

        public abstract Option apply(AbstractSyntax.NameElement nameelement);

        public BinderEnv extend(AbstractSyntax.NameElement v, Scope x)
        {
            return new BinderEnv(v, x) {

                public Option apply(AbstractSyntax.NameElement w)
                {
                    w;
                    AbstractSyntax.NameElement nameelement = v$1;
                    if(w != null) goto _L2; else goto _L1
_L1:
                    JVM INSTR pop ;
                    if(nameelement == null) goto _L4; else goto _L3
_L2:
                    nameelement;
                    equals();
                    JVM INSTR ifeq 39;
                       goto _L4 _L3
_L4:
                    new Some(x$3);
                      goto _L5
_L3:
                    $outer.apply(w);
_L5:
                    return;
                }

                private final BinderEnv $outer;
                private final AbstractSyntax.NameElement v$1;
                private final Scope x$3;

                public 
                {
                    if(BinderEnv.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = BinderEnv.this;
                        this.v$1 = v$1;
                        this.x$3 = x$3;
                        super(outer());
                        return;
                    }
                }
            }
;
        }

        public Binders scala$util$parsing$ast$Binders$BinderEnv$$$outer()
        {
            return $outer;
        }

        public final Binders $outer;

        public BinderEnv()
        {
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                return;
            }
        }
    }

    public class UnderBinder
        implements AbstractSyntax.Element, BindingSensitive
    {

        public Position pos()
        {
            return pos;
        }

        public void pos_$eq(Position x$1)
        {
            pos = x$1;
        }

        public Positional setPos(Position newpos)
        {
            return scala.util.parsing.input.Positional.class.setPos(this, newpos);
        }

        public Scope scope()
        {
            return scope;
        }

        public Object scala$util$parsing$ast$Binders$$element()
        {
            return scala$util$parsing$ast$Binders$$element;
        }

        public String toString()
        {
            return (new StringBuilder()).append("(").append(scope().toString()).append(") in { ").append(scala$util$parsing$ast$Binders$$element().toString()).append(" }").toString();
        }

        public Object cloneElementWithSubst(scala.collection.immutable.Map subst)
        {
            return ((Mappable.Mappable)evidence$5.apply(scala$util$parsing$ast$Binders$$element())).gmap(new Mappable.Mapper(subst) {

                public Object apply(Object x, Function1 evidence$6)
                {
                    Object obj;
                    if((x instanceof AbstractSyntax.NameElement) && ((AbstractSyntax.NameElement)x).scala$util$parsing$ast$AbstractSyntax$NameElement$$$outer() == $outer.outer() && subst$1.contains(x))
                        obj = subst$1.get(x);
                    else
                        obj = x;
                    return obj;
                }

                private final UnderBinder $outer;
                private final scala.collection.immutable.Map subst$1;

                public 
                {
                    if(UnderBinder.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = UnderBinder.this;
                        this.subst$1 = subst$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Object cloneElementNoBoundElements()
        {
            return ((Mappable.Mappable)evidence$5.apply(scala$util$parsing$ast$Binders$$element())).gmap(new Mappable.Mapper() {

                public Object apply(Object x, Function1 evidence$7)
                {
                    Object obj;
                    if((x instanceof BoundElement) && ((BoundElement)x).outer() == $outer.outer())
                    {
                        BoundElement boundelement = (BoundElement)x;
                        obj = $outer.outer(). new UnboundElement(boundelement.el());
                    } else
                    {
                        obj = x;
                    }
                    return obj;
                }

                private final UnderBinder $outer;

                public 
                {
                    if(UnderBinder.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = UnderBinder.this;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Object extract()
        {
            return cloneElementNoBoundElements();
        }

        public Object extract(scala.collection.immutable.Map subst)
        {
            return cloneElementWithSubst(subst);
        }

        public String elementToString()
        {
            return scala$util$parsing$ast$Binders$$element().toString();
        }

        public Binders scala$util$parsing$ast$Binders$UnderBinder$$$outer()
        {
            return $outer;
        }

        private final Scope scope;
        private final Object scala$util$parsing$ast$Binders$$element;
        private final Function1 evidence$5;
        public final Binders $outer;
        private Position pos;

        public UnderBinder(Scope scope, Object element, Function1 evidence$5)
        {
            this.scope = scope;
            scala$util$parsing$ast$Binders$$element = element;
            this.evidence$5 = evidence$5;
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                scala.util.parsing.input.Positional.class.$init$(this);
                return;
            }
        }
    }

    public class UnderBinder.
    {

        public UnderBinder apply(Scope scope, Object element, Function1 evidence$11)
        {
            return $outer. new UnderBinder(scope, element, evidence$11);
        }

        public UnderBinder unit(Object x, Function1 evidence$12)
        {
            Scope scope = $outer. new Scope();
            UnderBinder. 1 = $outer.UnderBinder();
            return 1.$outer. new UnderBinder(scope, x, evidence$12);
        }

        public final Binders $outer;

        public UnderBinder.()
        {
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                return;
            }
        }
    }

    public interface ReturnAndDo
    {

        public abstract Object andDo(Function0 function0);
    }

    public class BoundElement.
        implements Serializable
    {

        public final String toString()
        {
            return "BoundElement";
        }

        public BoundElement apply(AbstractSyntax.NameElement el, Scope scope)
        {
            return $outer. new BoundElement(el, scope);
        }

        public Option unapply(BoundElement x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(x$0.el(), x$0.scope())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.BoundElement();
        }

        private final Binders $outer;

        public BoundElement.()
        {
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                return;
            }
        }
    }

    public class BoundElement
        implements AbstractSyntax.NameElement, Proxy, BindingSensitive, Product, Serializable
    {

        public int hashCode()
        {
            return scala.Proxy.class.hashCode(this);
        }

        public boolean equals(Object that)
        {
            return scala.Proxy.class.equals(this, that);
        }

        public Position pos()
        {
            return pos;
        }

        public void pos_$eq(Position x$1)
        {
            pos = x$1;
        }

        public Positional setPos(Position newpos)
        {
            return scala.util.parsing.input.Positional.class.setPos(this, newpos);
        }

        public AbstractSyntax.NameElement el()
        {
            return el;
        }

        public Scope scope()
        {
            return scope;
        }

        public AbstractSyntax.Element self()
        {
            return scope().getElementFor(el());
        }

        public String name()
        {
            return ((AbstractSyntax.NameElement)self()).name();
        }

        public String toString()
        {
            return (new StringBuilder()).append(scala.Proxy.class.toString(this)).append("@").append(BoxesRunTime.boxToInteger(scope().id())).toString();
        }

        public boolean alpha_$eq$eq(BoundElement other)
        {
            Option option;
            Option option1 = scope().indexFor(el());
            option1;
            option1;
            option = other.scope().indexFor(other.el());
            JVM INSTR ifnonnull 35;
               goto _L1 _L2
_L1:
            JVM INSTR pop ;
            if(option == null) goto _L4; else goto _L3
_L2:
            option;
            equals();
            JVM INSTR ifeq 46;
               goto _L4 _L3
_L4:
            true;
              goto _L5
_L3:
            false;
_L5:
            return;
        }

        public BoundElement copy(AbstractSyntax.NameElement el, Scope scope)
        {
            return scala$util$parsing$ast$Binders$BoundElement$$$outer(). new BoundElement(el, scope);
        }

        public AbstractSyntax.NameElement copy$default$1()
        {
            return el();
        }

        public Scope copy$default$2()
        {
            return scope();
        }

        public String productPrefix()
        {
            return "BoundElement";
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
            scope();
              goto _L4
_L2:
            el();
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof BoundElement;
        }

        public Binders scala$util$parsing$ast$Binders$BoundElement$$$outer()
        {
            return $outer;
        }

        public AbstractSyntax scala$util$parsing$ast$AbstractSyntax$NameElement$$$outer()
        {
            return scala$util$parsing$ast$Binders$BoundElement$$$outer();
        }

        public volatile Object self()
        {
            return self();
        }

        private final AbstractSyntax.NameElement el;
        private final Scope scope;
        public final Binders $outer;
        private Position pos;

        public BoundElement(AbstractSyntax.NameElement el, Scope scope)
        {
            this.el = el;
            this.scope = scope;
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                scala.util.parsing.input.Positional.class.$init$(this);
                AbstractSyntax.NameElement.class.$init$(this);
                scala.Proxy.class.$init$(this);
                scala.Product.class.$init$(this);
                return;
            }
        }
    }

    public class EmptyBinderEnv. extends BinderEnv
    {

        public Option apply(AbstractSyntax.NameElement v)
        {
            return None$.MODULE$;
        }

        public EmptyBinderEnv.()
        {
        }
    }

    public class UnboundElement
        implements AbstractSyntax.NameElement
    {

        public boolean equals(Object that)
        {
            return AbstractSyntax.NameElement.class.equals(this, that);
        }

        public Position pos()
        {
            return pos;
        }

        public void pos_$eq(Position x$1)
        {
            pos = x$1;
        }

        public Positional setPos(Position newpos)
        {
            return scala.util.parsing.input.Positional.class.setPos(this, newpos);
        }

        private AbstractSyntax.NameElement el()
        {
            return el;
        }

        public String name()
        {
            return (new StringBuilder()).append(el().name()).append("@??").toString();
        }

        public Binders scala$util$parsing$ast$Binders$UnboundElement$$$outer()
        {
            return $outer;
        }

        public AbstractSyntax scala$util$parsing$ast$AbstractSyntax$NameElement$$$outer()
        {
            return scala$util$parsing$ast$Binders$UnboundElement$$$outer();
        }

        private final AbstractSyntax.NameElement el;
        public final Binders $outer;
        private Position pos;

        public UnboundElement(AbstractSyntax.NameElement el)
        {
            this.el = el;
            if(Binders.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Binders.this;
                super();
                scala.util.parsing.input.Positional.class.$init$(this);
                AbstractSyntax.NameElement.class.$init$(this);
                return;
            }
        }
    }

    public interface BindingSensitive
    {
    }


    public abstract BoundElement. BoundElement();

    public abstract Mappable.Mappable UnderBinderIsMappable(UnderBinder underbinder, Function1 function1, Function1 function1_1);

    public abstract Mappable.Mappable ScopeIsMappable(Scope scope, Function1 function1);

    public abstract Mappable.Mappable NameElementIsMappable(AbstractSyntax.NameElement nameelement);

    public abstract Mappable.Mappable UserNameElementIsMappable(AbstractSyntax.NameElement nameelement);

    public abstract UnderBinder. UnderBinder();

    public abstract UnderBinder sequence(List list, Function1 function1);

    public abstract List unsequence(UnderBinder underbinder, Function1 function1);

    public abstract EmptyBinderEnv. EmptyBinderEnv();

    public abstract ReturnAndDo return_(Object obj);

    public abstract _Binder. scala$util$parsing$ast$Binders$$_Binder();

    // Unreferenced inner class scala/util/parsing/ast/Binders$$anon$7

/* anonymous class */
    public class .anon._cls7
        implements Mappable.Mappable
    {

        public Object everywhere(Mappable.Mapper f, Function1 c)
        {
            return scala.util.parsing.ast.Mappable.Mappable.class.everywhere(this, f, c);
        }

        public UnderBinder gmap(Mappable.Mapper f)
        {
            Function1 function1 = evidence$9$1;
            Object obj = f.apply(ub$1.element(), evidence$9$1);
            Scope scope = (Scope)f.apply(ub$1.scope(), new .anonfun.gmap._cls4());
            UnderBinder. 1 = $outer.UnderBinder();
            return 1.outer. new UnderBinder(scope, obj, function1);
        }

        public Binders scala$util$parsing$ast$Binders$$anon$$$outer()
        {
            return $outer;
        }

        public Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mappable.Mapper f)
        {
            return gmap(f);
        }

        private final Binders $outer;
        private final UnderBinder ub$1;
        public final Function1 evidence$8$1;
        private final Function1 evidence$9$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.ub$1 = ub$1;
                    this.evidence$8$1 = evidence$8$1;
                    this.evidence$9$1 = evidence$9$1;
                    super();
                    scala.util.parsing.ast.Mappable.Mappable.class.$init$(this);
                    return;
                }
            }

        // Unreferenced inner class scala/util/parsing/ast/Binders$$anon$7$$anonfun$gmap$4

/* anonymous class */
        public class .anonfun.gmap._cls4 extends AbstractFunction1
            implements Serializable
        {

            public final Mappable.Mappable apply(Scope scope)
            {
    public class .anon._cls7
        implements Mappable.Mappable
    {

        public Object everywhere(Mappable.Mapper f, Function1 c)
        {
            return scala.util.parsing.ast.Mappable.Mappable.class.everywhere(this, f, c);
        }

        public UnderBinder gmap(Mappable.Mapper f)
        {
            Function1 function1 = evidence$9$1;
            Object obj = f.apply(ub$1.element(), evidence$9$1);
            Scope scope = (Scope)f.apply(ub$1.scope(), new .anonfun.gmap._cls4());
            UnderBinder. 1 = $outer.UnderBinder();
            return 1.outer. new UnderBinder(scope, obj, function1);
        }

        public Binders scala$util$parsing$ast$Binders$$anon$$$outer()
        {
            return $outer;
        }

        public Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mappable.Mapper f)
        {
            return gmap(f);
        }

        private final Binders $outer;
        private final UnderBinder ub$1;
        public final Function1 evidence$8$1;
        private final Function1 evidence$9$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.ub$1 = ub$1;
                    this.evidence$8$1 = evidence$8$1;
                    this.evidence$9$1 = evidence$9$1;
                    super();
                    scala.util.parsing.ast.Mappable.Mappable.class.$init$(this);
                    return;
                }
            }

        // Unreferenced inner class scala/util/parsing/ast/Binders$$anon$7$$anonfun$gmap$4

/* anonymous class */
                return $outer.outer().ScopeIsMappable(scope, $outer._fld1);
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Scope)v1);
            }

            public static final long serialVersionUID = 0L;
            private final .anon._cls7 $outer;

                    public 
                    {
                        if(.anon._cls7.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls7.this;
                            super();
                            return;
                        }
                    }
        }

    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anon$8

/* anonymous class */
    public class .anon._cls8
        implements Mappable.Mappable
    {

        public Object everywhere(Mappable.Mapper f, Function1 c)
        {
            return scala.util.parsing.ast.Mappable.Mappable.class.everywhere(this, f, c);
        }

        public Scope gmap(Mappable.Mapper f)
        {
            Scope newScope = $outer. new Scope();
            scope$1.foreach(new Serializable(f, newScope) {

                public final void apply(AbstractSyntax.NameElement b)
                {
    public class .anon._cls8
        implements Mappable.Mappable
    {

        public Object everywhere(Mappable.Mapper f, Function1 c)
        {
            return scala.util.parsing.ast.Mappable.Mappable.class.everywhere(this, f, c);
        }

        public Scope gmap(Mappable.Mapper f)
        {
            Scope newScope = $outer. new Scope();
            scope$1.foreach(new Serializable(f, newScope)                     newScope$1.addBinder((AbstractSyntax.NameElement)f$3.apply(b, $outer._fld1));
                }

                public final volatile Object apply(Object v1)
                {
                    apply((AbstractSyntax.NameElement)v1);
                    return BoxedUnit.UNIT;
                }

                public static final long serialVersionUID = 0L;
                private final .anon._cls8 $outer;
                private final Mappable.Mapper f$3;
                private final Scope newScope$1;

                    public 
                    {
                        if(.anon._cls8.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls8.this;
                            this.f$3 = f$3;
                            this.newScope$1 = newScope$1;
                            super();
                            return;
                        }
                    }
            }
);
            return newScope;
        }

        public Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mappable.Mapper f)
        {
            return gmap(f);
        }

        private final Binders $outer;
        private final Scope scope$1;
        public final Function1 evidence$10$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.scope$1 = scope$1;
                    this.evidence$10$1 = evidence$10$1;
                    super();
                    scala.util.parsing.ast.Mappable.Mappable.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anon$9

/* anonymous class */
    public class .anon._cls9
        implements Mappable.Mappable
    {

        public Object everywhere(Mappable.Mapper f, Function1 c)
        {
            return scala.util.parsing.ast.Mappable.Mappable.class.everywhere(this, f, c);
        }

        public AbstractSyntax.NameElement gmap(Mappable.Mapper f)
        {
            AbstractSyntax.NameElement nameelement = self$1;
            Object obj;
            if(nameelement instanceof BoundElement)
            {
                BoundElement boundelement = (BoundElement)nameelement;
                obj = $outer. new BoundElement((AbstractSyntax.NameElement)f.apply(boundelement.el(), new Serializable() {

                    public final Mappable.Mappable apply(AbstractSyntax.NameElement self)
                    {
    public class .anon._cls9
        implements Mappable.Mappable
    {

        public Object everywhere(Mappable.Mapper f, Function1 c)
        {
            return scala.util.parsing.ast.Mappable.Mappable.class.everywhere(this, f, c);
        }

        public AbstractSyntax.NameElement gmap(Mappable.Mapper f)
        {
            AbstractSyntax.NameElement nameelement = self$1;
            Object obj;
            if(nameelement instanceof BoundElement)
            {
                BoundElement boundelement = (BoundElement)nameelement;
                obj = $outer. new BoundElement((AbstractSyntax.NameElement)f.apply(boundelement.el(), new Serializable()                         return $outer.outer().NameElementIsMappable(self);
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((AbstractSyntax.NameElement)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    private final .anon._cls9 $outer;

                    public 
                    {
                        if(.anon._cls9.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls9.this;
                            super();
                            return;
                        }
                    }
                }
), (Scope)f.apply(boundelement.scope(), new Serializable() {

                    public final Mappable.Mappable apply(Scope scope)
                    {
                        return $outer.outer().ScopeIsMappable(scope, new Serializable() {

                            public final Mappable.Mappable apply(AbstractSyntax.NameElement self)
                            {
                                return $outer.outer.outer().NameElementIsMappable(self);
                            }

                            public final volatile Object apply(Object v1)
                            {
                                return apply((AbstractSyntax.NameElement)v1);
                            }

                            public static final long serialVersionUID = 0L;
                            private final .anonfun.gmap._cls7 $outer;

                        public 
                        {
                            if(.anonfun.gmap._cls7.this == null)
                            {
                                throw new NullPointerException();
                            } else
                            {
                                this.$outer = .anonfun.gmap._cls7.this;
                                super();
                                return;
                            }
                        }
                        }
);
                    }

                    public .anon._cls9 scala$util$parsing$ast$Binders$$anon$$anonfun$$$outer()
                    {
                        return $outer;
                    }

                    public final volatile Object apply(Object v1)
                    {
                        return apply((Scope)v1);
                    }

                    public static final long serialVersionUID = 0L;
                    public final .anon._cls9 $outer;

                    public 
                    {
                        if(.anon._cls9.this == null)
                        {
                            throw new NullPointerException();
                        } else
                        {
                            this.$outer = .anon._cls9.this;
                            super();
                            return;
                        }
                    }
                }
));
            } else
            {
                obj = (AbstractSyntax.NameElement)$outer.UserNameElementIsMappable(self$1).gmap(f);
            }
            return ((AbstractSyntax.NameElement) (obj));
        }

        public Binders scala$util$parsing$ast$Binders$$anon$$$outer()
        {
            return $outer;
        }

        public Mappable scala$util$parsing$ast$Mappable$Mappable$$$outer()
        {
            return $outer;
        }

        public volatile Object gmap(Mappable.Mapper f)
        {
            return gmap(f);
        }

        private final Binders $outer;
        private final AbstractSyntax.NameElement self$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.self$1 = self$1;
                    super();
                    scala.util.parsing.ast.Mappable.Mappable.class.$init$(this);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anon$11

/* anonymous class */
    public class .anon._cls11
        implements ReturnAndDo
    {

        private Object r()
        {
            return r;
        }

        public Object andDo(Function0 block)
        {
            block.apply$mcV$sp();
            return r();
        }

        private final Object r;

            public 
            {
                r = result$1;
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anonfun$sequence$1

/* anonymous class */
    public class .anonfun.sequence._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Mappable.Mappable apply(List xs)
        {
            return $outer.ListIsMappable(xs, evidence$13$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Binders $outer;
        private final Function1 evidence$13$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.evidence$13$1 = evidence$13$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anonfun$sequence$2

/* anonymous class */
    public class .anonfun.sequence._cls2 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(UnderBinder x$2)
        {
            return x$2.element();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((UnderBinder)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anonfun$sequence$3

/* anonymous class */
    public class .anonfun.sequence._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final Mappable.Mappable apply(List xs)
        {
            return $outer.ListIsMappable(xs, evidence$13$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((List)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Binders $outer;
        private final Function1 evidence$13$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.evidence$13$1 = evidence$13$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/util/parsing/ast/Binders$$anonfun$unsequence$1

/* anonymous class */
    public class .anonfun.unsequence._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final UnderBinder apply(Object sc)
        {
            return $outer.UnderBinder().apply(orig$1.scope(), sc, evidence$14$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final Binders $outer;
        private final UnderBinder orig$1;
        private final Function1 evidence$14$1;

            public 
            {
                if(Binders.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Binders.this;
                    this.orig$1 = orig$1;
                    this.evidence$14$1 = evidence$14$1;
                    super();
                    return;
                }
            }
    }

}
