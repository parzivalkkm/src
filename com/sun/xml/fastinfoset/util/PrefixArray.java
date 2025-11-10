// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrefixArray.java

package com.sun.xml.fastinfoset.util;

import com.sun.xml.fastinfoset.CommonResourceBundle;
import com.sun.xml.fastinfoset.EncodingConstants;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jvnet.fastinfoset.FastInfosetException;

// Referenced classes of package com.sun.xml.fastinfoset.util:
//            ValueArray, ValueArrayResourceException, KeyIntMap

public class PrefixArray extends ValueArray
{
    private static class NamespaceEntry
    {

        private NamespaceEntry next;
        private int declarationId;
        private int namespaceIndex;
        private String prefix;
        private String namespaceName;
        private int prefixEntryIndex;













        private NamespaceEntry()
        {
        }

    }

    private static class PrefixEntry
    {

        private PrefixEntry next;
        private int prefixId;





        private PrefixEntry()
        {
        }

    }


    public PrefixArray(int initialCapacity, int maximumCapacity)
    {
        _prefixMap = new PrefixEntry[64];
        _initialCapacity = initialCapacity;
        _maximumCapacity = maximumCapacity;
        _array = new String[initialCapacity];
        _inScopeNamespaces = new NamespaceEntry[initialCapacity + 2];
        _currentInScope = new int[initialCapacity + 2];
        increaseNamespacePool(initialCapacity);
        increasePrefixPool(initialCapacity);
        initializeEntries();
    }

    public PrefixArray()
    {
        this(10, 0x7fffffff);
    }

    private final void initializeEntries()
    {
        _inScopeNamespaces[0] = _namespacePool;
        _namespacePool = _namespacePool.next;
        _inScopeNamespaces[0].next = null;
        _inScopeNamespaces[0].prefix = "";
        _inScopeNamespaces[0].namespaceName = "";
        _inScopeNamespaces[0].namespaceIndex = _currentInScope[0] = 0;
        int index = KeyIntMap.indexFor(KeyIntMap.hashHash(_inScopeNamespaces[0].prefix.hashCode()), _prefixMap.length);
        _prefixMap[index] = _prefixPool;
        _prefixPool = _prefixPool.next;
        _prefixMap[index].next = null;
        _prefixMap[index].prefixId = 0;
        _inScopeNamespaces[1] = _namespacePool;
        _namespacePool = _namespacePool.next;
        _inScopeNamespaces[1].next = null;
        _inScopeNamespaces[1].prefix = "xml";
        _inScopeNamespaces[1].namespaceName = "http://www.w3.org/XML/1998/namespace";
        _inScopeNamespaces[1].namespaceIndex = _currentInScope[1] = 1;
        index = KeyIntMap.indexFor(KeyIntMap.hashHash(_inScopeNamespaces[1].prefix.hashCode()), _prefixMap.length);
        if(_prefixMap[index] == null)
        {
            _prefixMap[index] = _prefixPool;
            _prefixPool = _prefixPool.next;
            _prefixMap[index].next = null;
        } else
        {
            PrefixEntry e = _prefixMap[index];
            _prefixMap[index] = _prefixPool;
            _prefixPool = _prefixPool.next;
            _prefixMap[index].next = e;
        }
        _prefixMap[index].prefixId = 1;
    }

    private final void increaseNamespacePool(int capacity)
    {
        if(_namespacePool == null)
            _namespacePool = new NamespaceEntry();
        for(int i = 0; i < capacity; i++)
        {
            NamespaceEntry ne = new NamespaceEntry();
            ne.next = _namespacePool;
            _namespacePool = ne;
        }

    }

    private final void increasePrefixPool(int capacity)
    {
        if(_prefixPool == null)
            _prefixPool = new PrefixEntry();
        for(int i = 0; i < capacity; i++)
        {
            PrefixEntry pe = new PrefixEntry();
            pe.next = _prefixPool;
            _prefixPool = pe;
        }

    }

    public int countNamespacePool()
    {
        int i = 0;
        for(NamespaceEntry e = _namespacePool; e != null; e = e.next)
            i++;

        return i;
    }

    public int countPrefixPool()
    {
        int i = 0;
        for(PrefixEntry e = _prefixPool; e != null; e = e.next)
            i++;

        return i;
    }

    public final void clear()
    {
        for(int i = _readOnlyArraySize; i < _size; i++)
            _array[i] = null;

        _size = _readOnlyArraySize;
    }

    public final void clearCompletely()
    {
        _prefixPool = null;
        _namespacePool = null;
        for(int i = 0; i < _size + 2; i++)
        {
            _currentInScope[i] = 0;
            _inScopeNamespaces[i] = null;
        }

        for(int i = 0; i < _prefixMap.length; i++)
            _prefixMap[i] = null;

        increaseNamespacePool(_initialCapacity);
        increasePrefixPool(_initialCapacity);
        initializeEntries();
        _declarationId = 0;
        clear();
    }

