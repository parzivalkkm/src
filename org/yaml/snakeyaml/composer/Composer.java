// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Composer.java

package org.yaml.snakeyaml.composer;

import java.util.*;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.comments.*;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.*;
import org.yaml.snakeyaml.inspector.TagInspector;
import org.yaml.snakeyaml.nodes.*;
import org.yaml.snakeyaml.parser.Parser;
import org.yaml.snakeyaml.resolver.Resolver;

// Referenced classes of package org.yaml.snakeyaml.composer:
//            ComposerException

public class Composer
{

    public Composer(Parser parser, Resolver resolver, LoaderOptions loadingConfig)
    {
        nonScalarAliasesCount = 0;
        nestingDepth = 0;
        if(parser == null)
            throw new NullPointerException("Parser must be provided");
        if(resolver == null)
            throw new NullPointerException("Resolver must be provided");
        if(loadingConfig == null)
        {
            throw new NullPointerException("LoaderOptions must be provided");
        } else
        {
            this.parser = parser;
            this.resolver = resolver;
            anchors = new HashMap();
            recursiveNodes = new HashSet();
            this.loadingConfig = loadingConfig;
            blockCommentsCollector = new CommentEventsCollector(parser, new CommentType[] {
                CommentType.BLANK_LINE, CommentType.BLOCK
            });
            inlineCommentsCollector = new CommentEventsCollector(parser, new CommentType[] {
                CommentType.IN_LINE
            });
            nestingDepthLimit = loadingConfig.getNestingDepthLimit();
            return;
        }
    }

