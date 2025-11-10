// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Scanners.scala

package scala.util.parsing.combinator.lexical;

import scala.MatchError;
import scala.Tuple3;
import scala.util.parsing.combinator.Parsers;
import scala.util.parsing.input.*;

public interface Scanners
    extends Parsers
{
    public class Scanner extends Reader
    {

        private Object tok()
        {
            return tok;
        }

        private Reader rest1()
        {
            return rest1;
        }

        private Reader rest2()
        {
            return rest2;
        }

        private Reader skip(Reader in)
        {
            return in.atEnd() ? in : in.rest();
        }

        public CharSequence source()
        {
            return in.source();
        }

        public int offset()
        {
            return in.offset();
        }

        public Object first()
        {
            return tok();
        }

        public Scanner rest()
        {
            return scala$util$parsing$combinator$lexical$Scanners$Scanner$$$outer(). new Scanner(rest2());
        }

        public Position pos()
        {
            return rest1().pos();
        }

        public boolean atEnd()
        {
            if(in.atEnd()) goto _L2; else goto _L1
_L1:
            boolean flag;
            scala.util.parsing.combinator.Parsers.ParseResult parseresult = scala$util$parsing$combinator$lexical$Scanners$Scanner$$$outer().whitespace().apply(in);
            if(parseresult instanceof scala.util.parsing.combinator.Parsers.Success)
            {
                scala.util.parsing.combinator.Parsers.Success success = (scala.util.parsing.combinator.Parsers.Success)parseresult;
                flag = success.next().atEnd();
            } else
            {
                flag = false;
            }
            if(!flag) goto _L3; else goto _L2
_L2:
            true;
              goto _L4
_L3:
            false;
_L4:
            return;
        }

        public Scanners scala$util$parsing$combinator$lexical$Scanners$Scanner$$$outer()
        {
            return $outer;
        }

        public volatile Reader rest()
        {
            return rest();
        }

        private final Reader in;
        private final Tuple3 x$1;
        private final Object tok;
        private final Reader rest1;
        private final Reader rest2;
        public final Scanners $outer;

        public Scanner(Reader in)
        {
            scala.util.parsing.combinator.Parsers.ParseResult parseresult1;
label0:
            {
                Tuple3 tuple3_1;
label1:
                {
                    this.in = in;
                    if(Scanners.this == null)
                        throw new NullPointerException();
                    this.$outer = Scanners.this;
                    super();
label2:
                    {
label3:
                        {
                            scala.util.parsing.combinator.Parsers.ParseResult parseresult;
label4:
                            {
                                parseresult1 = whitespace().apply(in);
                                if(!(parseresult1 instanceof scala.util.parsing.combinator.Parsers.Success))
                                    break label3;
                                scala.util.parsing.combinator.Parsers.Success success = (scala.util.parsing.combinator.Parsers.Success)parseresult1;
                                parseresult = token().apply(success.next());
                                Tuple3 tuple3;
                                if(parseresult instanceof scala.util.parsing.combinator.Parsers.Success)
                                {
                                    scala.util.parsing.combinator.Parsers.Success success1 = (scala.util.parsing.combinator.Parsers.Success)parseresult;
                                    tuple3 = new Tuple3(success1.result(), success.next(), success1.next());
                                } else
                                {
                                    if(!(parseresult instanceof scala.util.parsing.combinator.Parsers.NoSuccess))
                                        break label4;
                                    scala.util.parsing.combinator.Parsers.NoSuccess nosuccess = (scala.util.parsing.combinator.Parsers.NoSuccess)parseresult;
                                    tuple3 = new Tuple3(errorToken(nosuccess.msg()), nosuccess.next(), skip(nosuccess.next()));
                                }
                                tuple3_1 = tuple3;
                                break label2;
                            }
                            throw new MatchError(parseresult);
                        }
                        if(!(parseresult1 instanceof scala.util.parsing.combinator.Parsers.NoSuccess))
                            break label0;
                        scala.util.parsing.combinator.Parsers.NoSuccess nosuccess1 = (scala.util.parsing.combinator.Parsers.NoSuccess)parseresult1;
                        tuple3_1 = new Tuple3(errorToken(nosuccess1.msg()), nosuccess1.next(), skip(nosuccess1.next()));
                    }
                    if(tuple3_1 == null)
                        break label1;
                    x$1 = new Tuple3(tuple3_1._1(), tuple3_1._2(), tuple3_1._3());
                    tok = x$1._1();
                    rest1 = (Reader)x$1._2();
                    rest2 = (Reader)x$1._3();
                    return;
                }
                throw new MatchError(tuple3_1);
            }
            throw new MatchError(parseresult1);
        }

        public Scanner(String in)
        {
            this(((Reader) (new CharArrayReader(in.toCharArray()))));
        }
    }


    public abstract Object errorToken(String s);

    public abstract scala.util.parsing.combinator.Parsers.Parser token();

    public abstract scala.util.parsing.combinator.Parsers.Parser whitespace();
}
