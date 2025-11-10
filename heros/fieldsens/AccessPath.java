// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessPath.java

package heros.fieldsens;

import com.google.common.base.Joiner;
import com.google.common.collect.Sets;
import java.util.*;

public class AccessPath
{
    public static class Delta
    {

        public boolean canBeAppliedTo(AccessPath accPath)
        {
            if(accesses.length > 0)
                return !accPath.isAccessInExclusions(accesses[0]);
            else
                return true;
        }

        public AccessPath applyTo(AccessPath accPath)
        {
            return accPath.append(accesses).appendExcludedFieldReference(exclusions);
        }

        public String toString()
        {
            String result = accesses.length <= 0 ? "" : (new StringBuilder()).append(".").append(Joiner.on(".").join(accesses)).toString();
            if(!exclusions.isEmpty())
                result = (new StringBuilder()).append(result).append("^").append(Joiner.on(",").join(exclusions)).toString();
            return result;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + Arrays.hashCode(accesses);
            result = 31 * result + (exclusions != null ? exclusions.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            Delta other = (Delta)obj;
            if(!Arrays.equals(accesses, other.accesses))
                return false;
            if(exclusions == null)
            {
                if(other.exclusions != null)
                    return false;
            } else
            if(!exclusions.equals(other.exclusions))
                return false;
            return true;
        }

        public static Delta empty()
        {
            return new Delta((Object[])new Object[0], Sets.newHashSet());
        }

        final Object accesses[];
        final Set exclusions;

        protected Delta(Object accesses[], Set exclusions)
        {
            this.accesses = accesses;
            this.exclusions = exclusions;
        }
    }

    public static final class PrefixTestResult extends Enum
    {

        public static PrefixTestResult[] values()
        {
            return (PrefixTestResult[])$VALUES.clone();
        }

        public static PrefixTestResult valueOf(String name)
        {
            return (PrefixTestResult)Enum.valueOf(heros/fieldsens/AccessPath$PrefixTestResult, name);
        }

        public boolean atLeast(PrefixTestResult minimum)
        {
            return value >= minimum.value;
        }

        public static final PrefixTestResult GUARANTEED_PREFIX;
        public static final PrefixTestResult POTENTIAL_PREFIX;
        public static final PrefixTestResult NO_PREFIX;
        private int value;
        private static final PrefixTestResult $VALUES[];

        static 
        {
            GUARANTEED_PREFIX = new PrefixTestResult("GUARANTEED_PREFIX", 0, 2);
            POTENTIAL_PREFIX = new PrefixTestResult("POTENTIAL_PREFIX", 1, 1);
            NO_PREFIX = new PrefixTestResult("NO_PREFIX", 2, 0);
            $VALUES = (new PrefixTestResult[] {
                GUARANTEED_PREFIX, POTENTIAL_PREFIX, NO_PREFIX
            });
        }

        private PrefixTestResult(String s, int i, int value)
        {
            super(s, i);
            this.value = value;
        }
    }


    public static AccessPath empty()
    {
        return new AccessPath();
    }

    public AccessPath()
    {
        accesses = (Object[])new Object[0];
        exclusions = Sets.newHashSet();
    }

    AccessPath(Object accesses[], Set exclusions)
    {
        this.accesses = accesses;
        this.exclusions = exclusions;
    }

    public boolean isAccessInExclusions(Object fieldReference)
    {
        return exclusions.contains(fieldReference);
    }

    public boolean hasAllExclusionsOf(AccessPath accPath)
    {
        return exclusions.containsAll(accPath.exclusions);
    }

    public transient AccessPath append(Object fieldReferences[])
    {
        if(fieldReferences.length == 0)
            return this;
        if(isAccessInExclusions(fieldReferences[0]))
        {
            throw new IllegalArgumentException((new StringBuilder()).append("FieldRef ").append(Arrays.toString(fieldReferences)).append(" cannot be added to ").append(toString()).toString());
        } else
        {
            Object newAccesses[] = Arrays.copyOf(accesses, accesses.length + fieldReferences.length);
            System.arraycopy(((Object) (fieldReferences)), 0, ((Object) (newAccesses)), accesses.length, fieldReferences.length);
            return new AccessPath(newAccesses, Sets.newHashSet());
        }
    }

    public AccessPath prepend(Object fieldRef)
    {
        Object newAccesses[] = (Object[])new Object[accesses.length + 1];
        newAccesses[0] = fieldRef;
        System.arraycopy(((Object) (accesses)), 0, ((Object) (newAccesses)), 1, accesses.length);
        return new AccessPath(newAccesses, exclusions);
    }

    public AccessPath removeFirst()
    {
        Object newAccesses[] = (Object[])new Object[accesses.length - 1];
        System.arraycopy(((Object) (accesses)), 1, ((Object) (newAccesses)), 0, accesses.length - 1);
        return new AccessPath(newAccesses, exclusions);
    }

