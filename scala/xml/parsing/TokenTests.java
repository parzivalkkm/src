// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TokenTests.scala

package scala.xml.parsing;

import scala.Predef$;
import scala.Serializable;
import scala.collection.Seq;
import scala.collection.SeqLike;
import scala.collection.immutable.StringOps;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;

public interface TokenTests
{

    public abstract boolean isSpace(char c);

    public abstract boolean isSpace(Seq seq);

    public abstract boolean isAlpha(char c);

    public abstract boolean isAlphaDigit(char c);

    public abstract boolean isNameChar(char c);

    public abstract boolean isNameStart(char c);

    public abstract boolean isName(String s);

    public abstract boolean isPubIDChar(char c);

    public abstract boolean isValidIANAEncoding(Seq seq);

    public abstract boolean checkSysID(String s);

    public abstract boolean checkPubID(String s);

    // Unreferenced inner class scala/xml/parsing/TokenTests$$anonfun$isName$1

/* anonymous class */
    public class .anonfun.isName._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char ch)
        {
            return $outer.isNameChar(ch);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/TokenTests$$anonfun$isSpace$1

/* anonymous class */
    public class .anonfun.isSpace._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char ch)
        {
            return $outer.isSpace(ch);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/TokenTests$$anonfun$checkSysID$1

/* anonymous class */
    public class .anonfun.checkSysID._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char c)
        {
            String s = s$1;
            Predef$ predef$ = Predef$.MODULE$;
            return !(new StringOps(s)).contains(BoxesRunTime.boxToCharacter(c));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final String s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
    }


    // Unreferenced inner class scala/xml/parsing/TokenTests$$anonfun$checkPubID$1

/* anonymous class */
    public class .anonfun.checkPubID._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char ch)
        {
            return $outer.isPubIDChar(ch);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/parsing/TokenTests$$anonfun$isValidIANAEncoding$1

/* anonymous class */
    public class .anonfun.isValidIANAEncoding._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char c)
        {
            return class.charOK._mth1($outer, c);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }

        private class class
        {

            public static final boolean isSpace(TokenTests $this, char ch)
            {
                ch;
                boolean flag;
                JVM INSTR lookupswitch 4: default 44
            //                           9: 48
            //                           10: 48
            //                           13: 48
            //                           32: 48;
                   goto _L1 _L2 _L2 _L2 _L2
_L1:
                flag = false;
                  goto _L3
_L2:
                flag = true;
_L3:
                return flag;
            }

            public static final boolean isSpace(TokenTests $this, Seq cs)
            {
                return cs.nonEmpty() && cs.forall($this. new Serializable()     public class .anonfun.isSpace._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char ch)
        {
            return $outer.isSpace(ch);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
    }
);
            }

            public static boolean isAlpha(TokenTests $this, char c)
            {
                return c >= 'A' && c <= 'Z' || c >= 'a' && c <= 'z';
            }

            public static boolean isAlphaDigit(TokenTests $this, char c)
            {
                return $this.isAlpha(c) || c >= '0' && c <= '9';
            }

            public static boolean isNameChar(TokenTests $this, char ch)
            {
                if($this.isNameStart(ch)) goto _L2; else goto _L1
_L1:
                byte byte0 = (byte)Character.getType(ch);
                byte0;
                JVM INSTR tableswitch 4 9: default 56
            //                           4 81
            //                           5 56
            //                           6 81
            //                           7 81
            //                           8 81
            //                           9 81;
                   goto _L3 _L4 _L3 _L4 _L4 _L4 _L4
_L3:
                Predef$ predef$ = Predef$.MODULE$;
                  goto _L5
_L4:
                if(true) goto _L2; else goto _L6
_L5:
                if(!(new StringOps(".-:")).contains(BoxesRunTime.boxToCharacter(ch))) goto _L6; else goto _L2
_L2:
                true;
                  goto _L7
_L6:
                false;
_L7:
                return;
            }

            public static boolean isNameStart(TokenTests $this, char ch)
            {
                byte byte0 = (byte)Character.getType(ch);
                byte0;
                boolean flag;
                JVM INSTR lookupswitch 5: default 56
            //                           1: 70
            //                           2: 70
            //                           3: 70
            //                           5: 70
            //                           10: 70;
                   goto _L1 _L2 _L2 _L2 _L2 _L2
_L1:
                flag = ch == '_';
                  goto _L3
_L2:
                flag = true;
_L3:
                return flag;
            }

            public static boolean isName(TokenTests $this, String s)
            {
                Predef$ predef$ = Predef$.MODULE$;
                if(!scala.collection.TraversableOnce.class.nonEmpty(new StringOps(s))) goto _L2; else goto _L1
_L1:
                Predef$ predef$1 = Predef$.MODULE$;
                if(!$this.isNameStart(BoxesRunTime.unboxToChar(scala.collection.IndexedSeqOptimized.class.head(new StringOps(s))))) goto _L2; else goto _L3
_L3:
                String s1;
                Predef$ predef$2 = Predef$.MODULE$;
                s1 = (String)scala.collection.IndexedSeqOptimized.class.tail(new StringOps(s));
                Predef$ predef$3 = Predef$.MODULE$;
                if(!scala.collection.IndexedSeqOptimized.class.forall(new StringOps(s1), $this. new Serializable()     public class .anonfun.isName._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char ch)
        {
            return $outer.isNameChar(ch);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
    }
)) goto _L2; else goto _L4
_L4:
                true;
                  goto _L5
