// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InsnList.java

package org.objectweb.asm.tree;

import java.util.*;
import org.objectweb.asm.MethodVisitor;

// Referenced classes of package org.objectweb.asm.tree:
//            AbstractInsnNode, LabelNode

public class InsnList
    implements Iterable
{
    private final class InsnListIterator
        implements ListIterator
    {

        public boolean hasNext()
        {
            return nextInsn != null;
        }

        public Object next()
        {
            if(nextInsn == null)
            {
                throw new NoSuchElementException();
            } else
            {
                AbstractInsnNode result = nextInsn;
                previousInsn = result;
                nextInsn = result.nextInsn;
                remove = result;
                return result;
            }
        }

        public void remove()
        {
            if(remove != null)
            {
                if(remove == nextInsn)
                    nextInsn = nextInsn.nextInsn;
                else
                    previousInsn = previousInsn.previousInsn;
                InsnList.this.remove(remove);
                remove = null;
            } else
            {
                throw new IllegalStateException();
            }
        }

        public boolean hasPrevious()
        {
            return previousInsn != null;
        }

        public Object previous()
        {
            if(previousInsn == null)
            {
                throw new NoSuchElementException();
            } else
            {
                AbstractInsnNode result = previousInsn;
                nextInsn = result;
                previousInsn = result.previousInsn;
                remove = result;
                return result;
            }
        }

        public int nextIndex()
        {
            if(nextInsn == null)
                return size();
            if(cache == null)
                cache = toArray();
            return nextInsn.index;
        }

        public int previousIndex()
        {
            if(previousInsn == null)
                return -1;
            if(cache == null)
                cache = toArray();
            return previousInsn.index;
        }

        public void add(Object o)
        {
            if(nextInsn != null)
                insertBefore(nextInsn, (AbstractInsnNode)o);
            else
            if(previousInsn != null)
                insert(previousInsn, (AbstractInsnNode)o);
            else
                InsnList.this.add((AbstractInsnNode)o);
            previousInsn = (AbstractInsnNode)o;
            remove = null;
        }

        public void set(Object o)
        {
            if(remove != null)
            {
                InsnList.this.set(remove, (AbstractInsnNode)o);
                if(remove == previousInsn)
                    previousInsn = (AbstractInsnNode)o;
                else
                    nextInsn = (AbstractInsnNode)o;
            } else
            {
                throw new IllegalStateException();
            }
        }

        AbstractInsnNode nextInsn;
        AbstractInsnNode previousInsn;
        AbstractInsnNode remove;
        final InsnList this$0;

        InsnListIterator(int index)
        {
            this$0 = InsnList.this;
            super();
            if(index < 0 || index > size())
                throw new IndexOutOfBoundsException();
            if(index == size())
            {
                nextInsn = null;
                previousInsn = getLast();
            } else
            {
                AbstractInsnNode currentInsn = getFirst();
                for(int i = 0; i < index; i++)
                    currentInsn = currentInsn.nextInsn;

                nextInsn = currentInsn;
                previousInsn = currentInsn.previousInsn;
            }
        }
    }


    public InsnList()
    {
    }

    public int size()
    {
        return size;
    }

    public AbstractInsnNode getFirst()
    {
        return firstInsn;
    }

    public AbstractInsnNode getLast()
    {
        return lastInsn;
    }

    public AbstractInsnNode get(int index)
    {
        if(index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        if(cache == null)
            cache = toArray();
        return cache[index];
    }

    public boolean contains(AbstractInsnNode insnNode)
    {
        AbstractInsnNode currentInsn;
        for(currentInsn = firstInsn; currentInsn != null && currentInsn != insnNode; currentInsn = currentInsn.nextInsn);
        return currentInsn != null;
    }

    public int indexOf(AbstractInsnNode insnNode)
    {
        if(cache == null)
            cache = toArray();
        return insnNode.index;
    }

    public void accept(MethodVisitor methodVisitor)
    {
        for(AbstractInsnNode currentInsn = firstInsn; currentInsn != null; currentInsn = currentInsn.nextInsn)
            currentInsn.accept(methodVisitor);

    }

    public ListIterator iterator()
    {
        return iterator(0);
    }

    public ListIterator iterator(int index)
    {
        return new InsnListIterator(index);
    }

    public AbstractInsnNode[] toArray()
    {
        int currentInsnIndex = 0;
        AbstractInsnNode currentInsn = firstInsn;
        AbstractInsnNode insnNodeArray[] = new AbstractInsnNode[size];
        for(; currentInsn != null; currentInsn = currentInsn.nextInsn)
        {
            insnNodeArray[currentInsnIndex] = currentInsn;
            currentInsn.index = currentInsnIndex++;
        }

        return insnNodeArray;
    }

    public void set(AbstractInsnNode oldInsnNode, AbstractInsnNode newInsnNode)
    {
        AbstractInsnNode nextInsn = oldInsnNode.nextInsn;
        newInsnNode.nextInsn = nextInsn;
        if(nextInsn != null)
            nextInsn.previousInsn = newInsnNode;
        else
            lastInsn = newInsnNode;
        AbstractInsnNode previousInsn = oldInsnNode.previousInsn;
        newInsnNode.previousInsn = previousInsn;
        if(previousInsn != null)
            previousInsn.nextInsn = newInsnNode;
        else
            firstInsn = newInsnNode;
        if(cache != null)
        {
            int index = oldInsnNode.index;
            cache[index] = newInsnNode;
            newInsnNode.index = index;
        } else
        {
            newInsnNode.index = 0;
        }
        oldInsnNode.index = -1;
        oldInsnNode.previousInsn = null;
        oldInsnNode.nextInsn = null;
    }

    public void add(AbstractInsnNode insnNode)
    {
        size++;
        if(lastInsn == null)
        {
            firstInsn = insnNode;
            lastInsn = insnNode;
        } else
        {
            lastInsn.nextInsn = insnNode;
            insnNode.previousInsn = lastInsn;
        }
        lastInsn = insnNode;
        cache = null;
        insnNode.index = 0;
    }

    public void add(InsnList insnList)
    {
        if(insnList.size == 0)
            return;
        size += insnList.size;
        if(lastInsn == null)
        {
            firstInsn = insnList.firstInsn;
            lastInsn = insnList.lastInsn;
        } else
        {
            AbstractInsnNode firstInsnListElement = insnList.firstInsn;
            lastInsn.nextInsn = firstInsnListElement;
            firstInsnListElement.previousInsn = lastInsn;
            lastInsn = insnList.lastInsn;
        }
        cache = null;
        insnList.removeAll(false);
    }

    public void insert(AbstractInsnNode insnNode)
    {
        size++;
        if(firstInsn == null)
        {
            firstInsn = insnNode;
            lastInsn = insnNode;
        } else
        {
            firstInsn.previousInsn = insnNode;
            insnNode.nextInsn = firstInsn;
        }
        firstInsn = insnNode;
        cache = null;
        insnNode.index = 0;
    }

    public void insert(InsnList insnList)
    {
        if(insnList.size == 0)
            return;
        size += insnList.size;
        if(firstInsn == null)
        {
            firstInsn = insnList.firstInsn;
            lastInsn = insnList.lastInsn;
        } else
        {
            AbstractInsnNode lastInsnListElement = insnList.lastInsn;
            firstInsn.previousInsn = lastInsnListElement;
            lastInsnListElement.nextInsn = firstInsn;
            firstInsn = insnList.firstInsn;
        }
        cache = null;
        insnList.removeAll(false);
    }

    public void insert(AbstractInsnNode previousInsn, AbstractInsnNode insnNode)
    {
        size++;
        AbstractInsnNode nextInsn = previousInsn.nextInsn;
        if(nextInsn == null)
            lastInsn = insnNode;
        else
            nextInsn.previousInsn = insnNode;
        previousInsn.nextInsn = insnNode;
        insnNode.nextInsn = nextInsn;
        insnNode.previousInsn = previousInsn;
        cache = null;
        insnNode.index = 0;
    }

    public void insert(AbstractInsnNode previousInsn, InsnList insnList)
    {
        if(insnList.size == 0)
            return;
        size += insnList.size;
        AbstractInsnNode firstInsnListElement = insnList.firstInsn;
        AbstractInsnNode lastInsnListElement = insnList.lastInsn;
        AbstractInsnNode nextInsn = previousInsn.nextInsn;
        if(nextInsn == null)
            lastInsn = lastInsnListElement;
        else
            nextInsn.previousInsn = lastInsnListElement;
        previousInsn.nextInsn = firstInsnListElement;
        lastInsnListElement.nextInsn = nextInsn;
        firstInsnListElement.previousInsn = previousInsn;
        cache = null;
        insnList.removeAll(false);
    }

    public void insertBefore(AbstractInsnNode nextInsn, AbstractInsnNode insnNode)
    {
        size++;
        AbstractInsnNode previousInsn = nextInsn.previousInsn;
        if(previousInsn == null)
            firstInsn = insnNode;
        else
            previousInsn.nextInsn = insnNode;
        nextInsn.previousInsn = insnNode;
        insnNode.nextInsn = nextInsn;
        insnNode.previousInsn = previousInsn;
        cache = null;
        insnNode.index = 0;
    }

    public void insertBefore(AbstractInsnNode nextInsn, InsnList insnList)
    {
        if(insnList.size == 0)
            return;
        size += insnList.size;
        AbstractInsnNode firstInsnListElement = insnList.firstInsn;
        AbstractInsnNode lastInsnListElement = insnList.lastInsn;
        AbstractInsnNode previousInsn = nextInsn.previousInsn;
        if(previousInsn == null)
            firstInsn = firstInsnListElement;
        else
            previousInsn.nextInsn = firstInsnListElement;
        nextInsn.previousInsn = lastInsnListElement;
        lastInsnListElement.nextInsn = nextInsn;
        firstInsnListElement.previousInsn = previousInsn;
        cache = null;
        insnList.removeAll(false);
    }

    public void remove(AbstractInsnNode insnNode)
    {
        size--;
        AbstractInsnNode nextInsn = insnNode.nextInsn;
        AbstractInsnNode previousInsn = insnNode.previousInsn;
        if(nextInsn == null)
        {
            if(previousInsn == null)
            {
                firstInsn = null;
                lastInsn = null;
            } else
            {
                previousInsn.nextInsn = null;
                lastInsn = previousInsn;
            }
        } else
        if(previousInsn == null)
        {
            firstInsn = nextInsn;
            nextInsn.previousInsn = null;
        } else
        {
            previousInsn.nextInsn = nextInsn;
            nextInsn.previousInsn = previousInsn;
        }
        cache = null;
        insnNode.index = -1;
        insnNode.previousInsn = null;
        insnNode.nextInsn = null;
    }

    void removeAll(boolean mark)
    {
        if(mark)
        {
            AbstractInsnNode next;
            for(AbstractInsnNode currentInsn = firstInsn; currentInsn != null; currentInsn = next)
            {
                next = currentInsn.nextInsn;
                currentInsn.index = -1;
                currentInsn.previousInsn = null;
                currentInsn.nextInsn = null;
            }

        }
        size = 0;
        firstInsn = null;
        lastInsn = null;
        cache = null;
    }

    public void clear()
    {
        removeAll(false);
    }

    public void resetLabels()
    {
        for(AbstractInsnNode currentInsn = firstInsn; currentInsn != null; currentInsn = currentInsn.nextInsn)
            if(currentInsn instanceof LabelNode)
                ((LabelNode)currentInsn).resetLabel();

    }

    public volatile Iterator iterator()
    {
        return iterator();
    }

    private int size;
    private AbstractInsnNode firstInsn;
    private AbstractInsnNode lastInsn;
    AbstractInsnNode cache[];
}
