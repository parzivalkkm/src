// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SafeConstructor.java

package org.yaml.snakeyaml.constructor;

import java.math.BigInteger;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.yaml.snakeyaml.nodes.*;

// Referenced classes of package org.yaml.snakeyaml.constructor:
//            BaseConstructor, ConstructorException, DuplicateKeyException, AbstractConstruct, 
//            Construct

public class SafeConstructor extends BaseConstructor
{
    public static final class ConstructUndefined extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            throw new ConstructorException(null, null, (new StringBuilder()).append("could not determine a constructor for the tag ").append(node.getTag()).toString(), node.getStartMark());
        }

        public ConstructUndefined()
        {
        }
    }

    public class ConstructYamlMap
        implements Construct
    {

        public Object construct(Node node)
        {
            MappingNode mnode = (MappingNode)node;
            if(node.isTwoStepsConstruction())
                return createDefaultMap(mnode.getValue().size());
            else
                return constructMapping(mnode);
        }

        public void construct2ndStep(Node node, Object object)
        {
            if(node.isTwoStepsConstruction())
                constructMapping2ndStep((MappingNode)node, (Map)object);
            else
                throw new YAMLException((new StringBuilder()).append("Unexpected recursive mapping structure. Node: ").append(node).toString());
        }

        final SafeConstructor this$0;

        public ConstructYamlMap()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlSeq
        implements Construct
    {

        public Object construct(Node node)
        {
            SequenceNode seqNode = (SequenceNode)node;
            if(node.isTwoStepsConstruction())
                return newList(seqNode);
            else
                return constructSequence(seqNode);
        }

        public void construct2ndStep(Node node, Object data)
        {
            if(node.isTwoStepsConstruction())
                constructSequenceStep2((SequenceNode)node, (List)data);
            else
                throw new YAMLException((new StringBuilder()).append("Unexpected recursive sequence structure. Node: ").append(node).toString());
        }

        final SafeConstructor this$0;

        public ConstructYamlSeq()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlStr extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            return constructScalar((ScalarNode)node);
        }

        final SafeConstructor this$0;

        public ConstructYamlStr()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlSet
        implements Construct
    {

        public Object construct(Node node)
        {
            if(node.isTwoStepsConstruction())
                return constructedObjects.containsKey(node) ? constructedObjects.get(node) : createDefaultSet(((MappingNode)node).getValue().size());
            else
                return constructSet((MappingNode)node);
        }

        public void construct2ndStep(Node node, Object object)
        {
            if(node.isTwoStepsConstruction())
                constructSet2ndStep((MappingNode)node, (Set)object);
            else
                throw new YAMLException((new StringBuilder()).append("Unexpected recursive set structure. Node: ").append(node).toString());
        }

        final SafeConstructor this$0;

        public ConstructYamlSet()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlPairs extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            if(!(node instanceof SequenceNode))
                throw new ConstructorException("while constructing pairs", node.getStartMark(), (new StringBuilder()).append("expected a sequence, but found ").append(node.getNodeId()).toString(), node.getStartMark());
            SequenceNode snode = (SequenceNode)node;
            List pairs = new ArrayList(snode.getValue().size());
            Object key;
            Object value;
            for(Iterator iterator = snode.getValue().iterator(); iterator.hasNext(); pairs.add(((Object) (new Object[] {
        key, value
    }))))
            {
                Node subnode = (Node)iterator.next();
                if(!(subnode instanceof MappingNode))
                    throw new ConstructorException("while constructingpairs", node.getStartMark(), (new StringBuilder()).append("expected a mapping of length 1, but found ").append(subnode.getNodeId()).toString(), subnode.getStartMark());
                MappingNode mnode = (MappingNode)subnode;
                if(mnode.getValue().size() != 1)
                    throw new ConstructorException("while constructing pairs", node.getStartMark(), (new StringBuilder()).append("expected a single mapping item, but found ").append(mnode.getValue().size()).append(" items").toString(), mnode.getStartMark());
                Node keyNode = ((NodeTuple)mnode.getValue().get(0)).getKeyNode();
                Node valueNode = ((NodeTuple)mnode.getValue().get(0)).getValueNode();
                key = constructObject(keyNode);
                value = constructObject(valueNode);
            }

            return pairs;
        }

        final SafeConstructor this$0;

        public ConstructYamlPairs()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlOmap extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            Map omap = new LinkedHashMap();
            if(!(node instanceof SequenceNode))
                throw new ConstructorException("while constructing an ordered map", node.getStartMark(), (new StringBuilder()).append("expected a sequence, but found ").append(node.getNodeId()).toString(), node.getStartMark());
            SequenceNode snode = (SequenceNode)node;
            Object key;
            Object value;
            for(Iterator iterator = snode.getValue().iterator(); iterator.hasNext(); omap.put(key, value))
            {
                Node subnode = (Node)iterator.next();
                if(!(subnode instanceof MappingNode))
                    throw new ConstructorException("while constructing an ordered map", node.getStartMark(), (new StringBuilder()).append("expected a mapping of length 1, but found ").append(subnode.getNodeId()).toString(), subnode.getStartMark());
                MappingNode mnode = (MappingNode)subnode;
                if(mnode.getValue().size() != 1)
                    throw new ConstructorException("while constructing an ordered map", node.getStartMark(), (new StringBuilder()).append("expected a single mapping item, but found ").append(mnode.getValue().size()).append(" items").toString(), mnode.getStartMark());
                Node keyNode = ((NodeTuple)mnode.getValue().get(0)).getKeyNode();
                Node valueNode = ((NodeTuple)mnode.getValue().get(0)).getValueNode();
                key = constructObject(keyNode);
                value = constructObject(valueNode);
            }

            return omap;
        }

        final SafeConstructor this$0;

        public ConstructYamlOmap()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public static class ConstructYamlTimestamp extends AbstractConstruct
    {

        public Calendar getCalendar()
        {
            return calendar;
        }

        public Object construct(Node node)
        {
            ScalarNode scalar = (ScalarNode)node;
            String nodeValue = scalar.getValue();
            Matcher match = SafeConstructor.YMD_REGEXP.matcher(nodeValue);
            String year_s;
            String month_s;
            String day_s;
            if(match.matches())
            {
                year_s = match.group(1);
                month_s = match.group(2);
                day_s = match.group(3);
                calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                calendar.clear();
                calendar.set(1, Integer.parseInt(year_s));
                calendar.set(2, Integer.parseInt(month_s) - 1);
                calendar.set(5, Integer.parseInt(day_s));
                return calendar.getTime();
            }
            match = SafeConstructor.TIMESTAMP_REGEXP.matcher(nodeValue);
            if(!match.matches())
                throw new YAMLException((new StringBuilder()).append("Unexpected timestamp: ").append(nodeValue).toString());
            year_s = match.group(1);
            month_s = match.group(2);
            day_s = match.group(3);
            String hour_s = match.group(4);
            String min_s = match.group(5);
            String seconds = match.group(6);
            String millis = match.group(7);
            if(millis != null)
                seconds = (new StringBuilder()).append(seconds).append(".").append(millis).toString();
            double fractions = Double.parseDouble(seconds);
            int sec_s = (int)Math.round(Math.floor(fractions));
            int usec = (int)Math.round((fractions - (double)sec_s) * 1000D);
            String timezoneh_s = match.group(8);
            String timezonem_s = match.group(9);
            TimeZone timeZone;
            if(timezoneh_s != null)
            {
                String time = timezonem_s == null ? "00" : (new StringBuilder()).append(":").append(timezonem_s).toString();
                timeZone = TimeZone.getTimeZone((new StringBuilder()).append("GMT").append(timezoneh_s).append(time).toString());
            } else
            {
                timeZone = TimeZone.getTimeZone("UTC");
            }
            calendar = Calendar.getInstance(timeZone);
            calendar.set(1, Integer.parseInt(year_s));
            calendar.set(2, Integer.parseInt(month_s) - 1);
            calendar.set(5, Integer.parseInt(day_s));
            calendar.set(11, Integer.parseInt(hour_s));
            calendar.set(12, Integer.parseInt(min_s));
            calendar.set(13, sec_s);
            calendar.set(14, usec);
            return calendar.getTime();
        }

        private Calendar calendar;

        public ConstructYamlTimestamp()
        {
        }
    }

    public class ConstructYamlBinary extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            String noWhiteSpaces = constructScalar((ScalarNode)node).replaceAll("\\s", "");
            byte decoded[] = Base64Coder.decode(noWhiteSpaces.toCharArray());
            return decoded;
        }

        final SafeConstructor this$0;

        public ConstructYamlBinary()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlFloat extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            String value = constructScalar((ScalarNode)node).replaceAll("_", "");
            if(value.isEmpty())
                throw new ConstructorException("while constructing a float", node.getStartMark(), "found empty value", node.getStartMark());
            int sign = 1;
            char first = value.charAt(0);
            if(first == '-')
            {
                sign = -1;
                value = value.substring(1);
            } else
            if(first == '+')
                value = value.substring(1);
            String valLower = value.toLowerCase();
            if(".inf".equals(valLower))
                return Double.valueOf(sign != -1 ? (1.0D / 0.0D) : (-1.0D / 0.0D));
            if(".nan".equals(valLower))
                return Double.valueOf((0.0D / 0.0D));
            if(value.indexOf(':') != -1)
            {
                String digits[] = value.split(":");
                int bes = 1;
                double val = 0.0D;
                int i = 0;
                for(int j = digits.length; i < j; i++)
                {
                    val += Double.parseDouble(digits[j - i - 1]) * (double)bes;
                    bes *= 60;
                }

                return Double.valueOf((double)sign * val);
            } else
            {
                Double d = Double.valueOf(value);
                return Double.valueOf(d.doubleValue() * (double)sign);
            }
        }

        final SafeConstructor this$0;

        public ConstructYamlFloat()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlInt extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            String value = constructScalar((ScalarNode)node).replaceAll("_", "");
            if(value.isEmpty())
                throw new ConstructorException("while constructing an int", node.getStartMark(), "found empty value", node.getStartMark());
            int sign = 1;
            char first = value.charAt(0);
            if(first == '-')
            {
                sign = -1;
                value = value.substring(1);
            } else
            if(first == '+')
                value = value.substring(1);
            int base = 10;
            if("0".equals(value))
                return Integer.valueOf(0);
            if(value.startsWith("0b"))
            {
                value = value.substring(2);
                base = 2;
            } else
            if(value.startsWith("0x"))
            {
                value = value.substring(2);
                base = 16;
            } else
            if(value.startsWith("0"))
            {
                value = value.substring(1);
                base = 8;
            } else
            if(value.indexOf(':') != -1)
            {
                String digits[] = value.split(":");
                int bes = 1;
                int val = 0;
                int i = 0;
                for(int j = digits.length; i < j; i++)
                {
                    val = (int)((long)val + Long.parseLong(digits[j - i - 1]) * (long)bes);
                    bes *= 60;
                }

                return createNumber(sign, String.valueOf(val), 10);
            } else
            {
                return createNumber(sign, value, 10);
            }
            return createNumber(sign, value, base);
        }

        final SafeConstructor this$0;

        public ConstructYamlInt()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlBool extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            String val = constructScalar((ScalarNode)node);
            return SafeConstructor.BOOL_VALUES.get(val.toLowerCase());
        }

        final SafeConstructor this$0;

        public ConstructYamlBool()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }

    public class ConstructYamlNull extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            if(node != null)
                constructScalar((ScalarNode)node);
            return null;
        }

        final SafeConstructor this$0;

        public ConstructYamlNull()
        {
            this.this$0 = SafeConstructor.this;
            super();
        }
    }


    public SafeConstructor(LoaderOptions loaderOptions)
    {
        super(loaderOptions);
        yamlConstructors.put(Tag.NULL, new ConstructYamlNull());
        yamlConstructors.put(Tag.BOOL, new ConstructYamlBool());
        yamlConstructors.put(Tag.INT, new ConstructYamlInt());
        yamlConstructors.put(Tag.FLOAT, new ConstructYamlFloat());
        yamlConstructors.put(Tag.BINARY, new ConstructYamlBinary());
        yamlConstructors.put(Tag.TIMESTAMP, new ConstructYamlTimestamp());
        yamlConstructors.put(Tag.OMAP, new ConstructYamlOmap());
        yamlConstructors.put(Tag.PAIRS, new ConstructYamlPairs());
        yamlConstructors.put(Tag.SET, new ConstructYamlSet());
        yamlConstructors.put(Tag.STR, new ConstructYamlStr());
        yamlConstructors.put(Tag.SEQ, new ConstructYamlSeq());
        yamlConstructors.put(Tag.MAP, new ConstructYamlMap());
        yamlConstructors.put(null, undefinedConstructor);
        yamlClassConstructors.put(NodeId.scalar, undefinedConstructor);
        yamlClassConstructors.put(NodeId.sequence, undefinedConstructor);
        yamlClassConstructors.put(NodeId.mapping, undefinedConstructor);
    }

    protected void flattenMapping(MappingNode node)
    {
        flattenMapping(node, false);
    }

    protected void flattenMapping(MappingNode node, boolean forceStringKeys)
    {
        processDuplicateKeys(node, forceStringKeys);
        if(node.isMerged())
            node.setValue(mergeNode(node, true, new HashMap(), new ArrayList(), forceStringKeys));
    }

    protected void processDuplicateKeys(MappingNode node)
    {
        processDuplicateKeys(node, false);
    }

    protected void processDuplicateKeys(MappingNode node, boolean forceStringKeys)
    {
        List nodeValue = node.getValue();
        Map keys = new HashMap(nodeValue.size());
        TreeSet toRemove = new TreeSet();
        int i = 0;
        for(Iterator iterator = nodeValue.iterator(); iterator.hasNext(); i++)
        {
            NodeTuple tuple = (NodeTuple)iterator.next();
            Node keyNode = tuple.getKeyNode();
            if(keyNode.getTag().equals(Tag.MERGE))
                continue;
            if(forceStringKeys)
                if(keyNode instanceof ScalarNode)
                {
                    keyNode.setType(java/lang/String);
                    keyNode.setTag(Tag.STR);
                } else
                {
                    throw new YAMLException((new StringBuilder()).append("Keys must be scalars but found: ").append(keyNode).toString());
                }
            Object key = constructObject(keyNode);
            if(key != null && !forceStringKeys && keyNode.isTwoStepsConstruction())
            {
                if(!loadingConfig.getAllowRecursiveKeys())
                    throw new YAMLException("Recursive key for mapping is detected but it is not configured to be allowed.");
                try
                {
                    key.hashCode();
                }
                catch(Exception e)
                {
                    throw new ConstructorException("while constructing a mapping", node.getStartMark(), (new StringBuilder()).append("found unacceptable key ").append(key).toString(), tuple.getKeyNode().getStartMark(), e);
                }
            }
            Integer prevIndex = (Integer)keys.put(key, Integer.valueOf(i));
            if(prevIndex == null)
                continue;
            if(!isAllowDuplicateKeys())
                throw new DuplicateKeyException(node.getStartMark(), key, tuple.getKeyNode().getStartMark());
            toRemove.add(prevIndex);
        }

        for(Iterator indices2remove = toRemove.descendingIterator(); indices2remove.hasNext(); nodeValue.remove(((Integer)indices2remove.next()).intValue()));
    }

    private List mergeNode(MappingNode node, boolean isPreffered, Map key2index, List values, boolean forceStringKeys)
    {
        Iterator iter = node.getValue().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            NodeTuple nodeTuple = (NodeTuple)iter.next();
            Node keyNode = nodeTuple.getKeyNode();
            Node valueNode = nodeTuple.getValueNode();
            if(keyNode.getTag().equals(Tag.MERGE))
            {
                iter.remove();
                static class _cls1
                {

                    static final int $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[];

                    static 
                    {
                        $SwitchMap$org$yaml$snakeyaml$nodes$NodeId = new int[NodeId.values().length];
                        try
                        {
                            $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.mapping.ordinal()] = 1;
                        }
                        catch(NoSuchFieldError nosuchfielderror) { }
                        try
                        {
                            $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.sequence.ordinal()] = 2;
                        }
                        catch(NoSuchFieldError nosuchfielderror1) { }
                    }
                }

                switch(_cls1..SwitchMap.org.yaml.snakeyaml.nodes.NodeId[valueNode.getNodeId().ordinal()])
                {
                case 1: // '\001'
                    MappingNode mn = (MappingNode)valueNode;
                    mergeNode(mn, false, key2index, values, forceStringKeys);
                    break;

                case 2: // '\002'
                    SequenceNode sn = (SequenceNode)valueNode;
                    List vals = sn.getValue();
                    Iterator iterator = vals.iterator();
                    while(iterator.hasNext()) 
                    {
                        Node subnode = (Node)iterator.next();
                        if(!(subnode instanceof MappingNode))
                            throw new ConstructorException("while constructing a mapping", node.getStartMark(), (new StringBuilder()).append("expected a mapping for merging, but found ").append(subnode.getNodeId()).toString(), subnode.getStartMark());
                        MappingNode mnode = (MappingNode)subnode;
                        mergeNode(mnode, false, key2index, values, forceStringKeys);
                    }
                    break;

                default:
                    throw new ConstructorException("while constructing a mapping", node.getStartMark(), (new StringBuilder()).append("expected a mapping or list of mappings for merging, but found ").append(valueNode.getNodeId()).toString(), valueNode.getStartMark());
                }
            } else
            {
                if(forceStringKeys)
                    if(keyNode instanceof ScalarNode)
                    {
                        keyNode.setType(java/lang/String);
                        keyNode.setTag(Tag.STR);
                    } else
                    {
                        throw new YAMLException((new StringBuilder()).append("Keys must be scalars but found: ").append(keyNode).toString());
                    }
                Object key = constructObject(keyNode);
                if(!key2index.containsKey(key))
                {
                    values.add(nodeTuple);
                    key2index.put(key, Integer.valueOf(values.size() - 1));
                } else
                if(isPreffered)
                    values.set(((Integer)key2index.get(key)).intValue(), nodeTuple);
            }
        } while(true);
        return values;
    }

    protected void constructMapping2ndStep(MappingNode node, Map mapping)
    {
        flattenMapping(node);
        super.constructMapping2ndStep(node, mapping);
    }

    protected void constructSet2ndStep(MappingNode node, Set set)
    {
        flattenMapping(node);
        super.constructSet2ndStep(node, set);
    }

    private static int maxLen(int max, int radix)
    {
        return Integer.toString(max, radix).length();
    }

    private static int maxLen(long max, int radix)
    {
        return Long.toString(max, radix).length();
    }

    private Number createNumber(int sign, String number, int radix)
    {
        int len = number == null ? 0 : number.length();
        if(sign < 0)
            number = (new StringBuilder()).append("-").append(number).toString();
        int maxArr[] = radix >= RADIX_MAX.length ? null : RADIX_MAX[radix];
        if(maxArr != null)
        {
            boolean gtInt = len > maxArr[0];
            if(gtInt)
                if(len > maxArr[1])
                    return new BigInteger(number, radix);
                else
                    return createLongOrBigInteger(number, radix);
        }
        Number result;
        try
        {
            result = Integer.valueOf(number, radix);
        }
        catch(NumberFormatException e)
        {
            result = createLongOrBigInteger(number, radix);
        }
        return result;
    }

    protected static Number createLongOrBigInteger(String number, int radix)
    {
        try
        {
            return Long.valueOf(number, radix);
        }
        catch(NumberFormatException e1)
        {
            return new BigInteger(number, radix);
        }
    }

    public static final ConstructUndefined undefinedConstructor = new ConstructUndefined();
    private static final Map BOOL_VALUES;
    private static final int RADIX_MAX[][];
    private static final Pattern TIMESTAMP_REGEXP = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)(?:(?:[Tt]|[ \t]+)([0-9][0-9]?):([0-9][0-9]):([0-9][0-9])(?:\\.([0-9]*))?(?:[ \t]*(?:Z|([-+][0-9][0-9]?)(?::([0-9][0-9])?)?))?)?$");
    private static final Pattern YMD_REGEXP = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)$");

    static 
    {
        BOOL_VALUES = new HashMap();
        BOOL_VALUES.put("yes", Boolean.TRUE);
        BOOL_VALUES.put("no", Boolean.FALSE);
        BOOL_VALUES.put("true", Boolean.TRUE);
        BOOL_VALUES.put("false", Boolean.FALSE);
        BOOL_VALUES.put("on", Boolean.TRUE);
        BOOL_VALUES.put("off", Boolean.FALSE);
        RADIX_MAX = new int[17][2];
        int radixList[] = {
            2, 8, 10, 16
        };
        int ai[] = radixList;
        int i = ai.length;
        for(int j = 0; j < i; j++)
        {
            int radix = ai[j];
            RADIX_MAX[radix] = (new int[] {
                maxLen(0x7fffffff, radix), maxLen(0x7fffffffffffffffL, radix)
            });
        }

    }




}