    public boolean checkNode()
    {
        if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.StreamStart))
            parser.getEvent();
        return !parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.StreamEnd);
    }

    public Node getNode()
    {
        blockCommentsCollector.collectEvents();
        if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.StreamEnd))
        {
            List commentLines = blockCommentsCollector.consume();
            Mark startMark = ((CommentLine)commentLines.get(0)).getStartMark();
            List children = Collections.emptyList();
            Node node = new MappingNode(Tag.COMMENT, false, children, startMark, null, org.yaml.snakeyaml.DumperOptions.FlowStyle.BLOCK);
            node.setBlockComments(commentLines);
            return node;
        }
        parser.getEvent();
        Node node = composeNode(null);
        blockCommentsCollector.collectEvents();
        if(!blockCommentsCollector.isEmpty())
            node.setEndComments(blockCommentsCollector.consume());
        parser.getEvent();
        anchors.clear();
        recursiveNodes.clear();
        return node;
    }

    public Node getSingleNode()
    {
        parser.getEvent();
        Node document = null;
        if(!parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.StreamEnd))
            document = getNode();
        if(!parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.StreamEnd))
        {
            Event event = parser.getEvent();
            Mark contextMark = document == null ? null : document.getStartMark();
            throw new ComposerException("expected a single document in the stream", contextMark, "but found another document", event.getStartMark());
        } else
        {
            parser.getEvent();
            return document;
        }
    }

    private Node composeNode(Node parent)
    {
        blockCommentsCollector.collectEvents();
        if(parent != null)
            recursiveNodes.add(parent);
        Node node;
        if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.Alias))
        {
            AliasEvent event = (AliasEvent)parser.getEvent();
            String anchor = event.getAnchor();
            if(!anchors.containsKey(anchor))
                throw new ComposerException(null, null, (new StringBuilder()).append("found undefined alias ").append(anchor).toString(), event.getStartMark());
            node = (Node)anchors.get(anchor);
            if(!(node instanceof ScalarNode))
            {
                nonScalarAliasesCount++;
                if(nonScalarAliasesCount > loadingConfig.getMaxAliasesForCollections())
                    throw new YAMLException((new StringBuilder()).append("Number of aliases for non-scalar nodes exceeds the specified max=").append(loadingConfig.getMaxAliasesForCollections()).toString());
            }
            if(recursiveNodes.remove(node))
                node.setTwoStepsConstruction(true);
            blockCommentsCollector.consume();
            inlineCommentsCollector.collectEvents().consume();
        } else
        {
            NodeEvent event = (NodeEvent)parser.peekEvent();
            String anchor = event.getAnchor();
            increaseNestingDepth();
            if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.Scalar))
                node = composeScalarNode(anchor, blockCommentsCollector.consume());
            else
            if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.SequenceStart))
                node = composeSequenceNode(anchor);
            else
                node = composeMappingNode(anchor);
            decreaseNestingDepth();
        }
        recursiveNodes.remove(parent);
        return node;
    }

    protected Node composeScalarNode(String anchor, List blockComments)
    {
        ScalarEvent ev = (ScalarEvent)parser.getEvent();
        String tag = ev.getTag();
        boolean resolved = false;
        Tag nodeTag;
        if(tag == null || tag.equals("!"))
        {
            nodeTag = resolver.resolve(NodeId.scalar, ev.getValue(), ev.getImplicit().canOmitTagInPlainScalar());
            resolved = true;
        } else
        {
            nodeTag = new Tag(tag);
            if(nodeTag.isCustomGlobal() && !loadingConfig.getTagInspector().isGlobalTagAllowed(nodeTag))
                throw new ComposerException(null, null, (new StringBuilder()).append("Global tag is not allowed: ").append(tag).toString(), ev.getStartMark());
        }
        Node node = new ScalarNode(nodeTag, resolved, ev.getValue(), ev.getStartMark(), ev.getEndMark(), ev.getScalarStyle());
        if(anchor != null)
        {
            node.setAnchor(anchor);
            anchors.put(anchor, node);
        }
        node.setBlockComments(blockComments);
        node.setInLineComments(inlineCommentsCollector.collectEvents().consume());
        return node;
    }

    protected Node composeSequenceNode(String anchor)
    {
        SequenceStartEvent startEvent = (SequenceStartEvent)parser.getEvent();
        String tag = startEvent.getTag();
        boolean resolved = false;
        Tag nodeTag;
        if(tag == null || tag.equals("!"))
        {
            nodeTag = resolver.resolve(NodeId.sequence, null, startEvent.getImplicit());
            resolved = true;
        } else
        {
            nodeTag = new Tag(tag);
            if(nodeTag.isCustomGlobal() && !loadingConfig.getTagInspector().isGlobalTagAllowed(nodeTag))
                throw new ComposerException(null, null, (new StringBuilder()).append("Global tag is not allowed: ").append(tag).toString(), startEvent.getStartMark());
        }
        ArrayList children = new ArrayList();
        SequenceNode node = new SequenceNode(nodeTag, resolved, children, startEvent.getStartMark(), null, startEvent.getFlowStyle());
        if(startEvent.isFlow())
            node.setBlockComments(blockCommentsCollector.consume());
        if(anchor != null)
        {
            node.setAnchor(anchor);
            anchors.put(anchor, node);
        }
        do
        {
            if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.SequenceEnd))
                break;
            blockCommentsCollector.collectEvents();
            if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.SequenceEnd))
                break;
            children.add(composeNode(node));
        } while(true);
        if(startEvent.isFlow())
            node.setInLineComments(inlineCommentsCollector.collectEvents().consume());
        Event endEvent = parser.getEvent();
        node.setEndMark(endEvent.getEndMark());
        inlineCommentsCollector.collectEvents();
        if(!inlineCommentsCollector.isEmpty())
            node.setInLineComments(inlineCommentsCollector.consume());
        return node;
    }

    protected Node composeMappingNode(String anchor)
    {
        MappingStartEvent startEvent = (MappingStartEvent)parser.getEvent();
        String tag = startEvent.getTag();
        boolean resolved = false;
        Tag nodeTag;
        if(tag == null || tag.equals("!"))
        {
            nodeTag = resolver.resolve(NodeId.mapping, null, startEvent.getImplicit());
            resolved = true;
        } else
        {
            nodeTag = new Tag(tag);
            if(nodeTag.isCustomGlobal() && !loadingConfig.getTagInspector().isGlobalTagAllowed(nodeTag))
                throw new ComposerException(null, null, (new StringBuilder()).append("Global tag is not allowed: ").append(tag).toString(), startEvent.getStartMark());
        }
        List children = new ArrayList();
        MappingNode node = new MappingNode(nodeTag, resolved, children, startEvent.getStartMark(), null, startEvent.getFlowStyle());
        if(startEvent.isFlow())
            node.setBlockComments(blockCommentsCollector.consume());
        if(anchor != null)
        {
            node.setAnchor(anchor);
            anchors.put(anchor, node);
        }
        do
        {
            if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.MappingEnd))
                break;
            blockCommentsCollector.collectEvents();
            if(parser.checkEvent(org.yaml.snakeyaml.events.Event.ID.MappingEnd))
                break;
            composeMappingChildren(children, node);
        } while(true);
        if(startEvent.isFlow())
            node.setInLineComments(inlineCommentsCollector.collectEvents().consume());
        Event endEvent = parser.getEvent();
        node.setEndMark(endEvent.getEndMark());
        inlineCommentsCollector.collectEvents();
        if(!inlineCommentsCollector.isEmpty())
            node.setInLineComments(inlineCommentsCollector.consume());
        return node;
    }

    protected void composeMappingChildren(List children, MappingNode node)
    {
        Node itemKey = composeKeyNode(node);
        if(itemKey.getTag().equals(Tag.MERGE))
            node.setMerged(true);
        Node itemValue = composeValueNode(node);
        children.add(new NodeTuple(itemKey, itemValue));
    }

    protected Node composeKeyNode(MappingNode node)
    {
        return composeNode(node);
    }

    protected Node composeValueNode(MappingNode node)
    {
        return composeNode(node);
    }

    private void increaseNestingDepth()
    {
        if(nestingDepth > nestingDepthLimit)
        {
            throw new YAMLException((new StringBuilder()).append("Nesting Depth exceeded max ").append(nestingDepthLimit).toString());
        } else
        {
            nestingDepth++;
            return;
        }
    }

    private void decreaseNestingDepth()
    {
        if(nestingDepth > 0)
            nestingDepth--;
        else
            throw new YAMLException("Nesting Depth cannot be negative");
    }

    protected final Parser parser;
    private final Resolver resolver;
    private final Map anchors;
    private final Set recursiveNodes;
    private int nonScalarAliasesCount;
    private final LoaderOptions loadingConfig;
    private final CommentEventsCollector blockCommentsCollector;
    private final CommentEventsCollector inlineCommentsCollector;
    private int nestingDepth;
    private final int nestingDepthLimit;
}
