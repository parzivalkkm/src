// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaFlowSet.java

package soot.dava.toolkits.base.AST.structuredAnalysis;

import java.util.*;
import soot.dava.internal.AST.ASTNode;
import soot.dava.internal.SET.SETNodeLabel;
import soot.dava.internal.javaRep.DAbruptStmt;
import soot.dava.toolkits.base.AST.traversals.ClosestAbruptTargetFinder;
import soot.toolkits.scalar.AbstractFlowSet;
import soot.toolkits.scalar.FlowSet;

public class DavaFlowSet extends AbstractFlowSet
{

    public DavaFlowSet()
    {
        maxElements = 8;
        elements = (Object[])new Object[8];
        numElements = 0;
        breakList = new HashMap();
        continueList = new HashMap();
        implicitBreaks = new HashMap();
        implicitContinues = new HashMap();
    }

    public DavaFlowSet(DavaFlowSet other)
    {
        numElements = other.numElements;
        maxElements = other.maxElements;
        elements = (Object[])((Object []) (other.elements)).clone();
        breakList = (HashMap)other.breakList.clone();
        continueList = (HashMap)other.continueList.clone();
        implicitBreaks = (HashMap)other.implicitBreaks.clone();
        implicitContinues = (HashMap)other.implicitContinues.clone();
    }

    private boolean sameType(Object flowSet)
    {
        return flowSet instanceof DavaFlowSet;
    }

    public DavaFlowSet clone()
    {
        return new DavaFlowSet(this);
    }

    public FlowSet emptySet()
    {
        return new DavaFlowSet();
    }

    public void clear()
    {
        numElements = 0;
    }

    public int size()
    {
        return numElements;
    }

    public boolean isEmpty()
    {
        return numElements == 0;
    }

    public List toList()
    {
        Object copiedElements[] = (Object[])new Object[numElements];
        System.arraycopy(((Object) (elements)), 0, ((Object) (copiedElements)), 0, numElements);
        return Arrays.asList(copiedElements);
    }

    public void add(Object e)
    {
        if(!contains(e))
        {
            if(numElements == maxElements)
                doubleCapacity();
            elements[numElements++] = e;
        }
    }

    private void doubleCapacity()
    {
        int newSize = maxElements * 2;
        Object newElements[] = (Object[])new Object[newSize];
        System.arraycopy(((Object) (elements)), 0, ((Object) (newElements)), 0, numElements);
        elements = newElements;
        maxElements = newSize;
    }

    public void remove(Object obj)
    {
        int i = 0;
        do
        {
            if(i >= numElements)
                break;
            if(elements[i].equals(obj))
            {
                remove(i);
                break;
            }
            i++;
        } while(true);
    }

    public void remove(int idx)
    {
        elements[idx] = elements[--numElements];
    }

