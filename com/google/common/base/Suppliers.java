// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Suppliers.java

package com.google.common.base;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;

// Referenced classes of package com.google.common.base:
//            Supplier, Function, Preconditions, Objects, 
//            Platform

public final class Suppliers
{
    private static final class SupplierFunctionImpl extends Enum
        implements SupplierFunction
    {

        public static SupplierFunctionImpl[] values()
        {
            return (SupplierFunctionImpl[])$VALUES.clone();
        }

        public static SupplierFunctionImpl valueOf(String name)
        {
            return (SupplierFunctionImpl)Enum.valueOf(com/google/common/base/Suppliers$SupplierFunctionImpl, name);
        }

        public Object apply(Supplier input)
        {
            return input.get();
        }

        public String toString()
        {
            return "Suppliers.supplierFunction()";
        }

        public volatile Object apply(Object obj)
        {
            return apply((Supplier)obj);
        }

        public static final SupplierFunctionImpl INSTANCE;
        private static final SupplierFunctionImpl $VALUES[];

        static 
        {
            INSTANCE = new SupplierFunctionImpl("INSTANCE", 0);
            $VALUES = (new SupplierFunctionImpl[] {
                INSTANCE
            });
        }

        private SupplierFunctionImpl(String s, int i)
        {
            super(s, i);
        }
    }

    private static interface SupplierFunction
        extends Function
    {
    }

    private static class ThreadSafeSupplier
        implements Supplier, Serializable
    {

        public Object get()
        {
            Supplier supplier = _flddelegate;
            JVM INSTR monitorenter ;
            return _flddelegate.get();
            Exception exception;
            exception;
            throw exception;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Suppliers.synchronizedSupplier(").append(_flddelegate).append(")").toString();
        }

        final Supplier _flddelegate;
        private static final long serialVersionUID = 0L;

        ThreadSafeSupplier(Supplier delegate)
        {
            _flddelegate = (Supplier)Preconditions.checkNotNull(delegate);
        }
    }

    private static class SupplierOfInstance
        implements Supplier, Serializable
    {

        public Object get()
        {
            return instance;
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof SupplierOfInstance)
            {
                SupplierOfInstance that = (SupplierOfInstance)obj;
                return Objects.equal(instance, that.instance);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                instance
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("Suppliers.ofInstance(").append(instance).append(")").toString();
        }

        final Object instance;
        private static final long serialVersionUID = 0L;

        SupplierOfInstance(Object instance)
        {
            this.instance = instance;
        }
    }

    static class ExpiringMemoizingSupplier
        implements Supplier, Serializable
    {

        public Object get()
        {
            long nanos;
            long now;
            nanos = expirationNanos;
            now = Platform.systemNanoTime();
            if(nanos != 0L && now - nanos < 0L)
                break MISSING_BLOCK_LABEL_96;
            ExpiringMemoizingSupplier expiringmemoizingsupplier = this;
            JVM INSTR monitorenter ;
            if(nanos == expirationNanos)
            {
                Object t = _flddelegate.get();
                value = t;
                nanos = now + durationNanos;
                expirationNanos = nanos != 0L ? nanos : 1L;
                return t;
            }
            expiringmemoizingsupplier;
            JVM INSTR monitorexit ;
            break MISSING_BLOCK_LABEL_96;
            Exception exception;
            exception;
            throw exception;
            return value;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Suppliers.memoizeWithExpiration(").append(_flddelegate).append(", ").append(durationNanos).append(", NANOS)").toString();
        }

        final Supplier _flddelegate;
        final long durationNanos;
        volatile transient Object value;
        volatile transient long expirationNanos;
        private static final long serialVersionUID = 0L;

        ExpiringMemoizingSupplier(Supplier delegate, long duration, TimeUnit unit)
        {
            _flddelegate = (Supplier)Preconditions.checkNotNull(delegate);
            durationNanos = unit.toNanos(duration);
            Preconditions.checkArgument(duration > 0L, "duration (%s %s) must be > 0", duration, unit);
        }
    }