    public AccessPath appendExcludedFieldReference(Collection fieldReferences)
    {
        HashSet newExclusions = Sets.newHashSet(fieldReferences);
        newExclusions.addAll(exclusions);
        return new AccessPath(accesses, newExclusions);
    }

    public transient AccessPath appendExcludedFieldReference(Object fieldReferences[])
    {
        HashSet newExclusions = Sets.newHashSet(fieldReferences);
        newExclusions.addAll(exclusions);
        return new AccessPath(accesses, newExclusions);
    }

    public PrefixTestResult isPrefixOf(AccessPath accessPath)
    {
        if(accesses.length > accessPath.accesses.length)
            return PrefixTestResult.NO_PREFIX;
        for(int i = 0; i < accesses.length; i++)
            if(!accesses[i].equals(accessPath.accesses[i]))
                return PrefixTestResult.NO_PREFIX;

        if(accesses.length < accessPath.accesses.length)
            if(exclusions.contains(accessPath.accesses[accesses.length]))
                return PrefixTestResult.NO_PREFIX;
            else
                return PrefixTestResult.GUARANTEED_PREFIX;
        if(exclusions.isEmpty())
            return PrefixTestResult.GUARANTEED_PREFIX;
        if(accessPath.exclusions.isEmpty())
            return PrefixTestResult.NO_PREFIX;
        boolean intersection = !Sets.intersection(exclusions, accessPath.exclusions).isEmpty();
        boolean containsAll = exclusions.containsAll(accessPath.exclusions);
        boolean oppositeContainsAll = accessPath.exclusions.containsAll(exclusions);
        boolean potentialMatch = oppositeContainsAll || !intersection || !containsAll && !oppositeContainsAll;
        if(potentialMatch)
        {
            if(oppositeContainsAll)
                return PrefixTestResult.GUARANTEED_PREFIX;
            else
                return PrefixTestResult.POTENTIAL_PREFIX;
        } else
        {
            return PrefixTestResult.NO_PREFIX;
        }
    }

    public Delta getDeltaTo(AccessPath accPath)
    {
        if(!$assertionsDisabled && !isPrefixOf(accPath).atLeast(PrefixTestResult.POTENTIAL_PREFIX))
            throw new AssertionError();
        HashSet mergedExclusions = Sets.newHashSet(accPath.exclusions);
        if(accesses.length == accPath.accesses.length)
            mergedExclusions.addAll(exclusions);
        Delta delta = new Delta(Arrays.copyOfRange(accPath.accesses, accesses.length, accPath.accesses.length), mergedExclusions);
        if(!$assertionsDisabled && (!isPrefixOf(accPath).atLeast(PrefixTestResult.POTENTIAL_PREFIX) || accPath.isPrefixOf(delta.applyTo(this)) != PrefixTestResult.GUARANTEED_PREFIX) && (isPrefixOf(accPath) != PrefixTestResult.GUARANTEED_PREFIX || !accPath.equals(delta.applyTo(this))))
            throw new AssertionError();
        else
            return delta;
    }

    public AccessPath mergeExcludedFieldReferences(AccessPath accPath)
    {
        HashSet newExclusions = Sets.newHashSet(exclusions);
        newExclusions.addAll(accPath.exclusions);
        return new AccessPath(accesses, newExclusions);
    }

    public boolean canRead(Object field)
    {
        return accesses.length > 0 && accesses[0].equals(field);
    }

    public boolean isEmpty()
    {
        return exclusions.isEmpty() && accesses.length == 0;
    }

    public int hashCode()
    {
        int prime = 31;
        int result = 1;
        result = 31 * result + Arrays.hashCode(accesses);
        result = 31 * result + (exclusions != null ? exclusions.hashCode() : 0);
        return result;
    }

    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;
        if(obj == null)
            return false;
        if(getClass() != obj.getClass())
            return false;
        AccessPath other = (AccessPath)obj;
        if(!Arrays.equals(accesses, other.accesses))
            return false;
        if(exclusions == null)
        {
            if(other.exclusions != null)
                return false;
        } else
        if(!exclusions.equals(other.exclusions))
            return false;
        return true;
    }

    public String toString()
    {
        String result = accesses.length <= 0 ? "" : (new StringBuilder()).append(".").append(Joiner.on(".").join(accesses)).toString();
        if(!exclusions.isEmpty())
            result = (new StringBuilder()).append(result).append("^").append(Joiner.on(",").join(exclusions)).toString();
        return result;
    }

    public AccessPath removeAnyAccess()
    {
        if(accesses.length > 0)
            return new AccessPath((Object[])new Object[0], exclusions);
        else
            return this;
    }

    public boolean hasEmptyAccessPath()
    {
        return accesses.length == 0;
    }

    public Object getFirstAccess()
    {
        return accesses[0];
    }

    Set getExclusions()
    {
        return exclusions;
    }

    private final Object accesses[];
    private final Set exclusions;
    static final boolean $assertionsDisabled = !heros/fieldsens/AccessPath.desiredAssertionStatus();

}
