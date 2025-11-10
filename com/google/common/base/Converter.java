// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Converter.java

package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

// Referenced classes of package com.google.common.base:
//            Function, Preconditions

public abstract class Converter
    implements Function
{
    private static final class IdentityConverter extends Converter
        implements Serializable
    {

        protected Object doForward(Object t)
        {
            return t;
        }

        protected Object doBackward(Object t)
        {
            return t;
        }

        public IdentityConverter reverse()
        {
            return this;
        }

        Converter doAndThen(Converter otherConverter)
        {
            return (Converter)Preconditions.checkNotNull(otherConverter, "otherConverter");
        }

        public String toString()
        {
            return "Converter.identity()";
        }

        private Object readResolve()
        {
            return INSTANCE;
        }

        public volatile Converter reverse()
        {
            return reverse();
        }

        static final IdentityConverter INSTANCE = new IdentityConverter();
        private static final long serialVersionUID = 0L;


        private IdentityConverter()
        {
        }
    }

    private static final class FunctionBasedConverter extends Converter
        implements Serializable
    {

        protected Object doForward(Object a)
        {
            return forwardFunction.apply(a);
        }

        protected Object doBackward(Object b)
        {
            return backwardFunction.apply(b);
        }

        public boolean equals(Object object)
        {
            if(object instanceof FunctionBasedConverter)
            {
                FunctionBasedConverter that = (FunctionBasedConverter)object;
                return forwardFunction.equals(that.forwardFunction) && backwardFunction.equals(that.backwardFunction);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return forwardFunction.hashCode() * 31 + backwardFunction.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Converter.from(").append(forwardFunction).append(", ").append(backwardFunction).append(")").toString();
        }

        private final Function forwardFunction;
        private final Function backwardFunction;

        private FunctionBasedConverter(Function forwardFunction, Function backwardFunction)
        {
            this.forwardFunction = (Function)Preconditions.checkNotNull(forwardFunction);
            this.backwardFunction = (Function)Preconditions.checkNotNull(backwardFunction);
        }

    }

    private static final class ConverterComposition extends Converter
        implements Serializable
    {

        protected Object doForward(Object a)
        {
            throw new AssertionError();
        }

        protected Object doBackward(Object c)
        {
            throw new AssertionError();
        }

        Object correctedDoForward(Object a)
        {
            return second.correctedDoForward(first.correctedDoForward(a));
        }

        Object correctedDoBackward(Object c)
        {
            return first.correctedDoBackward(second.correctedDoBackward(c));
        }

        public boolean equals(Object object)
        {
            if(object instanceof ConverterComposition)
            {
                ConverterComposition that = (ConverterComposition)object;
                return first.equals(that.first) && second.equals(that.second);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return 31 * first.hashCode() + second.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(first).append(".andThen(").append(second).append(")").toString();
        }

        final Converter first;
        final Converter second;
        private static final long serialVersionUID = 0L;

        ConverterComposition(Converter first, Converter second)
        {
            this.first = first;
            this.second = second;
        }
    }

    private static final class ReverseConverter extends Converter
        implements Serializable
    {

        protected Object doForward(Object b)
        {
            throw new AssertionError();
        }

        protected Object doBackward(Object a)
        {
            throw new AssertionError();
        }

        Object correctedDoForward(Object b)
        {
            return original.correctedDoBackward(b);
        }

        Object correctedDoBackward(Object a)
        {
            return original.correctedDoForward(a);
        }

        public Converter reverse()
        {
            return original;
        }

        public boolean equals(Object object)
        {
            if(object instanceof ReverseConverter)
            {
                ReverseConverter that = (ReverseConverter)object;
                return original.equals(that.original);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return ~original.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(original).append(".reverse()").toString();
        }

        final Converter original;
        private static final long serialVersionUID = 0L;

        ReverseConverter(Converter original)
        {
            this.original = original;
        }
    }


    protected Converter()
    {
        this(true);
    }

    Converter(boolean handleNullAutomatically)
    {
        this.handleNullAutomatically = handleNullAutomatically;
    }

    protected abstract Object doForward(Object obj);

    protected abstract Object doBackward(Object obj);

    public final Object convert(Object a)
    {
        return correctedDoForward(a);
    }

    Object correctedDoForward(Object a)
    {
        if(handleNullAutomatically)
            return a != null ? Preconditions.checkNotNull(doForward(a)) : null;
        else
            return doForward(a);
    }

    Object correctedDoBackward(Object b)
    {
        if(handleNullAutomatically)
            return b != null ? Preconditions.checkNotNull(doBackward(b)) : null;
        else
            return doBackward(b);
    }

    public Iterable convertAll(final Iterable fromIterable)
    {
        Preconditions.checkNotNull(fromIterable, "fromIterable");
        return new Iterable() {

            public Iterator iterator()
            {
                return new Iterator() {

                    public boolean hasNext()
                    {
                        return fromIterator.hasNext();
                    }

                    public Object next()
                    {
                        return convert(fromIterator.next());
                    }

                    public void remove()
                    {
                        fromIterator.remove();
                    }

                    private final Iterator fromIterator;
                    final _cls1 this$1;

                    
                    {
                        this.this$1 = _cls1.this;
                        super();
                        fromIterator = fromIterable.iterator();
                    }
                }
;
            }

            final Iterable val$fromIterable;
            final Converter this$0;

            
            {
                this.this$0 = Converter.this;
                fromIterable = iterable;
                super();
            }
        }
;
    }

    public Converter reverse()
    {
        Converter result = reverse;
        return result != null ? result : (reverse = new ReverseConverter(this));
    }

    public final Converter andThen(Converter secondConverter)
    {
        return doAndThen(secondConverter);
    }

    Converter doAndThen(Converter secondConverter)
    {
        return new ConverterComposition(this, (Converter)Preconditions.checkNotNull(secondConverter));
    }

    /**
     * @deprecated Method apply is deprecated
     */

    public final Object apply(Object a)
    {
        return convert(a);
    }

    public boolean equals(Object object)
    {
        return super.equals(object);
    }

    public static Converter from(Function forwardFunction, Function backwardFunction)
    {
        return new FunctionBasedConverter(forwardFunction, backwardFunction);
    }

    public static Converter identity()
    {
        return IdentityConverter.INSTANCE;
    }

    private final boolean handleNullAutomatically;
    private transient Converter reverse;
}
