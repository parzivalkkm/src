// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Optional.java

package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

// Referenced classes of package com.google.common.base:
//            Present, Absent, Preconditions, Supplier, 
//            Function, AbstractIterator

public abstract class Optional
    implements Serializable
{

    public static Optional absent()
    {
        return Absent.withType();
    }

    public static Optional of(Object reference)
    {
        return new Present(Preconditions.checkNotNull(reference));
    }

    public static Optional fromNullable(Object nullableReference)
    {
        return ((Optional) (nullableReference != null ? new Present(nullableReference) : absent()));
    }

    Optional()
    {
    }

    public abstract boolean isPresent();

    public abstract Object get();

    public abstract Object or(Object obj);

    public abstract Optional or(Optional optional);

    public abstract Object or(Supplier supplier);

    public abstract Object orNull();

    public abstract Set asSet();

    public abstract Optional transform(Function function);

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();

    public static Iterable presentInstances(Iterable optionals)
    {
        Preconditions.checkNotNull(optionals);
        return new Iterable(optionals) {

            public Iterator iterator()
            {
                return new AbstractIterator() {

                    protected Object computeNext()
                    {
                        while(iterator.hasNext()) 
                        {
                            Optional optional = (Optional)iterator.next();
                            if(optional.isPresent())
                                return optional.get();
                        }
                        return endOfData();
                    }

                    private final Iterator iterator;
                    final _cls1 this$0;

                    
                    {
                        this.this$0 = _cls1.this;
                        super();
                        iterator = (Iterator)Preconditions.checkNotNull(optionals.iterator());
                    }
                }
;
            }

            final Iterable val$optionals;

            
            {
                optionals = iterable;
                super();
            }
        }
;
    }

    private static final long serialVersionUID = 0L;
}
