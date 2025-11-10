// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkupParserCommon.scala

package scala.xml.parsing;

import scala.*;
import scala.collection.*;
import scala.runtime.*;

// Referenced classes of package scala.xml.parsing:
//            TokenTests

public interface MarkupParserCommon
    extends TokenTests
{

    public abstract Nothing$ unreachable();

    public abstract Object mkAttributes(String s, Object obj);

    public abstract Object mkProcInstr(Object obj, String s, String s1);

    public abstract Tuple2 xTag(Object obj);

    public abstract Object xProcInstr();

    public abstract String xAttributeValue(char c);

    public abstract String xAttributeValue();

    public abstract void xEndTag(String s);

    public abstract String xName();

    public abstract String xCharRef(Function0 function0, Function0 function0_1);

    public abstract String xCharRef(Iterator iterator);

    public abstract String xCharRef();

    public abstract BufferedIterator lookahead();

    public abstract char ch();

    public abstract void nextch();

    public abstract char ch_returning_nextch();

    public abstract boolean eof();

    public abstract Object tmppos();

    public abstract void tmppos_$eq(Object obj);

    public abstract void xHandleError(char c, String s);

    public abstract void reportSyntaxError(String s);

    public abstract void reportSyntaxError(int i, String s);

    public abstract Nothing$ truncatedError(String s);

    public abstract Nothing$ errorNoEnd(String s);

    public abstract Object errorAndResult(String s, Object obj);

    public abstract void xToken(char c);

    public abstract void xToken(Seq seq);

    public abstract void xEQ();

    public abstract void xSpaceOpt();

    public abstract void xSpace();

    public abstract Object returning(Object obj, Function1 function1);

    public abstract Object saving(Object obj, Function1 function1, Function0 function0);

    public abstract Object xTakeUntil(Function2 function2, Function0 function0, String s);

    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$peek$1

/* anonymous class */
    public class .anonfun.peek._cls1 extends scala.runtime.AbstractFunction1.mcVI.sp
        implements Serializable
    {

        public final void apply(int x$3)
        {
            $outer.nextch();
        }

        public void apply$mcVI$sp(int x$3)
        {
            $outer.nextch();
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToInt(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xToken$1

/* anonymous class */
    public class .anonfun.xToken._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(char that)
        {
            $outer.xToken(that);
        }

        public final volatile Object apply(Object v1)
        {
            apply(BoxesRunTime.unboxToChar(v1));
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$5

/* anonymous class */
    public class .anonfun.xCharRef._cls5 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(String str)
        {
            $outer.reportSyntaxError(str);
        }

        public final volatile Object apply(Object v1)
        {
            apply((String)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$6

/* anonymous class */
    public class .anonfun.xCharRef._cls6 extends AbstractFunction1
        implements Serializable
    {

        public final Nothing$ apply(String msg)
        {
            return $outer.truncatedError(msg);
        }

        public final volatile Object apply(Object v1)
        {
            throw apply((String)v1);
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$1

/* anonymous class */
    public class .anonfun.xCharRef._cls1 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

        public final char apply()
        {
            return c$1.elem;
        }

        public char apply$mcC$sp()
        {
            return c$1.elem;
        }

        public final volatile Object apply()
        {
            return BoxesRunTime.boxToCharacter(apply());
        }

        public static final long serialVersionUID = 0L;
        public final CharRef c$1;

            public 
            {
                this.c$1 = c$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$2

/* anonymous class */
    public class .anonfun.xCharRef._cls2 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            c$1.elem = BoxesRunTime.unboxToChar(it$1.next());
        }

        public void apply$mcV$sp()
        {
            c$1.elem = BoxesRunTime.unboxToChar(it$1.next());
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final CharRef c$1;
        public final Iterator it$1;

            public 
            {
                this.c$1 = c$1;
                this.it$1 = it$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$7

/* anonymous class */
    public class .anonfun.xCharRef._cls7 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(String str)
        {
            $outer.reportSyntaxError(str);
        }

        public final volatile Object apply(Object v1)
        {
            apply((String)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$8

/* anonymous class */
    public class .anonfun.xCharRef._cls8 extends AbstractFunction1
        implements Serializable
    {

        public final Nothing$ apply(String msg)
        {
            return $outer.truncatedError(msg);
        }

        public final volatile Object apply(Object v1)
        {
            throw apply((String)v1);
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$3

/* anonymous class */
    public class .anonfun.xCharRef._cls3 extends scala.runtime.AbstractFunction0.mcC.sp
        implements Serializable
    {

        public final char apply()
        {
            return $outer.ch();
        }

        public char apply$mcC$sp()
        {
            return $outer.ch();
        }

        public final volatile Object apply()
        {
            return BoxesRunTime.boxToCharacter(apply());
        }

        public static final long serialVersionUID = 0L;
        public final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xCharRef$4

/* anonymous class */
    public class .anonfun.xCharRef._cls4 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.nextch();
        }

        public void apply$mcV$sp()
        {
            $outer.nextch();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xProcInstr$1

/* anonymous class */
    public class .anonfun.xProcInstr._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final Object apply(Object x$1, String x$2)
        {
            return $outer.mkProcInstr(x$1, n$1, x$2);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply(v1, (String)v2);
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;
        private final String n$1;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    this.n$1 = n$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/MarkupParserCommon$$anonfun$xProcInstr$2

/* anonymous class */
    public class .anonfun.xProcInstr._cls2 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return $outer.tmppos();
        }

        public static final long serialVersionUID = 0L;
        private final MarkupParserCommon $outer;

            public 
            {
                if(MarkupParserCommon.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = MarkupParserCommon.this;
                    super();
                    return;
                }
            }
    }

}
