// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrettyPrinter.scala

package scala.xml;

import scala.*;
import scala.collection.*;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.xml:
//            Utility$, Node, XML$, MetaData, 
//            NamespaceBinding, Text$, Atom, Comment, 
//            EntityRef, ProcInstr, Group, TextBuffer$, 
//            TextBuffer

public class PrettyPrinter
{
    public class Box. extends AbstractFunction2
        implements Serializable
    {

        public final String toString()
        {
            return "Box";
        }

        public Box apply(int col, String s)
        {
            return $outer. new Box(col, s);
        }

        public Option unapply(Box x$0)
        {
            return ((Option) (x$0 != null ? new Some(new Tuple2(BoxesRunTime.boxToInteger(x$0.col()), x$0.s())) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Box();
        }

        public volatile Object apply(Object v1, Object v2)
        {
            return apply(BoxesRunTime.unboxToInt(v1), (String)v2);
        }

        private final PrettyPrinter $outer;

        public Box.()
        {
            if(PrettyPrinter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PrettyPrinter.this;
                super();
                return;
            }
        }
    }

    public class Box extends Item
        implements Product, Serializable
    {

        public int col()
        {
            return col;
        }

        public String s()
        {
            return s;
        }

        public Box copy(int col, String s)
        {
            return scala$xml$PrettyPrinter$Box$$$outer(). new Box(col, s);
        }

        public int copy$default$1()
        {
            return col();
        }

        public String copy$default$2()
        {
            return s();
        }

        public String productPrefix()
        {
            return "Box";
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
            s();
              goto _L4
_L2:
            BoxesRunTime.boxToInteger(col());
_L4:
            return;
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Box;
        }

        public int hashCode()
        {
            return Statics.finalizeHash(Statics.mix(Statics.mix(0xcafebabe, col()), Statics.anyHash(s())), 2);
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
            if((x$1 instanceof Box) && ((Box)x$1).scala$xml$PrettyPrinter$Box$$$outer() == scala$xml$PrettyPrinter$Box$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Box box = (Box)x$1;
            if(col() != box.col()) goto _L6; else goto _L5
_L5:
            String s1;
            String s2 = s();
            s2;
            s2;
            s1 = box.s();
            JVM INSTR ifnonnull 77;
               goto _L7 _L8
_L7:
            JVM INSTR pop ;
            if(s1 == null) goto _L9; else goto _L6
_L8:
            s1;
            equals();
            JVM INSTR ifeq 97;
               goto _L9 _L6
_L9:
            if(!box.canEqual(this)) goto _L6; else goto _L10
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

        public PrettyPrinter scala$xml$PrettyPrinter$Box$$$outer()
        {
            return $outer;
        }

        private final int col;
        private final String s;

        public Box(int col, String s)
        {
            this.col = col;
            this.s = s;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public class Para. extends AbstractFunction1
        implements Serializable
    {

        public final String toString()
        {
            return "Para";
        }

        public Para apply(String s)
        {
            return $outer. new Para(s);
        }

        public Option unapply(Para x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.s()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return $outer.Para();
        }

        public volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        private final PrettyPrinter $outer;

        public Para.()
        {
            if(PrettyPrinter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PrettyPrinter.this;
                super();
                return;
            }
        }
    }

    public class Item
    {

        public PrettyPrinter scala$xml$PrettyPrinter$Item$$$outer()
        {
            return $outer;
        }

        public final PrettyPrinter $outer;

        public Item()
        {
            if(PrettyPrinter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PrettyPrinter.this;
                super();
                return;
            }
        }
    }

    public class Para extends Item
        implements Product, Serializable
    {

        public String s()
        {
            return s;
        }

        public Para copy(String s)
        {
            return scala$xml$PrettyPrinter$Para$$$outer(). new Para(s);
        }

        public String copy$default$1()
        {
            return s();
        }

        public String productPrefix()
        {
            return "Para";
        }

        public int productArity()
        {
            return 1;
        }

        public Object productElement(int x$1)
        {
            switch(x$1)
            {
            default:
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());

            case 0: // '\0'
                return s();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Para;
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
            if((x$1 instanceof Para) && ((Para)x$1).scala$xml$PrettyPrinter$Para$$$outer() == scala$xml$PrettyPrinter$Para$$$outer())
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            String s1;
            Para para;
            String s2;
            para = (Para)x$1;
            s2 = s();
            s2;
            s2;
            s1 = para.s();
            JVM INSTR ifnonnull 65;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(s1 == null) goto _L8; else goto _L7
_L6:
            s1;
            equals();
            JVM INSTR ifeq 85;
               goto _L8 _L7
_L8:
            if(!para.canEqual(this)) goto _L7; else goto _L9
_L9:
            if(true) goto _L2; else goto _L4
_L7:
            if(true) goto _L4; else goto _L2
_L2:
            true;
              goto _L10
_L4:
            false;
_L10:
            return;
        }

        public PrettyPrinter scala$xml$PrettyPrinter$Para$$$outer()
        {
            return $outer;
        }

        private final String s;

        public Para(String s)
        {
            this.s = s;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public class Break. extends Item
        implements Product, Serializable
    {

        public String toString()
        {
            return "\\";
        }

        public String productPrefix()
        {
            return "Break";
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
            return x$1 instanceof Break.;
        }

        public int hashCode()
        {
            return 0x3d768df;
        }

        private Object readResolve()
        {
            return scala$xml$PrettyPrinter$Break$$$outer().Break();
        }

        public PrettyPrinter scala$xml$PrettyPrinter$Break$$$outer()
        {
            return $outer;
        }

        public Break.()
        {
            scala.Product.class.$init$(this);
        }
    }

    public class BrokenException extends Exception
    {

        public PrettyPrinter scala$xml$PrettyPrinter$BrokenException$$$outer()
        {
            return $outer;
        }

        public final PrettyPrinter $outer;

        public BrokenException()
        {
            if(PrettyPrinter.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = PrettyPrinter.this;
                super();
                return;
            }
        }
    }


    private Break. Break$lzycompute()
    {
        PrettyPrinter prettyprinter = this;
        JVM INSTR monitorenter ;
        if(Break$module == null)
            Break$module = new Break.();
        this;
        JVM INSTR monitorexit ;
        return Break$module;
        prettyprinter;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Box. Box$lzycompute()
    {
        PrettyPrinter prettyprinter = this;
        JVM INSTR monitorenter ;
        if(Box$module == null)
            Box$module = new Box.();
        this;
        JVM INSTR monitorexit ;
        return Box$module;
        prettyprinter;
        JVM INSTR monitorexit ;
        throw ;
    }

    private Para. Para$lzycompute()
    {
        PrettyPrinter prettyprinter = this;
        JVM INSTR monitorenter ;
        if(Para$module == null)
            Para$module = new Para.();
        this;
        JVM INSTR monitorexit ;
        return Para$module;
        prettyprinter;
        JVM INSTR monitorexit ;
        throw ;
    }

    public Break. Break()
    {
        return Break$module != null ? Break$module : Break$lzycompute();
    }

    public Box. Box()
    {
        return Box$module != null ? Box$module : Box$lzycompute();
    }

    public Para. Para()
    {
        return Para$module != null ? Para$module : Para$lzycompute();
    }

    public List items()
    {
        return items;
    }

    public void items_$eq(List x$1)
    {
        items = x$1;
    }

    public int cur()
    {
        return cur;
    }

    public void cur_$eq(int x$1)
    {
        cur = x$1;
    }

    public void reset()
    {
        cur_$eq(0);
        items_$eq(Nil$.MODULE$);
    }

    public List cut(String s, int ind)
    {
        List last;
        int tmp = width - cur();
        if(s.length() <= tmp)
            return List$.MODULE$.apply(Predef$.MODULE$.wrapRefArray((Object[])(new Box[] {
                new Box(ind, s)
            })));
        new StringBuilder();
        int i = s.indexOf(' ');
        if(i > tmp || i == -1)
            throw new BrokenException();
        last = Nil$.MODULE$;
        for(; i != -1 && i < tmp; i = s.indexOf(' ', i + 1))
            last = last.$colon$colon(BoxesRunTime.boxToInteger(i));

        List res = Nil$.MODULE$;
_L4:
        Nil$.MODULE$;
        if(Nil$.MODULE$ != null)
            break MISSING_BLOCK_LABEL_169;
        JVM INSTR pop ;
        if(last != null)
            break MISSING_BLOCK_LABEL_186;
        break MISSING_BLOCK_LABEL_177;
        last;
        equals();
        JVM INSTR ifeq 186;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_177;
_L2:
        break MISSING_BLOCK_LABEL_186;
        throw new BrokenException();
        try
        {
            Box b = new Box(ind, s.substring(0, BoxesRunTime.unboxToInt(last.head())));
            cur_$eq(ind);
            Break. 1 = Break();
            cut(s.substring(BoxesRunTime.unboxToInt(last.head()), s.length()), ind).$colon$colon(1).$colon$colon(b);
            List res = null;
            last = (List)last.tail();
        }
        catch(BrokenException _ex)
        {
            last = (List)last.tail();
        }
        if(true) goto _L4; else goto _L3
_L3:
    }

    public void makeBox(int ind, String s)
    {
        if(cur() + s.length() > width)
        {
            items_$eq(items().$colon$colon(new Box(ind, s)));
            cur_$eq(cur() + s.length());
        } else
        {
            try
            {
                List list = cut(s, ind);
                for(List these1 = list; !these1.isEmpty(); these1 = (List)these1.tail())
                {
                    Object obj = these1.head();
                    Item item = (Item)obj;
                    items_$eq(items().$colon$colon(item));
                }

            }
            catch(BrokenException _ex)
            {
                makePara(ind, s);
            }
        }
    }

    public void makePara(int ind, String s)
    {
        Break. 1;
        Para para;
        Break. 2;
        items_$eq(items().$colon$colon(2 = Break()).$colon$colon(para = new Para(s)).$colon$colon(1 = Break()));
        cur_$eq(ind);
    }

    public void makeBreak()
    {
        Break. 1;
        items_$eq(items().$colon$colon(1 = Break()));
        cur_$eq(0);
    }

    public String leafTag(Node n)
    {
        return Utility$.MODULE$.sbToString(new Serializable(n) {

            public final void apply(StringBuilder sb)
            {
                $outer.scala$xml$PrettyPrinter$$mkLeaf$1(sb, n$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final Node n$1;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public Tuple2 startTag(Node n, NamespaceBinding pscope)
    {
        IntRef i = new IntRef(0);
        return new Tuple2(Utility$.MODULE$.sbToString(new Serializable(n, pscope, i) {

            public final void apply(StringBuilder sb)
            {
                $outer.scala$xml$PrettyPrinter$$mkStart$1(sb, n$2, pscope$1, i$1);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final Node n$2;
            private final NamespaceBinding pscope$1;
            private final IntRef i$1;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.n$2 = n$2;
                    this.pscope$1 = pscope$1;
                    this.i$1 = i$1;
                    super();
                    return;
                }
            }
        }
), BoxesRunTime.boxToInteger(i.elem));
    }

    public String endTag(Node n)
    {
        return Utility$.MODULE$.sbToString(new Serializable(n) {

            public final void apply(StringBuilder sb)
            {
                $outer.scala$xml$PrettyPrinter$$mkEnd$1(sb, n$3);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final Node n$3;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.n$3 = n$3;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean childrenAreLeaves(Node n)
    {
        return n.child().forall(new Serializable() {

            public final boolean apply(Node l)
            {
                return $outer.scala$xml$PrettyPrinter$$isLeaf$1(l);
            }

            public final volatile Object apply(Object v1)
            {
                return BoxesRunTime.boxToBoolean(apply((Node)v1));
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    super();
                    return;
                }
            }
        }
);
    }

    public boolean fits(String test)
    {
        return test.length() < width - cur();
    }

    private boolean doPreserve(Node node)
    {
        MetaData metadata;
        String s;
        NamespaceBinding namespacebinding;
        String s1;
        s1 = XML$.MODULE$.space();
        s = XML$.MODULE$.namespace();
        metadata = node.attributes();
        namespacebinding = node.scope();
        Option option;
        if(!(option = Option$.MODULE$.apply(metadata.apply(s, namespacebinding, s1))).isEmpty()) goto _L2; else goto _L1
_L1:
        None$.MODULE$;
          goto _L3
_L2:
        JVM INSTR new #311 <Class Some>;
        JVM INSTR dup ;
        String s2;
        String s3 = ((Seq)option.get()).toString();
        s3;
        s3;
        s2 = XML$.MODULE$.preserve();
        JVM INSTR ifnonnull 94;
           goto _L4 _L5
_L4:
        JVM INSTR pop ;
        if(s2 == null) goto _L7; else goto _L6
_L5:
        s2;
        equals();
        JVM INSTR ifeq 106;
           goto _L7 _L6
_L7:
        true;
          goto _L8
_L6:
        false;
_L8:
        BoxesRunTime.boxToBoolean();
        Some();
_L3:
        JVM INSTR dup ;
        Object obj;
        obj;
        isEmpty();
        JVM INSTR ifeq 129;
           goto _L9 _L10
_L9:
        BoxesRunTime.boxToBoolean(false);
          goto _L11
_L10:
        ((Option) (obj)).get();
_L11:
        BoxesRunTime.unboxToBoolean();
        return;
    }

    public void traverse(Node node, NamespaceBinding pscope, int ind)
    {
        String s;
        Option option = Text$.MODULE$.unapply(node);
        if(option.isEmpty())
            break MISSING_BLOCK_LABEL_51;
        s = ((String)option.get()).trim();
        s;
        if(s != null)
            break MISSING_BLOCK_LABEL_42;
        JVM INSTR pop ;
        if("" == null)
            break MISSING_BLOCK_LABEL_494;
        break MISSING_BLOCK_LABEL_51;
        "";
        equals();
        JVM INSTR ifne 494;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_51;
_L2:
        break MISSING_BLOCK_LABEL_494;
        Tuple2 tuple2_1;
        boolean flag;
        if(node instanceof Atom)
            flag = true;
        else
        if(node instanceof Comment)
            flag = true;
        else
        if(node instanceof EntityRef)
            flag = true;
        else
        if(node instanceof ProcInstr)
            flag = true;
        else
            flag = false;
        if(flag)
            makeBox(ind, node.toString().trim());
        else
        if(node instanceof Group)
        {
            Group group = (Group)node;
            traverse(group.nodes().iterator(), pscope, ind);
        } else
        {
            StringBuilder sb = new StringBuilder();
            Utility$.MODULE$.serialize(node, pscope, sb, false, Utility$.MODULE$.serialize$default$5(), Utility$.MODULE$.serialize$default$6(), Utility$.MODULE$.serialize$default$7());
            String test = doPreserve(node) ? sb.toString() : (String)((Atom)TextBuffer$.MODULE$.fromString(sb.toString()).toText().apply(0)).data();
            if(childrenAreLeaves(node) && fits(test))
            {
                makeBox(ind, test);
            } else
            {
                tuple2_1 = startTag(node, pscope);
                if(tuple2_1 == null)
                    break MISSING_BLOCK_LABEL_495;
                Tuple2 tuple2 = new Tuple2(tuple2_1._1(), BoxesRunTime.boxToInteger(tuple2_1._2$mcI$sp()));
                String stg = (String)tuple2._1();
                int len2 = tuple2._2$mcI$sp();
                String etg = endTag(node);
                if(stg.length() < width - cur())
                {
                    makeBox(ind, stg);
                    makeBreak();
                    traverse(node.child().iterator(), node.scope(), ind + step);
                    makeBox(ind, etg);
                } else
                if(len2 < width - cur())
                {
                    makeBox(ind, stg.substring(0, len2));
                    makeBreak();
                    makeBox(ind, stg.substring(len2, stg.length()));
                    makeBreak();
                    traverse(node.child().iterator(), node.scope(), ind + step);
                    makeBox(cur(), etg);
                    makeBreak();
                } else
                {
                    makeBox(ind, test);
                    makeBreak();
                }
            }
        }
        return;
        throw new MatchError(tuple2_1);
    }

    public void traverse(Iterator it, NamespaceBinding scope, int ind)
    {
        it.foreach(new Serializable(scope, ind) {

            public final void apply(Node c)
            {
                $outer.traverse(c, scope$1, ind$1);
                $outer.makeBreak();
            }

            public final volatile Object apply(Object v1)
            {
                apply((Node)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final NamespaceBinding scope$1;
            private final int ind$1;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.scope$1 = scope$1;
                    this.ind$1 = ind$1;
                    super();
                    return;
                }
            }
        }
);
    }

    public void format(Node n, StringBuilder sb)
    {
        format(n, null, sb);
    }

    public void format(Node n, NamespaceBinding pscope, StringBuilder sb)
    {
        IntRef cur;
        BooleanRef lastwasbreak;
        List these1;
        lastwasbreak = new BooleanRef(false);
        reset();
        traverse(n, pscope, 0);
        cur = new IntRef(0);
        these1 = items().reverse();
_L4:
        Item item;
        Break. 1;
        if(these1.isEmpty())
            return;
        item = (Item)these1.head();
        1 = Break();
        1;
        if(1 != null)
            break MISSING_BLOCK_LABEL_80;
        JVM INSTR pop ;
        if(item != null)
            break MISSING_BLOCK_LABEL_124;
        break MISSING_BLOCK_LABEL_88;
        item;
        equals();
        JVM INSTR ifeq 124;
           goto _L1 _L2
_L1:
        break MISSING_BLOCK_LABEL_88;
_L2:
        break MISSING_BLOCK_LABEL_124;
        lastwasbreak.elem ? BoxedUnit.UNIT : sb.append('\n');
        lastwasbreak.elem = true;
        cur.elem = 0;
        break MISSING_BLOCK_LABEL_224;
        if(item instanceof Box)
        {
            Box x21 = (Box)item;
            lastwasbreak.elem = false;
            for(; cur.elem < x21.col(); cur.elem = cur.elem + 1)
                sb.append(' ');

            sb.append(x21.s());
        } else
        {
            if(!(item instanceof Para))
                break; /* Loop/switch isn't completed */
            Para x31 = (Para)item;
            lastwasbreak.elem = false;
            sb.append(x31.s());
        }
        these1 = (List)these1.tail();
        if(true) goto _L4; else goto _L3
_L3:
        throw new MatchError(item);
    }

    public String format(Node n, NamespaceBinding pscope)
    {
        return Utility$.MODULE$.sbToString(new Serializable(n, pscope) {

            public final void apply(StringBuilder x$11)
            {
                $outer.format(n$4, pscope$2, x$11);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final Node n$4;
            private final NamespaceBinding pscope$2;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.n$4 = n$4;
                    this.pscope$2 = pscope$2;
                    super();
                    return;
                }
            }
        }
);
    }

    public NamespaceBinding format$default$2()
    {
        return null;
    }

    public String formatNodes(Seq nodes, NamespaceBinding pscope)
    {
        return Utility$.MODULE$.sbToString(new Serializable(nodes, pscope) {

            public final void apply(StringBuilder x$12)
            {
                $outer.formatNodes(nodes$1, pscope$3, x$12);
            }

            public final volatile Object apply(Object v1)
            {
                apply((StringBuilder)v1);
                return BoxedUnit.UNIT;
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final Seq nodes$1;
            private final NamespaceBinding pscope$3;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.nodes$1 = nodes$1;
                    this.pscope$3 = pscope$3;
                    super();
                    return;
                }
            }
        }
);
    }

    public void formatNodes(Seq nodes, NamespaceBinding pscope, StringBuilder sb)
    {
        nodes.foreach(new Serializable(pscope, sb) {

            public final StringBuilder apply(Node n)
            {
                return sb$2.append($outer.format(n, pscope$4));
            }

            public final volatile Object apply(Object v1)
            {
                return apply((Node)v1);
            }

            public static final long serialVersionUID = 0L;
            private final PrettyPrinter $outer;
            private final NamespaceBinding pscope$4;
            private final StringBuilder sb$2;

            public 
            {
                if(PrettyPrinter.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = PrettyPrinter.this;
                    this.pscope$4 = pscope$4;
                    this.sb$2 = sb$2;
                    super();
                    return;
                }
            }
        }
);
    }

    public NamespaceBinding formatNodes$default$2()
    {
        return null;
    }

    public final void scala$xml$PrettyPrinter$$mkLeaf$1(StringBuilder sb, Node n$1)
    {
        sb.append('<');
        n$1.nameToString(sb);
        n$1.attributes().buildString(sb);
        sb.append("/>");
    }

    public final void scala$xml$PrettyPrinter$$mkStart$1(StringBuilder sb, Node n$2, NamespaceBinding pscope$1, IntRef i$1)
    {
        sb.append('<');
        n$2.nameToString(sb);
        i$1.elem = sb.length() + 1;
        n$2.attributes().buildString(sb);
        n$2.scope().buildString(sb, pscope$1);
        sb.append('>');
    }

    public final void scala$xml$PrettyPrinter$$mkEnd$1(StringBuilder sb, Node n$3)
    {
        sb.append("</");
        n$3.nameToString(sb);
        sb.append('>');
    }

    public final boolean scala$xml$PrettyPrinter$$isLeaf$1(Node l)
    {
        boolean flag;
        if(l instanceof Atom)
            flag = true;
        else
        if(l instanceof Comment)
            flag = true;
        else
        if(l instanceof EntityRef)
            flag = true;
        else
        if(l instanceof ProcInstr)
            flag = true;
        else
            flag = false;
        boolean flag1;
        if(flag)
            flag1 = true;
        else
            flag1 = false;
        return flag1;
    }

    public PrettyPrinter(int width, int step)
    {
        this.width = width;
        this.step = step;
        super();
        items = Nil$.MODULE$;
        cur = 0;
    }

    private final int width;
    private final int step;
    private List items;
    private int cur;
    private volatile Break. Break$module;
    private volatile Box. Box$module;
    private volatile Para. Para$module;
}