    static class NonSerializableMemoizingSupplier
        implements Supplier
    {

        public Object get()
        {
            if(initialized)
                break MISSING_BLOCK_LABEL_57;
            NonSerializableMemoizingSupplier nonserializablememoizingsupplier = this;
            JVM INSTR monitorenter ;
            if(!initialized)
            {
                Object t = _flddelegate.get();
                value = t;
                initialized = true;
                _flddelegate = null;
                return t;
            }
            nonserializablememoizingsupplier;
            JVM INSTR monitorexit ;
            break MISSING_BLOCK_LABEL_57;
            Exception exception;
            exception;
            throw exception;
            return value;
        }

        public String toString()
        {
            Supplier delegate = _flddelegate;
            return (new StringBuilder()).append("Suppliers.memoize(").append(delegate != null ? ((Object) (delegate)) : ((Object) ((new StringBuilder()).append("<supplier that returned ").append(value).append(">").toString()))).append(")").toString();
        }

        volatile Supplier _flddelegate;
        volatile boolean initialized;
        Object value;

        NonSerializableMemoizingSupplier(Supplier delegate)
        {
            _flddelegate = (Supplier)Preconditions.checkNotNull(delegate);
        }
    }

    static class MemoizingSupplier
        implements Supplier, Serializable
    {

        public Object get()
        {
            if(initialized)
                break MISSING_BLOCK_LABEL_52;
            MemoizingSupplier memoizingsupplier = this;
            JVM INSTR monitorenter ;
            if(!initialized)
            {
                Object t = _flddelegate.get();
                value = t;
                initialized = true;
                return t;
            }
            memoizingsupplier;
            JVM INSTR monitorexit ;
            break MISSING_BLOCK_LABEL_52;
            Exception exception;
            exception;
            throw exception;
            return value;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Suppliers.memoize(").append(initialized ? ((Object) ((new StringBuilder()).append("<supplier that returned ").append(value).append(">").toString())) : ((Object) (_flddelegate))).append(")").toString();
        }

        final Supplier _flddelegate;
        volatile transient boolean initialized;
        transient Object value;
        private static final long serialVersionUID = 0L;

        MemoizingSupplier(Supplier delegate)
        {
            _flddelegate = (Supplier)Preconditions.checkNotNull(delegate);
        }
    }

    private static class SupplierComposition
        implements Supplier, Serializable
    {

        public Object get()
        {
            return function.apply(supplier.get());
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof SupplierComposition)
            {
                SupplierComposition that = (SupplierComposition)obj;
                return function.equals(that.function) && supplier.equals(that.supplier);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                function, supplier
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("Suppliers.compose(").append(function).append(", ").append(supplier).append(")").toString();
        }

        final Function function;
        final Supplier supplier;
        private static final long serialVersionUID = 0L;

        SupplierComposition(Function function, Supplier supplier)
        {
            this.function = (Function)Preconditions.checkNotNull(function);
            this.supplier = (Supplier)Preconditions.checkNotNull(supplier);
        }
    }


    private Suppliers()
    {
    }

    public static Supplier compose(Function function, Supplier supplier)
    {
        return new SupplierComposition(function, supplier);
    }

    public static Supplier memoize(Supplier delegate)
    {
        if((delegate instanceof NonSerializableMemoizingSupplier) || (delegate instanceof MemoizingSupplier))
            return delegate;
        else
            return ((Supplier) ((delegate instanceof Serializable) ? new MemoizingSupplier(delegate) : new NonSerializableMemoizingSupplier(delegate)));
    }

    public static Supplier memoizeWithExpiration(Supplier delegate, long duration, TimeUnit unit)
    {
        return new ExpiringMemoizingSupplier(delegate, duration, unit);
    }

    public static Supplier ofInstance(Object instance)
    {
        return new SupplierOfInstance(instance);
    }

    public static Supplier synchronizedSupplier(Supplier delegate)
    {
        return new ThreadSafeSupplier(delegate);
    }

    public static Function supplierFunction()
    {
        SupplierFunction sf = SupplierFunctionImpl.INSTANCE;
        return sf;
    }
}