    public final String[] getArray()
    {
        if(_array == null)
        {
            return null;
        } else
        {
            String clonedArray[] = new String[_array.length];
            System.arraycopy(_array, 0, clonedArray, 0, _array.length);
            return clonedArray;
        }
    }

    public final void setReadOnlyArray(ValueArray readOnlyArray, boolean clear)
    {
        if(!(readOnlyArray instanceof PrefixArray))
        {
            throw new IllegalArgumentException(CommonResourceBundle.getInstance().getString("message.illegalClass", new Object[] {
                readOnlyArray
            }));
        } else
        {
            setReadOnlyArray((PrefixArray)readOnlyArray, clear);
            return;
        }
    }

    public final void setReadOnlyArray(PrefixArray readOnlyArray, boolean clear)
    {
        if(readOnlyArray != null)
        {
            _readOnlyArray = readOnlyArray;
            _readOnlyArraySize = readOnlyArray.getSize();
            clearCompletely();
            _inScopeNamespaces = new NamespaceEntry[_readOnlyArraySize + _inScopeNamespaces.length];
            _currentInScope = new int[_readOnlyArraySize + _currentInScope.length];
            initializeEntries();
            if(clear)
                clear();
            _array = getCompleteArray();
            _size = _readOnlyArraySize;
        }
    }

    public final String[] getCompleteArray()
    {
        if(_readOnlyArray == null)
        {
            return getArray();
        } else
        {
            String ra[] = _readOnlyArray.getCompleteArray();
            String a[] = new String[_readOnlyArraySize + _array.length];
            System.arraycopy(ra, 0, a, 0, _readOnlyArraySize);
            return a;
        }
    }

    public final String get(int i)
    {
        return _array[i];
    }

    public final int add(String s)
    {
        if(_size == _array.length)
            resize();
        _array[_size++] = s;
        return _size;
    }

    protected final void resize()
    {
        if(_size == _maximumCapacity)
            throw new ValueArrayResourceException(CommonResourceBundle.getInstance().getString("message.arrayMaxCapacity"));
        int newSize = (_size * 3) / 2 + 1;
        if(newSize > _maximumCapacity)
            newSize = _maximumCapacity;
        String newArray[] = new String[newSize];
        System.arraycopy(_array, 0, newArray, 0, _size);
        _array = newArray;
        NamespaceEntry newInScopeNamespaces[] = new NamespaceEntry[newSize += 2];
        System.arraycopy(_inScopeNamespaces, 0, newInScopeNamespaces, 0, _inScopeNamespaces.length);
        _inScopeNamespaces = newInScopeNamespaces;
        int newCurrentInScope[] = new int[newSize];
        System.arraycopy(_currentInScope, 0, newCurrentInScope, 0, _currentInScope.length);
        _currentInScope = newCurrentInScope;
    }

    public final void clearDeclarationIds()
    {
        for(int i = 0; i < _size; i++)
        {
            NamespaceEntry e = _inScopeNamespaces[i];
            if(e != null)
                e.declarationId = 0;
        }

        _declarationId = 1;
    }

    public final void pushScope(int prefixIndex, int namespaceIndex)
        throws FastInfosetException
    {
        if(_namespacePool == null)
            increaseNamespacePool(16);
        NamespaceEntry e = _namespacePool;
        _namespacePool = e.next;
        NamespaceEntry current = _inScopeNamespaces[++prefixIndex];
        if(current == null)
        {
            e.declarationId = _declarationId;
            e.namespaceIndex = _currentInScope[prefixIndex] = ++namespaceIndex;
            e.next = null;
            _inScopeNamespaces[prefixIndex] = e;
        } else
        if(current.declarationId < _declarationId)
        {
            e.declarationId = _declarationId;
            e.namespaceIndex = _currentInScope[prefixIndex] = ++namespaceIndex;
            e.next = current;
            current.declarationId = 0;
            _inScopeNamespaces[prefixIndex] = e;
        } else
        {
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.duplicateNamespaceAttribute"));
        }
    }

    public final void pushScopeWithPrefixEntry(String prefix, String namespaceName, int prefixIndex, int namespaceIndex)
        throws FastInfosetException
    {
        if(_namespacePool == null)
            increaseNamespacePool(16);
        if(_prefixPool == null)
            increasePrefixPool(16);
        NamespaceEntry e = _namespacePool;
        _namespacePool = e.next;
        NamespaceEntry current = _inScopeNamespaces[++prefixIndex];
        if(current == null)
        {
            e.declarationId = _declarationId;
            e.namespaceIndex = _currentInScope[prefixIndex] = ++namespaceIndex;
            e.next = null;
            _inScopeNamespaces[prefixIndex] = e;
        } else
        if(current.declarationId < _declarationId)
        {
            e.declarationId = _declarationId;
            e.namespaceIndex = _currentInScope[prefixIndex] = ++namespaceIndex;
            e.next = current;
            current.declarationId = 0;
            _inScopeNamespaces[prefixIndex] = e;
        } else
        {
            throw new FastInfosetException(CommonResourceBundle.getInstance().getString("message.duplicateNamespaceAttribute"));
        }
        PrefixEntry p = _prefixPool;
        _prefixPool = _prefixPool.next;
        p.prefixId = prefixIndex;
        e.prefix = prefix;
        e.namespaceName = namespaceName;
        e.prefixEntryIndex = KeyIntMap.indexFor(KeyIntMap.hashHash(prefix.hashCode()), _prefixMap.length);
        PrefixEntry pCurrent = _prefixMap[e.prefixEntryIndex];
        p.next = pCurrent;
        _prefixMap[e.prefixEntryIndex] = p;
    }

