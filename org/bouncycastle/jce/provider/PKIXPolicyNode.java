// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import java.security.cert.PolicyNode;
import java.util.*;

public class PKIXPolicyNode
    implements PolicyNode
{

    public PKIXPolicyNode(List list, int i, Set set, PolicyNode policynode, Set set1, String s, boolean flag)
    {
        children = list;
        depth = i;
        expectedPolicies = set;
        parent = policynode;
        policyQualifiers = set1;
        validPolicy = s;
        critical = flag;
    }

    public void addChild(PKIXPolicyNode pkixpolicynode)
    {
        children.add(pkixpolicynode);
        pkixpolicynode.setParent(this);
    }

    public Iterator getChildren()
    {
        return children.iterator();
    }

    public int getDepth()
    {
        return depth;
    }

    public Set getExpectedPolicies()
    {
        return expectedPolicies;
    }

    public PolicyNode getParent()
    {
        return parent;
    }

    public Set getPolicyQualifiers()
    {
        return policyQualifiers;
    }

    public String getValidPolicy()
    {
        return validPolicy;
    }

    public boolean hasChildren()
    {
        return !children.isEmpty();
    }

    public boolean isCritical()
    {
        return critical;
    }

    public void removeChild(PKIXPolicyNode pkixpolicynode)
    {
        children.remove(pkixpolicynode);
    }

    public void setCritical(boolean flag)
    {
        critical = flag;
    }

    public void setParent(PKIXPolicyNode pkixpolicynode)
    {
        parent = pkixpolicynode;
    }

    public String toString()
    {
        return toString("");
    }

    public String toString(String s)
    {
        StringBuffer stringbuffer = new StringBuffer();
        stringbuffer.append(s);
        stringbuffer.append(validPolicy);
        stringbuffer.append(" {\n");
        for(int i = 0; i < children.size(); i++)
            stringbuffer.append(((PKIXPolicyNode)children.get(i)).toString(s + "    "));

        stringbuffer.append(s);
        stringbuffer.append("}\n");
        return stringbuffer.toString();
    }

    public Object clone()
    {
        return copy();
    }

    public PKIXPolicyNode copy()
    {
        HashSet hashset = new HashSet();
        for(Iterator iterator = expectedPolicies.iterator(); iterator.hasNext(); hashset.add(new String((String)iterator.next())));
        HashSet hashset1 = new HashSet();
        for(Iterator iterator1 = policyQualifiers.iterator(); iterator1.hasNext(); hashset1.add(new String((String)iterator1.next())));
        PKIXPolicyNode pkixpolicynode = new PKIXPolicyNode(new ArrayList(), depth, hashset, null, hashset1, new String(validPolicy), critical);
        PKIXPolicyNode pkixpolicynode1;
        for(Iterator iterator2 = children.iterator(); iterator2.hasNext(); pkixpolicynode.addChild(pkixpolicynode1))
        {
            pkixpolicynode1 = ((PKIXPolicyNode)iterator2.next()).copy();
            pkixpolicynode1.setParent(pkixpolicynode);
        }

        return pkixpolicynode;
    }

    protected List children;
    protected int depth;
    protected Set expectedPolicies;
    protected PolicyNode parent;
    protected Set policyQualifiers;
    protected String validPolicy;
    protected boolean critical;
}