    public void union(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            DavaFlowSet other = (DavaFlowSet)otherFlow;
            DavaFlowSet dest = (DavaFlowSet)destFlow;
            if(dest == other)
            {
                for(int i = 0; i < numElements; i++)
                    dest.add(elements[i]);

            } else
            {
                if(this != dest)
                    copy(dest);
                for(int i = 0; i < other.numElements; i++)
                    dest.add(other.elements[i]);

            }
        } else
        {
            super.union(otherFlow, destFlow);
        }
    }

    public void intersection(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            DavaFlowSet other = (DavaFlowSet)otherFlow;
            DavaFlowSet dest = (DavaFlowSet)destFlow;
            DavaFlowSet workingSet;
            if(dest == other || dest == this)
            {
                workingSet = new DavaFlowSet();
            } else
            {
                workingSet = dest;
                workingSet.clear();
            }
            for(int i = 0; i < numElements; i++)
                if(other.contains(elements[i]))
                    workingSet.add(elements[i]);

            if(workingSet != dest)
                workingSet.copy(dest);
        } else
        {
            super.intersection(otherFlow, destFlow);
        }
    }

    public void difference(FlowSet otherFlow, FlowSet destFlow)
    {
        if(sameType(otherFlow) && sameType(destFlow))
        {
            DavaFlowSet other = (DavaFlowSet)otherFlow;
            DavaFlowSet dest = (DavaFlowSet)destFlow;
            DavaFlowSet workingSet;
            if(dest == other || dest == this)
            {
                workingSet = new DavaFlowSet();
            } else
            {
                workingSet = dest;
                workingSet.clear();
            }
            for(int i = 0; i < numElements; i++)
                if(!other.contains(elements[i]))
                    workingSet.add(elements[i]);

            if(workingSet != dest)
                workingSet.copy(dest);
        } else
        {
            super.difference(otherFlow, destFlow);
        }
    }

    public boolean contains(Object obj)
    {
        for(int i = 0; i < numElements; i++)
            if(elements[i].equals(obj))
                return true;

        return false;
    }

    public boolean equals(Object otherFlow)
    {
        if(sameType(otherFlow))
        {
            DavaFlowSet other = (DavaFlowSet)otherFlow;
            if(other.numElements != numElements)
                return false;
            int size = numElements;
            for(int i = 0; i < size; i++)
                if(!other.contains(elements[i]))
                    return false;

            return true;
        } else
        {
            return super.equals(otherFlow);
        }
    }

    public void copy(FlowSet destFlow)
    {
        if(this == destFlow)
            return;
        if(sameType(destFlow))
        {
            DavaFlowSet dest;
            for(dest = (DavaFlowSet)destFlow; dest.maxElements < maxElements;)
                dest.doubleCapacity();

            dest.numElements = numElements;
            System.arraycopy(((Object) (elements)), 0, ((Object) (dest.elements)), 0, numElements);
        } else
        {
            super.copy(destFlow);
        }
    }

    private List addIfNotDuplicate(List into, DavaFlowSet addThis)
    {
        Iterator it = into.iterator();
        boolean found = false;
        do
        {
            if(!it.hasNext())
                break;
            DavaFlowSet temp = (DavaFlowSet)it.next();
            if(!temp.equals(addThis) || !temp.internalDataMatchesTo(addThis))
                continue;
            found = true;
            break;
        } while(true);
        if(!found)
            into.add(addThis);
        return into;
    }

    public void addToBreakList(String labelBroken, DavaFlowSet set)
    {
        List labelsBreakList = (List)breakList.get(labelBroken);
        if(labelsBreakList == null)
        {
            labelsBreakList = new ArrayList();
            labelsBreakList.add(set);
            breakList.put(labelBroken, labelsBreakList);
        } else
        {
            breakList.put(labelBroken, addIfNotDuplicate(labelsBreakList, set));
        }
    }

    public void addToContinueList(String labelContinued, DavaFlowSet set)
    {
        List labelsContinueList = (List)continueList.get(labelContinued);
        if(labelsContinueList == null)
        {
            labelsContinueList = new ArrayList();
            labelsContinueList.add(set);
            continueList.put(labelContinued, labelsContinueList);
        } else
        {
            continueList.put(labelContinued, addIfNotDuplicate(labelsContinueList, set));
        }
    }

    private boolean checkImplicit(DAbruptStmt ab)
    {
        SETNodeLabel label = ab.getLabel();
        return label == null || label.toString() == null;
    }

    public void addToImplicitBreaks(DAbruptStmt ab, DavaFlowSet set)
    {
        if(!checkImplicit(ab))
            throw new RuntimeException("Tried to add explicit break statement in the implicit list in");
        if(!ab.is_Break())
            throw new RuntimeException("Tried to add continue statement in the break list in DavaFlowSet.addToImplicitBreaks");
        ASTNode node = ClosestAbruptTargetFinder.v().getTarget(ab);
        List listSets = (List)implicitBreaks.get(node);
        if(listSets == null)
            listSets = new ArrayList();
        implicitBreaks.put(node, addIfNotDuplicate(listSets, set));
    }

    public void addToImplicitContinues(DAbruptStmt ab, DavaFlowSet set)
    {
        if(!checkImplicit(ab))
            throw new RuntimeException("Tried to add explicit continue statement in the implicit list ");
        if(!ab.is_Continue())
            throw new RuntimeException("Tried to add break statement in the continue list");
        ASTNode node = ClosestAbruptTargetFinder.v().getTarget(ab);
        List listSets = (List)implicitContinues.get(node);
        if(listSets == null)
            listSets = new ArrayList();
        implicitContinues.put(node, addIfNotDuplicate(listSets, set));
    }

    private HashMap getBreakList()
    {
        return breakList;
    }

    private HashMap getContinueList()
    {
        return continueList;
    }

    public HashMap getImplicitBreaks()
    {
        return implicitBreaks;
    }

    public HashMap getImplicitContinues()
    {
        return implicitContinues;
    }

    public List getImplicitlyBrokenSets(ASTNode node)
    {
        List toReturn = (List)implicitBreaks.get(node);
        if(toReturn != null)
            return toReturn;
        else
            return null;
    }

    public List getImplicitlyContinuedSets(ASTNode node)
    {
        List toReturn = (List)implicitContinues.get(node);
        if(toReturn != null)
            return toReturn;
        else
            return null;
    }

    private List copyDavaFlowSetList(List currentList, List temp)
    {
        Iterator tempIt = temp.iterator();
        do
        {
            if(!tempIt.hasNext())
                break;
            DavaFlowSet check = (DavaFlowSet)tempIt.next();
            Iterator currentListIt = currentList.iterator();
            boolean found = false;
            do
            {
                if(!currentListIt.hasNext())
                    break;
                DavaFlowSet currentSet = (DavaFlowSet)currentListIt.next();
                if(!check.equals(currentSet) || !check.internalDataMatchesTo(currentSet))
                    continue;
                found = true;
                break;
            } while(true);
            if(!found)
                currentList.add(check);
        } while(true);
        return currentList;
    }

    public void copyInternalDataFrom(DavaFlowSet fromThis)
    {
        if(!sameType(fromThis))
            return;
        Map fromThisBreakList = fromThis.getBreakList();
        for(Iterator keys = fromThisBreakList.keySet().iterator(); keys.hasNext();)
        {
            String labelBroken = (String)keys.next();
            List temp = (List)fromThisBreakList.get(labelBroken);
            List currentList = (List)breakList.get(labelBroken);
            if(currentList == null)
            {
                breakList.put(labelBroken, temp);
            } else
            {
                List complete = copyDavaFlowSetList(currentList, temp);
                breakList.put(labelBroken, complete);
            }
        }

        HashMap fromThisContinueList = fromThis.getContinueList();
        for(Iterator keys = fromThisContinueList.keySet().iterator(); keys.hasNext();)
        {
            String labelContinued = (String)keys.next();
            List temp = (List)fromThisContinueList.get(labelContinued);
            List currentList = (List)continueList.get(labelContinued);
            if(currentList == null)
            {
                continueList.put(labelContinued, temp);
            } else
            {
                List complete = copyDavaFlowSetList(currentList, temp);
                continueList.put(labelContinued, complete);
            }
        }

        HashMap copyThis = fromThis.getImplicitBreaks();
        for(Iterator it = copyThis.keySet().iterator(); it.hasNext();)
        {
            ASTNode node = (ASTNode)it.next();
            List fromDavaFlowSets = (List)copyThis.get(node);
            List toDavaFlowSets = (List)implicitBreaks.get(node);
            if(toDavaFlowSets == null)
            {
                implicitBreaks.put(node, fromDavaFlowSets);
            } else
            {
                List complete = copyDavaFlowSetList(toDavaFlowSets, fromDavaFlowSets);
                implicitBreaks.put(node, complete);
            }
        }

        copyThis = fromThis.getImplicitContinues();
        for(Iterator it = copyThis.keySet().iterator(); it.hasNext();)
        {
            ASTNode node = (ASTNode)it.next();
            List fromDavaFlowSets = (List)copyThis.get(node);
            List toDavaFlowSets = (List)implicitContinues.get(node);
            if(toDavaFlowSets == null)
            {
                implicitContinues.put(node, fromDavaFlowSets);
            } else
            {
                List complete = copyDavaFlowSetList(toDavaFlowSets, fromDavaFlowSets);
                implicitContinues.put(node, complete);
            }
        }

    }

    private boolean compareLists(List listOne, List listTwo)
    {
        if(listOne == null && listTwo == null)
            return true;
        if(listOne == null || listTwo == null || listOne.size() != listTwo.size())
            return false;
        Iterator listOneIt = listOne.iterator();
        for(boolean found = false; listOneIt.hasNext(); found = false)
        {
            Object listOneObj = listOneIt.next();
            Iterator listTwoIt = listTwo.iterator();
            do
            {
                if(!listTwoIt.hasNext())
                    break;
                Object listTwoObj = listTwoIt.next();
                if(!listOneObj.equals(listTwoObj))
                    continue;
                found = true;
                break;
            } while(true);
            if(!found)
                return false;
        }

        return true;
    }

    public boolean internalDataMatchesTo(Object otherObj)
    {
        if(!(otherObj instanceof DavaFlowSet))
            return false;
        DavaFlowSet other = (DavaFlowSet)otherObj;
        HashMap otherMap = other.getBreakList();
        if(!compareHashMaps(breakList, otherMap))
            return false;
        otherMap = other.getContinueList();
        if(!compareHashMaps(continueList, otherMap))
            return false;
        otherMap = other.getImplicitBreaks();
        if(!compareHashMaps(implicitBreaks, otherMap))
            return false;
        otherMap = other.getImplicitContinues();
        return compareHashMaps(implicitContinues, otherMap);
    }

    private boolean compareHashMaps(HashMap thisMap, HashMap otherMap)
    {
label0:
        {
            List otherKeyList = new ArrayList();
            Iterator keys;
            for(keys = otherMap.keySet().iterator(); keys.hasNext();)
            {
                String otherKey = (String)keys.next();
                otherKeyList.add(otherKey);
                List listOther = (List)otherMap.get(otherKey);
                List listThis = (List)thisMap.get(otherKey);
                if(!compareLists(listOther, listThis))
                    return false;
            }

            keys = thisMap.keySet().iterator();
            boolean alreadyDone;
label1:
            do
            {
                if(!keys.hasNext())
                    break label0;
                String key = (String)keys.next();
                Iterator keyListIt = otherKeyList.iterator();
                alreadyDone = false;
                String doneKey;
                do
                {
                    if(!keyListIt.hasNext())
                        continue label1;
                    doneKey = (String)keyListIt.next();
                } while(!key.equals(doneKey));
                alreadyDone = true;
            } while(alreadyDone);
            return false;
        }
        return true;
    }

    public List getContinueSet(String label)
    {
        return (List)continueList.remove(label);
    }

    public List getBreakSet(String label)
    {
        return (List)breakList.remove(label);
    }

    public String toString()
    {
        StringBuffer b = new StringBuffer();
        b.append(" SET={");
        for(int i = 0; i < numElements; i++)
        {
            if(i != 0)
                b.append(" , ");
            b.append(elements[i].toString());
        }

        b.append(" }");
        return b.toString();
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return lastIdx < numElements;
            }

            public Object next()
            {
                return elements[lastIdx++];
            }

            public void remove()
            {
                DavaFlowSet.this.remove(--lastIdx);
            }

            int lastIdx;
            final DavaFlowSet this$0;

            
            {
                this.this$0 = DavaFlowSet.this;
                super();
                lastIdx = 0;
            }
        }
;
    }

    public int getElementCount()
    {
        return elements.length;
    }

    public Object getElementAt(int idx)
    {
        return elements[idx];
    }

    public volatile AbstractFlowSet clone()
    {
        return clone();
    }

    public volatile FlowSet clone()
    {
        return clone();
    }

    public volatile Object clone()
        throws CloneNotSupportedException
    {
        return clone();
    }

    static final int DEFAULT_SIZE = 8;
    int numElements;
    int maxElements;
    protected Object elements[];
    HashMap breakList;
    HashMap continueList;
    HashMap implicitBreaks;
    HashMap implicitContinues;
}
