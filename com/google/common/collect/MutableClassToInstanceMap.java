// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MutableClassToInstanceMap.java

package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.util.*;

// Referenced classes of package com.google.common.collect:
//            ForwardingMap, ClassToInstanceMap, ForwardingSet, TransformedIterator, 
//            ForwardingMapEntry

public final class MutableClassToInstanceMap extends ForwardingMap
    implements ClassToInstanceMap, Serializable
{
    private static final class SerializedForm
        implements Serializable
    {

        Object readResolve()
        {
            return MutableClassToInstanceMap.create(backingMap);
        }

        private final Map backingMap;
        private static final long serialVersionUID = 0L;

        SerializedForm(Map backingMap)
        {
            this.backingMap = backingMap;
        }
    }


    public static MutableClassToInstanceMap create()
    {
        return new MutableClassToInstanceMap(new HashMap());
    }

    public static MutableClassToInstanceMap create(Map backingMap)
    {
        return new MutableClassToInstanceMap(backingMap);
    }

    private MutableClassToInstanceMap(Map delegate)
    {
        _flddelegate = (Map)Preconditions.checkNotNull(delegate);
    }

    protected Map _mthdelegate()
    {
        return _flddelegate;
    }

    static java.util.Map.Entry checkedEntry(java.util.Map.Entry entry)
    {
        return new ForwardingMapEntry(entry) {

            protected java.util.Map.Entry _mthdelegate()
            {
                return entry;
            }

            public Object setValue(Object value)
            {
                return super.setValue(MutableClassToInstanceMap.cast((Class)getKey(), value));
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final java.util.Map.Entry val$entry;

            
            {
                entry = entry1;
                super();
            }
        }
;
    }

    public Set entrySet()
    {
        return new ForwardingSet() {

            protected Set _mthdelegate()
            {
                return MutableClassToInstanceMap.this._mthdelegate().entrySet();
            }

            public Iterator iterator()
            {
                return new TransformedIterator(_mthdelegate().iterator()) {

                    java.util.Map.Entry transform(java.util.Map.Entry from)
                    {
                        return MutableClassToInstanceMap.checkedEntry(from);
                    }

                    volatile Object transform(Object obj)
                    {
                        return transform((java.util.Map.Entry)obj);
                    }

                    final _cls2 this$1;

                    
                    {
                        this.this$1 = _cls2.this;
                        super(backingIterator);
                    }
                }
;
            }

            public Object[] toArray()
            {
                return standardToArray();
            }

            public Object[] toArray(Object array[])
            {
                return standardToArray(array);
            }

            protected volatile Collection _mthdelegate()
            {
                return _mthdelegate();
            }

            protected volatile Object _mthdelegate()
            {
                return _mthdelegate();
            }

            final MutableClassToInstanceMap this$0;

            
            {
                this.this$0 = MutableClassToInstanceMap.this;
                super();
            }
        }
;
    }

    public Object put(Class key, Object value)
    {
        return super.put(key, cast(key, value));
    }

    public void putAll(Map map)
    {
        Map copy = new LinkedHashMap(map);
        java.util.Map.Entry entry;
        for(Iterator iterator = copy.entrySet().iterator(); iterator.hasNext(); cast((Class)entry.getKey(), entry.getValue()))
            entry = (java.util.Map.Entry)iterator.next();

        super.putAll(copy);
    }

    public Object putInstance(Class type, Object value)
    {
        return cast(type, put(type, value));
    }

    public Object getInstance(Class type)
    {
        return cast(type, get(type));
    }

    private static Object cast(Class type, Object value)
    {
        return Primitives.wrap(type).cast(value);
    }

    private Object writeReplace()
    {
        return new SerializedForm(_mthdelegate());
    }

    public volatile Object put(Object obj, Object obj1)
    {
        return put((Class)obj, obj1);
    }

    protected volatile Object _mthdelegate()
    {
        return _mthdelegate();
    }

    private final Map _flddelegate;

}
