// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FactoryAdapter.scala

package scala.xml.parsing;

import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.runtime.BoxedUnit;
import scala.runtime.BoxesRunTime;

public interface ConsoleErrorHandler
{

    public abstract void warning(SAXParseException saxparseexception);

    public abstract void error(SAXParseException saxparseexception);

    public abstract void fatalError(SAXParseException saxparseexception);

    public abstract void printError(String s, SAXParseException saxparseexception);

    // Unreferenced inner class scala/xml/parsing/ConsoleErrorHandler$$anonfun$printError$1

/* anonymous class */
    public class .anonfun.printError._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            apply$mcV$sp();
        }

        public void apply$mcV$sp()
        {
            Predef$ predef$ = Predef$.MODULE$;
            String s = (new StringOps("[%s]:%d:%d: %s")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                errtype$1, BoxesRunTime.boxToInteger(ex$1.getLineNumber()), BoxesRunTime.boxToInteger(ex$1.getColumnNumber()), ex$1.getMessage()
            }))));
            Console$.MODULE$.println(s);
            Console$.MODULE$.flush();
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final String errtype$1;
        private final SAXParseException ex$1;

            public 
            {
                this.errtype$1 = errtype$1;
                this.ex$1 = ex$1;
                super();
            }
    }

}
