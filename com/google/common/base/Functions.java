// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Functions.java

package com.google.common.base;

import java.io.Serializable;
import java.util.Map;

// Referenced classes of package com.google.common.base:
//            Function, Predicate, Supplier, Preconditions, 
//            Objects

public final class Functions
{
    private static class SupplierFunction
        implements Function, Serializable
    {

        public Object apply(Object input)
        {
            return supplier.get();
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof SupplierFunction)
            {
                SupplierFunction that = (SupplierFunction)obj;
                return supplier.equals(that.supplier);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return supplier.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Functions.forSupplier(").append(supplier).append(")").toString();
        }

        private final Supplier supplier;
        private static final long serialVersionUID = 0L;

        private SupplierFunction(Supplier supplier)
        {
            this.supplier = (Supplier)Preconditions.checkNotNull(supplier);
        }

    }

    private static class ConstantFunction
        implements Function, Serializable
    {

        public Object apply(Object from)
        {
            return value;
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof ConstantFunction)
            {
                ConstantFunction that = (ConstantFunction)obj;
                return Objects.equal(value, that.value);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return value != null ? value.hashCode() : 0;
        }

        public String toString()
        {
            return (new StringBuilder()).append("Functions.constant(").append(value).append(")").toString();
        }

        private final Object value;
        private static final long serialVersionUID = 0L;

        public ConstantFunction(Object value)
        {
            this.value = value;
        }
    }

    private static class PredicateFunction
        implements Function, Serializable
    {

        public Boolean apply(Object t)
        {
            return Boolean.valueOf(predicate.apply(t));
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof PredicateFunction)
            {
                PredicateFunction that = (PredicateFunction)obj;
                return predicate.equals(that.predicate);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return predicate.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Functions.forPredicate(").append(predicate).append(")").toString();
        }

        public volatile Object apply(Object obj)
        {
            return apply(obj);
        }

        private final Predicate predicate;
        private static final long serialVersionUID = 0L;

        private PredicateFunction(Predicate predicate)
        {
            this.predicate = (Predicate)Preconditions.checkNotNull(predicate);
        }

    }

    private static class FunctionComposition
        implements Function, Serializable
    {

        public Object apply(Object a)
        {
            return g.apply(f.apply(a));
        }

        public boolean equals(Object obj)
        {
            if(obj instanceof FunctionComposition)
            {
                FunctionComposition that = (FunctionComposition)obj;
                return f.equals(that.f) && g.equals(that.g);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return f.hashCode() ^ g.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append(g).append("(").append(f).append(")").toString();
        }

        private final Function g;
        private final Function f;
        private static final long serialVersionUID = 0L;

        public FunctionComposition(Function g, Function f)
        {
            this.g = (Function)Preconditions.checkNotNull(g);
            this.f = (Function)Preconditions.checkNotNull(f);
        }
    }

    private static class ForMapWithDefault
        implements Function, Serializable
    {

        public Object apply(Object key)
        {
            Object result = map.get(key);
            return result == null && !map.containsKey(key) ? defaultValue : result;
        }

        public boolean equals(Object o)
        {
            if(o instanceof ForMapWithDefault)
            {
                ForMapWithDefault that = (ForMapWithDefault)o;
                return map.equals(that.map) && Objects.equal(defaultValue, that.defaultValue);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return Objects.hashCode(new Object[] {
                map, defaultValue
            });
        }

        public String toString()
        {
            return (new StringBuilder()).append("Functions.forMap(").append(map).append(", defaultValue=").append(defaultValue).append(")").toString();
        }

        final Map map;
        final Object defaultValue;
        private static final long serialVersionUID = 0L;

        ForMapWithDefault(Map map, Object defaultValue)
        {
            this.map = (Map)Preconditions.checkNotNull(map);
            this.defaultValue = defaultValue;
        }
    }

    private static class FunctionForMapNoDefault
        implements Function, Serializable
    {

        public Object apply(Object key)
        {
            Object result = map.get(key);
            Preconditions.checkArgument(result != null || map.containsKey(key), "Key '%s' not present in map", key);
            return result;
        }

        public boolean equals(Object o)
        {
            if(o instanceof FunctionForMapNoDefault)
            {
                FunctionForMapNoDefault that = (FunctionForMapNoDefault)o;
                return map.equals(that.map);
            } else
            {
                return false;
            }
        }

        public int hashCode()
        {
            return map.hashCode();
        }

        public String toString()
        {
            return (new StringBuilder()).append("Functions.forMap(").append(map).append(")").toString();
        }

        final Map map;
        private static final long serialVersionUID = 0L;

        FunctionForMapNoDefault(Map map)
        {
            this.map = (Map)Preconditions.checkNotNull(map);
        }
    }

    private static final class IdentityFunction extends Enum
        implements Function
    {

        public static IdentityFunction[] values()
        {
            return (IdentityFunction[])$VALUES.clone();
        }

        public static IdentityFunction valueOf(String name)
        {
            return (IdentityFunction)Enum.valueOf(com/google/common/base/Functions$IdentityFunction, name);
        }

        public Object apply(Object o)
        {
            return o;
        }

        public String toString()
        {
            return "Functions.identity()";
        }

        public static final IdentityFunction INSTANCE;
        private static final IdentityFunction $VALUES[];

        static 
        {
            INSTANCE = new IdentityFunction("INSTANCE", 0);
            $VALUES = (new IdentityFunction[] {
                INSTANCE
            });
        }

        private IdentityFunction(String s, int i)
        {
            super(s, i);
        }
    }

    private static final class ToStringFunction extends Enum
        implements Function
    {

        public static ToStringFunction[] values()
        {
            return (ToStringFunction[])$VALUES.clone();
        }

        public static ToStringFunction valueOf(String name)
        {
            return (ToStringFunction)Enum.valueOf(com/google/common/base/Functions$ToStringFunction, name);
        }

        public String apply(Object o)
        {
            Preconditions.checkNotNull(o);
            return o.toString();
        }

        public String toString()
        {
            return "Functions.toStringFunction()";
        }

        public volatile Object apply(Object obj)
        {
            return apply(obj);
        }

        public static final ToStringFunction INSTANCE;
        private static final ToStringFunction $VALUES[];

        static 
        {
            INSTANCE = new ToStringFunction("INSTANCE", 0);
            $VALUES = (new ToStringFunction[] {
                INSTANCE
            });
        }

        private ToStringFunction(String s, int i)
        {
            super(s, i);
        }
    }


    private Functions()
    {
    }

    public static Function toStringFunction()
    {
        return ToStringFunction.INSTANCE;
    }

    public static Function identity()
    {
        return IdentityFunction.INSTANCE;
    }

    public static Function forMap(Map map)
    {
        return new FunctionForMapNoDefault(map);
    }

    public static Function forMap(Map map, Object defaultValue)
    {
        return new ForMapWithDefault(map, defaultValue);
    }

    public static Function compose(Function g, Function f)
    {
        return new FunctionComposition(g, f);
    }

    public static Function forPredicate(Predicate predicate)
    {
        return new PredicateFunction(predicate);
    }

    public static Function constant(Object value)
    {
        return new ConstantFunction(value);
    }

    public static Function forSupplier(Supplier supplier)
    {
        return new SupplierFunction(supplier);
    }
}