_L2:
                false;
_L5:
                return;
            }

            public static boolean isPubIDChar(TokenTests $this, char ch)
            {
                if($this.isAlphaDigit(ch) || $this.isSpace(ch) && ch != '\t') goto _L2; else goto _L1
_L1:
                Predef$ predef$ = Predef$.MODULE$;
                if(!(new StringOps("-\\()+,./:=?;!*#@$_%")).contains(BoxesRunTime.boxToCharacter(ch))) goto _L3; else goto _L2
_L2:
                true;
                  goto _L4
_L3:
                false;
_L4:
                return;
            }

            public static boolean isValidIANAEncoding(TokenTests $this, Seq ianaEncoding)
            {
                return ianaEncoding.nonEmpty() && $this.isAlpha(BoxesRunTime.unboxToChar(ianaEncoding.head())) && ((IterableLike)ianaEncoding.tail()).forall($this. new Serializable()     public class .anonfun.isValidIANAEncoding._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char c)
        {
            return class.charOK._mth1($outer, c);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
);
            }

            public static boolean checkSysID(TokenTests $this, String s)
            {
                return List$.MODULE$.apply(Predef$.MODULE$.wrapCharArray(new char[] {
                    '"', '\''
                })).exists($this. new Serializable(s)     public class .anonfun.checkSysID._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char c)
        {
            String s = s$1;
            Predef$ predef$ = Predef$.MODULE$;
            return !(new StringOps(s)).contains(BoxesRunTime.boxToCharacter(c));
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final String s$1;

            public 
            {
                this.s$1 = s$1;
                super();
            }
    }
);
            }

            public static boolean checkPubID(TokenTests $this, String s)
            {
                Predef$ predef$ = Predef$.MODULE$;
                return scala.collection.IndexedSeqOptimized.class.forall(new StringOps(s), $this. new Serializable()     public class .anonfun.checkPubID._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final boolean apply(char ch)
        {
            return $outer.isPubIDChar(ch);
        }

        public final volatile Object apply(Object v1)
        {
            return BoxesRunTime.boxToBoolean(apply(BoxesRunTime.unboxToChar(v1)));
        }

        public static final long serialVersionUID = 0L;
        private final TokenTests $outer;

            public 
            {
                if(TokenTests.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = TokenTests.this;
                    super();
                    return;
                }
            }
    }
);
            }

            public static final boolean charOK$1(TokenTests $this, char c)
            {
                if($this.isAlphaDigit(c)) goto _L2; else goto _L1
_L1:
                Predef$ predef$ = Predef$.MODULE$;
                if(!(new StringOps("._-")).contains(BoxesRunTime.boxToCharacter(c))) goto _L3; else goto _L2
_L2:
                true;
                  goto _L4
_L3:
                false;
_L4:
                return;
            }

            public static void $init$(TokenTests tokentests)
            {
            }
        }

    }

}
