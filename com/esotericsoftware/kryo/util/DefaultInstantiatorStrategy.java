// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultInstantiatorStrategy.java

package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.reflectasm.ConstructorAccess;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.strategy.InstantiatorStrategy;

// Referenced classes of package com.esotericsoftware.kryo.util:
//            Util

public class DefaultInstantiatorStrategy
    implements InstantiatorStrategy
{

    public DefaultInstantiatorStrategy()
    {
    }

    public DefaultInstantiatorStrategy(InstantiatorStrategy fallbackStrategy)
    {
        this.fallbackStrategy = fallbackStrategy;
    }

    public void setFallbackInstantiatorStrategy(InstantiatorStrategy fallbackStrategy)
    {
        this.fallbackStrategy = fallbackStrategy;
    }

    public InstantiatorStrategy getFallbackInstantiatorStrategy()
    {
        return fallbackStrategy;
    }

    public ObjectInstantiator newInstantiatorOf(final Class type)
    {
        if(!Util.isAndroid)
        {
            Class enclosingType = type.getEnclosingClass();
            boolean isNonStaticMemberClass = enclosingType != null && type.isMemberClass() && !Modifier.isStatic(type.getModifiers());
            if(!isNonStaticMemberClass)
                try
                {
                    final ConstructorAccess access = ConstructorAccess.get(type);
                    return new ObjectInstantiator() {

                        public Object newInstance()
                        {
                            try
                            {
                                return access.newInstance();
                            }
                            catch(Exception ex)
                            {
                                throw new KryoException((new StringBuilder()).append("Error constructing instance of class: ").append(Util.className(type)).toString(), ex);
                            }
                        }

                        final ConstructorAccess val$access;
                        final Class val$type;
                        final DefaultInstantiatorStrategy this$0;

            
            {
                this.this$0 = DefaultInstantiatorStrategy.this;
                access = constructoraccess;
                type = class1;
                super();
            }
                    }
;
                }
                catch(Exception exception1) { }
        }
        try
        {
            Constructor ctor;
            try
            {
                ctor = type.getConstructor((Class[])null);
            }
            catch(Exception ex)
            {
                ctor = type.getDeclaredConstructor((Class[])null);
                ctor.setAccessible(true);
            }
            final Constructor constructor = ctor;
            return new ObjectInstantiator() {

                public Object newInstance()
                {
                    try
                    {
                        return constructor.newInstance(new Object[0]);
                    }
                    catch(Exception ex)
                    {
                        throw new KryoException((new StringBuilder()).append("Error constructing instance of class: ").append(Util.className(type)).toString(), ex);
                    }
                }

                final Constructor val$constructor;
                final Class val$type;
                final DefaultInstantiatorStrategy this$0;

            
            {
                this.this$0 = DefaultInstantiatorStrategy.this;
                constructor = constructor1;
                type = class1;
                super();
            }
            }
;
        }
        catch(Exception exception) { }
        if(fallbackStrategy == null)
        {
            if(type.isMemberClass() && !Modifier.isStatic(type.getModifiers()))
                throw new KryoException((new StringBuilder()).append("Class cannot be created (non-static member class): ").append(Util.className(type)).toString());
            StringBuilder message = new StringBuilder((new StringBuilder()).append("Class cannot be created (missing no-arg constructor): ").append(Util.className(type)).toString());
            if(type.getSimpleName().equals(""))
                message.append("\nNote: This is an anonymous class, which is not serializable by default in Kryo. Possible solutions:\n").append("1. Remove uses of anonymous classes, including double brace initialization, from the containing\n").append("class. This is the safest solution, as anonymous classes don't have predictable names for serialization.\n").append("2. Register a FieldSerializer for the containing class and call FieldSerializer\n").append("setIgnoreSyntheticFields(false) on it. This is not safe but may be sufficient temporarily.");
            throw new KryoException(message.toString());
        } else
        {
            return fallbackStrategy.newInstantiatorOf(type);
        }
    }

    private InstantiatorStrategy fallbackStrategy;
}
