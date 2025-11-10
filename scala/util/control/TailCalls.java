// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TailCalls.scala

package scala.util.control;

import scala.*;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.util.control:
//            TailCalls$

public final class TailCalls
{
    public static class Call extends TailRec
        implements Product, Serializable
    {

        public Function0 rest()
        {
            return rest;
        }

        public Call copy(Function0 rest)
        {
            return new Call(rest);
        }

        public Function0 copy$default$1()
        {
            return rest();
        }

        public String productPrefix()
        {
            return "Call";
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
                return rest();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Call;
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
            if(x$1 instanceof Call)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Function0 function0;
            Call call;
            Function0 function0_1;
            call = (Call)x$1;
            function0_1 = rest();
            function0_1;
            function0_1;
            function0 = call.rest();
            JVM INSTR ifnonnull 51;
               goto _L5 _L6
_L5:
            JVM INSTR pop ;
            if(function0 == null) goto _L8; else goto _L7
_L6:
            function0;
            equals();
            JVM INSTR ifeq 71;
               goto _L8 _L7
_L8:
            if(!call.canEqual(this)) goto _L7; else goto _L9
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

        private final Function0 rest;

        public Call(Function0 rest)
        {
            this.rest = rest;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class Call.
        implements Serializable
    {

        public final String toString()
        {
            return "Call";
        }

        public Call apply(Function0 rest)
        {
            return new Call(rest);
        }

        public Option unapply(Call x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.rest()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final Call. MODULE$ = this;

        static 
        {
            new Call.();
        }

        public Call.()
        {
        }
    }

    public static class Done extends TailRec
        implements Product, Serializable
    {

        public Object result()
        {
            return result;
        }

        public Done copy(Object result)
        {
            return new Done(result);
        }

        public Object copy$default$1()
        {
            return result();
        }

        public String productPrefix()
        {
            return "Done";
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
                return result();
            }
        }

        public Iterator productIterator()
        {
            return ScalaRunTime$.MODULE$.typedProductIterator(this);
        }

        public boolean canEqual(Object x$1)
        {
            return x$1 instanceof Done;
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
            if(x$1 instanceof Done)
                flag = true;
            else
                flag = false;
            if(!flag) goto _L4; else goto _L3
_L3:
            Object obj;
            Object obj1;
            Done done1;
            Object obj2;
            done1 = (Done)x$1;
            obj2 = result();
            obj1 = done1.result();
            obj = obj2;
            if((obj2 != obj1 ? obj != null ? (obj instanceof Number) ? !BoxesRunTime.equalsNumObject((Number)obj, obj1) : (obj instanceof Character) ? !BoxesRunTime.equalsCharObject((Character)obj, obj1) : !obj.equals(obj1) : true : false) || !done1.canEqual(this)) goto _L4; else goto _L2
_L2:
            true;
              goto _L5
_L4:
            false;
_L5:
            return;
        }

        private final Object result;

        public Done(Object result)
        {
            this.result = result;
            super();
            scala.Product.class.$init$(this);
        }
    }

    public static class Done.
        implements Serializable
    {

        public final String toString()
        {
            return "Done";
        }

        public Done apply(Object result)
        {
            return new Done(result);
        }

        public Option unapply(Done x$0)
        {
            return ((Option) (x$0 != null ? new Some(x$0.result()) : None$.MODULE$));
        }

        private Object readResolve()
        {
            return MODULE$;
        }

        public static final Done. MODULE$ = this;

        static 
        {
            new Done.();
        }

        public Done.()
        {
        }
    }

    public static abstract class TailRec
    {

        public Object result()
        {
            return loop$1(this);
        }

        private final Object loop$1(TailRec body)
        {
            Call call;
            for(; body instanceof Call; body = (TailRec)call.rest().apply())
                call = (Call)body;

            if(body instanceof Done)
            {
                Done done1 = (Done)body;
                return done1.result();
            } else
            {
                throw new MatchError(body);
            }
        }

        public TailRec()
        {
        }
    }


    public static TailRec done(Object obj)
    {
        return TailCalls$.MODULE$.done(obj);
    }

    public static TailRec tailcall(Function0 function0)
    {
        return TailCalls$.MODULE$.tailcall(function0);
    }
}