    public final void popScope(int prefixIndex)
    {
        NamespaceEntry e = _inScopeNamespaces[++prefixIndex];
        _inScopeNamespaces[prefixIndex] = e.next;
        _currentInScope[prefixIndex] = e.next == null ? 0 : e.next.namespaceIndex;
        e.next = _namespacePool;
        _namespacePool = e;
    }

    public final void popScopeWithPrefixEntry(int prefixIndex)
    {
        NamespaceEntry e = _inScopeNamespaces[++prefixIndex];
        _inScopeNamespaces[prefixIndex] = e.next;
        _currentInScope[prefixIndex] = e.next == null ? 0 : e.next.namespaceIndex;
        e.prefix = e.namespaceName = null;
        e.next = _namespacePool;
        _namespacePool = e;
        PrefixEntry current = _prefixMap[e.prefixEntryIndex];
        if(current.prefixId == prefixIndex)
        {
            _prefixMap[e.prefixEntryIndex] = current.next;
            current.next = _prefixPool;
            _prefixPool = current;
        } else
        {
            PrefixEntry prev = current;
            current = current.next;
            do
            {
                if(current == null)
                    break;
                if(current.prefixId == prefixIndex)
                {
                    prev.next = current.next;
                    current.next = _prefixPool;
                    _prefixPool = current;
                    break;
                }
                prev = current;
                current = current.next;
            } while(true);
        }
    }

    public final String getNamespaceFromPrefix(String prefix)
    {
        int index = KeyIntMap.indexFor(KeyIntMap.hashHash(prefix.hashCode()), _prefixMap.length);
        for(PrefixEntry pe = _prefixMap[index]; pe != null; pe = pe.next)
        {
            NamespaceEntry ne = _inScopeNamespaces[pe.prefixId];
            if(prefix == ne.prefix || prefix.equals(ne.prefix))
                return ne.namespaceName;
        }

        return null;
    }

    public final String getPrefixFromNamespace(String namespaceName)
    {
        for(int position = 0; ++position < _size + 2;)
        {
            NamespaceEntry ne = _inScopeNamespaces[position];
            if(ne != null && namespaceName.equals(ne.namespaceName))
                return ne.prefix;
        }

        return null;
    }

    public final Iterator getPrefixes()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return _ne != null;
            }

            public Object next()
            {
                if(_position == _size + 2)
                {
                    throw new NoSuchElementException();
                } else
                {
                    String prefix = _ne.prefix;
                    moveToNext();
                    return prefix;
                }
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private final void moveToNext()
            {
                while(++_position < _size + 2) 
                {
                    _ne = _inScopeNamespaces[_position];
                    if(_ne != null)
                        return;
                }
                _ne = null;
            }

            int _position;
            NamespaceEntry _ne;
            final PrefixArray this$0;

            
            {
                this.this$0 = PrefixArray.this;
                super();
                _position = 1;
                _ne = _inScopeNamespaces[_position];
            }
        }
;
    }

    public final Iterator getPrefixesFromNamespace(final String namespaceName)
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return _ne != null;
            }

            public Object next()
            {
                if(_position == _size + 2)
                {
                    throw new NoSuchElementException();
                } else
                {
                    String prefix = _ne.prefix;
                    moveToNext();
                    return prefix;
                }
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private final void moveToNext()
            {
                while(++_position < _size + 2) 
                {
                    _ne = _inScopeNamespaces[_position];
                    if(_ne != null && _namespaceName.equals(_ne.namespaceName))
                        return;
                }
                _ne = null;
            }

            String _namespaceName;
            int _position;
            NamespaceEntry _ne;
            final String val$namespaceName;
            final PrefixArray this$0;

            
            {
                this.this$0 = PrefixArray.this;
                namespaceName = s;
                super();
                _namespaceName = namespaceName;
                _position = 0;
                moveToNext();
            }
        }
;
    }

    public static final int PREFIX_MAP_SIZE = 64;
    private int _initialCapacity;
    public String _array[];
    private PrefixArray _readOnlyArray;
    private PrefixEntry _prefixMap[];
    private PrefixEntry _prefixPool;
    private NamespaceEntry _namespacePool;
    private NamespaceEntry _inScopeNamespaces[];
    public int _currentInScope[];
    public int _declarationId;

}
