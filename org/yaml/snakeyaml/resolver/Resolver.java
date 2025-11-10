// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Resolver.java

package org.yaml.snakeyaml.resolver;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;

// Referenced classes of package org.yaml.snakeyaml.resolver:
//            ResolverTuple

public class Resolver
{

    protected void addImplicitResolvers()
    {
        addImplicitResolver(Tag.BOOL, BOOL, "yYnNtTfFoO", 10);
        addImplicitResolver(Tag.INT, INT, "-+0123456789");
        addImplicitResolver(Tag.FLOAT, FLOAT, "-+0123456789.");
        addImplicitResolver(Tag.MERGE, MERGE, "<", 10);
        addImplicitResolver(Tag.NULL, NULL, "~nN\0", 10);
        addImplicitResolver(Tag.NULL, EMPTY, null, 10);
        addImplicitResolver(Tag.TIMESTAMP, TIMESTAMP, "0123456789", 50);
        addImplicitResolver(Tag.YAML, YAML, "!&*", 10);
    }

    public Resolver()
    {
        yamlImplicitResolvers = new HashMap();
        addImplicitResolvers();
    }

    public void addImplicitResolver(Tag tag, Pattern regexp, String first)
    {
        addImplicitResolver(tag, regexp, first, 1024);
    }

    public void addImplicitResolver(Tag tag, Pattern regexp, String first, int limit)
    {
        if(first == null)
        {
            List curr = (List)yamlImplicitResolvers.get(null);
            if(curr == null)
            {
                curr = new ArrayList();
                yamlImplicitResolvers.put(null, curr);
            }
            curr.add(new ResolverTuple(tag, regexp, limit));
        } else
        {
            char chrs[] = first.toCharArray();
            int i = 0;
            for(int j = chrs.length; i < j; i++)
            {
                Character theC = Character.valueOf(chrs[i]);
                if(theC.charValue() == 0)
                    theC = null;
                List curr = (List)yamlImplicitResolvers.get(theC);
                if(curr == null)
                {
                    curr = new ArrayList();
                    yamlImplicitResolvers.put(theC, curr);
                }
                curr.add(new ResolverTuple(tag, regexp, limit));
            }

        }
    }

    public Tag resolve(NodeId kind, String value, boolean implicit)
    {
label0:
        {
            ResolverTuple v;
            Tag tag;
            Pattern regexp;
label1:
            {
                if(kind != NodeId.scalar || !implicit)
                    break label0;
                List resolvers;
                if(value.length() == 0)
                    resolvers = (List)yamlImplicitResolvers.get(Character.valueOf('\0'));
                else
                    resolvers = (List)yamlImplicitResolvers.get(Character.valueOf(value.charAt(0)));
                if(resolvers == null)
                    break label1;
                Iterator iterator = resolvers.iterator();
                do
                {
                    if(!iterator.hasNext())
                        break label1;
                    v = (ResolverTuple)iterator.next();
                    tag = v.getTag();
                    regexp = v.getRegexp();
                } while(value.length() > v.getLimit() || !regexp.matcher(value).matches());
                return tag;
            }
            if(!yamlImplicitResolvers.containsKey(null))
                break label0;
            Iterator iterator1 = ((List)yamlImplicitResolvers.get(null)).iterator();
            do
            {
                if(!iterator1.hasNext())
                    break label0;
                v = (ResolverTuple)iterator1.next();
                tag = v.getTag();
                regexp = v.getRegexp();
            } while(value.length() > v.getLimit() || !regexp.matcher(value).matches());
            return tag;
        }
        static class _cls1
        {

            static final int $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[];

            static 
            {
                $SwitchMap$org$yaml$snakeyaml$nodes$NodeId = new int[NodeId.values().length];
                try
                {
                    $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.scalar.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.sequence.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
            }
        }

        switch(_cls1..SwitchMap.org.yaml.snakeyaml.nodes.NodeId[kind.ordinal()])
        {
        case 1: // '\001'
            return Tag.STR;

        case 2: // '\002'
            return Tag.SEQ;
        }
        return Tag.MAP;
    }

    public static final Pattern BOOL = Pattern.compile("^(?:yes|Yes|YES|no|No|NO|true|True|TRUE|false|False|FALSE|on|On|ON|off|Off|OFF)$");
    public static final Pattern FLOAT = Pattern.compile("^([-+]?(?:[0-9][0-9_]*)\\.[0-9_]*(?:[eE][-+]?[0-9]+)?|[-+]?(?:[0-9][0-9_]*)(?:[eE][-+]?[0-9]+)|[-+]?\\.[0-9_]+(?:[eE][-+]?[0-9]+)?|[-+]?[0-9][0-9_]*(?::[0-5]?[0-9])+\\.[0-9_]*|[-+]?\\.(?:inf|Inf|INF)|\\.(?:nan|NaN|NAN))$");
    public static final Pattern INT = Pattern.compile("^(?:[-+]?0b_*[0-1][0-1_]*|[-+]?0_*[0-7][0-7_]*|[-+]?(?:0|[1-9][0-9_]*)|[-+]?0x_*[0-9a-fA-F][0-9a-fA-F_]*|[-+]?[1-9][0-9_]*(?::[0-5]?[0-9])+)$");
    public static final Pattern MERGE = Pattern.compile("^(?:<<)$");
    public static final Pattern NULL = Pattern.compile("^(?:~|null|Null|NULL| )$");
    public static final Pattern EMPTY = Pattern.compile("^$");
    public static final Pattern TIMESTAMP = Pattern.compile("^(?:[0-9][0-9][0-9][0-9]-[0-9][0-9]-[0-9][0-9]|[0-9][0-9][0-9][0-9]-[0-9][0-9]?-[0-9][0-9]?(?:[Tt]|[ \t]+)[0-9][0-9]?:[0-9][0-9]:[0-9][0-9](?:\\.[0-9]*)?(?:[ \t]*(?:Z|[-+][0-9][0-9]?(?::[0-9][0-9])?))?)$");
    public static final Pattern VALUE = Pattern.compile("^(?:=)$");
    public static final Pattern YAML = Pattern.compile("^(?:!|&|\\*)$");
    protected Map yamlImplicitResolvers;

}
