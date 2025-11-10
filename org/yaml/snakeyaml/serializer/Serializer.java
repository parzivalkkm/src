// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Serializer.java

package org.yaml.snakeyaml.serializer;

import java.io.IOException;
import java.util.*;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.comments.CommentLine;
import org.yaml.snakeyaml.emitter.Emitable;
import org.yaml.snakeyaml.events.*;
import org.yaml.snakeyaml.nodes.*;
import org.yaml.snakeyaml.resolver.Resolver;

// Referenced classes of package org.yaml.snakeyaml.serializer:
//            SerializerException, AnchorGenerator

public final class Serializer
{

    public Serializer(Emitable emitter, Resolver resolver, DumperOptions opts, Tag rootTag)
    {
        if(emitter == null)
            throw new NullPointerException("Emitter must  be provided");
        if(resolver == null)
            throw new NullPointerException("Resolver must  be provided");
        if(opts == null)
            throw new NullPointerException("DumperOptions must  be provided");
        this.emitter = emitter;
        this.resolver = resolver;
        explicitStart = opts.isExplicitStart();
        explicitEnd = opts.isExplicitEnd();
        if(opts.getVersion() != null)
            useVersion = opts.getVersion();
        useTags = opts.getTags();
        anchorGenerator = opts.getAnchorGenerator();
        closed = null;
        explicitRoot = rootTag;
    }

    public void open()
        throws IOException
    {
        if(closed == null)
        {
            emitter.emit(new StreamStartEvent(null, null));
            closed = Boolean.FALSE;
        } else
        if(Boolean.TRUE.equals(closed))
            throw new SerializerException("serializer is closed");
        else
            throw new SerializerException("serializer is already opened");
    }

    public void close()
        throws IOException
    {
        if(closed == null)
            throw new SerializerException("serializer is not opened");
        if(!Boolean.TRUE.equals(closed))
        {
            emitter.emit(new StreamEndEvent(null, null));
            closed = Boolean.TRUE;
            serializedNodes.clear();
            anchors.clear();
        }
    }

    public void serialize(Node node)
        throws IOException
    {
        if(closed == null)
            throw new SerializerException("serializer is not opened");
        if(closed.booleanValue())
            throw new SerializerException("serializer is closed");
        emitter.emit(new DocumentStartEvent(null, null, explicitStart, useVersion, useTags));
        anchorNode(node);
        if(explicitRoot != null)
            node.setTag(explicitRoot);
        serializeNode(node, null);
        emitter.emit(new DocumentEndEvent(null, null, explicitEnd));
        serializedNodes.clear();
        anchors.clear();
    }

    private void anchorNode(Node node)
    {
        if(node.getNodeId() == NodeId.anchor)
            node = ((AnchorNode)node).getRealNode();
        if(anchors.containsKey(node))
        {
            String anchor = (String)anchors.get(node);
            if(null == anchor)
            {
                anchor = anchorGenerator.nextAnchor(node);
                anchors.put(node, anchor);
            }
        } else
        {
            anchors.put(node, node.getAnchor() == null ? null : ((Object) (anchorGenerator.nextAnchor(node))));
            static class _cls1
            {

                static final int $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[];

                static 
                {
                    $SwitchMap$org$yaml$snakeyaml$nodes$NodeId = new int[NodeId.values().length];
                    try
                    {
                        $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.sequence.ordinal()] = 1;
                    }
                    catch(NoSuchFieldError nosuchfielderror) { }
                    try
                    {
                        $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.mapping.ordinal()] = 2;
                    }
                    catch(NoSuchFieldError nosuchfielderror1) { }
                    try
                    {
                        $SwitchMap$org$yaml$snakeyaml$nodes$NodeId[NodeId.scalar.ordinal()] = 3;
                    }
                    catch(NoSuchFieldError nosuchfielderror2) { }
                }
            }

            switch(_cls1..SwitchMap.org.yaml.snakeyaml.nodes.NodeId[node.getNodeId().ordinal()])
            {
            default:
                break;

            case 1: // '\001'
                SequenceNode seqNode = (SequenceNode)node;
                List list = seqNode.getValue();
                Node item;
                for(Iterator iterator = list.iterator(); iterator.hasNext(); anchorNode(item))
                    item = (Node)iterator.next();

                break;

            case 2: // '\002'
                MappingNode mnode = (MappingNode)node;
                List map = mnode.getValue();
                Node value;
                for(Iterator iterator1 = map.iterator(); iterator1.hasNext(); anchorNode(value))
                {
                    NodeTuple object = (NodeTuple)iterator1.next();
                    Node key = object.getKeyNode();
                    value = object.getValueNode();
                    anchorNode(key);
                }

                break;
            }
        }
    }

    private void serializeNode(Node node, Node parent)
        throws IOException
    {
        if(node.getNodeId() == NodeId.anchor)
            node = ((AnchorNode)node).getRealNode();
        String tAlias = (String)anchors.get(node);
        if(serializedNodes.contains(node))
        {
            emitter.emit(new AliasEvent(tAlias, null, null));
        } else
        {
            serializedNodes.add(node);
            switch(_cls1..SwitchMap.org.yaml.snakeyaml.nodes.NodeId[node.getNodeId().ordinal()])
            {
            case 3: // '\003'
                ScalarNode scalarNode = (ScalarNode)node;
                serializeComments(node.getBlockComments());
                Tag detectedTag = resolver.resolve(NodeId.scalar, scalarNode.getValue(), true);
                Tag defaultTag = resolver.resolve(NodeId.scalar, scalarNode.getValue(), false);
                ImplicitTuple tuple = new ImplicitTuple(node.getTag().equals(detectedTag), node.getTag().equals(defaultTag));
                ScalarEvent event = new ScalarEvent(tAlias, node.getTag().getValue(), tuple, scalarNode.getValue(), null, null, scalarNode.getScalarStyle());
                emitter.emit(event);
                serializeComments(node.getInLineComments());
                serializeComments(node.getEndComments());
                break;

            case 1: // '\001'
                SequenceNode seqNode = (SequenceNode)node;
                serializeComments(node.getBlockComments());
                boolean implicitS = node.getTag().equals(resolver.resolve(NodeId.sequence, null, true));
                emitter.emit(new SequenceStartEvent(tAlias, node.getTag().getValue(), implicitS, null, null, seqNode.getFlowStyle()));
                List list = seqNode.getValue();
                Node item;
                for(Iterator iterator = list.iterator(); iterator.hasNext(); serializeNode(item, node))
                    item = (Node)iterator.next();

                emitter.emit(new SequenceEndEvent(null, null));
                serializeComments(node.getInLineComments());
                serializeComments(node.getEndComments());
                break;

            default:
                serializeComments(node.getBlockComments());
                Tag implicitTag = resolver.resolve(NodeId.mapping, null, true);
                boolean implicitM = node.getTag().equals(implicitTag);
                MappingNode mnode = (MappingNode)node;
                List map = mnode.getValue();
                if(mnode.getTag() == Tag.COMMENT)
                    break;
                emitter.emit(new MappingStartEvent(tAlias, mnode.getTag().getValue(), implicitM, null, null, mnode.getFlowStyle()));
                Node value;
                for(Iterator iterator1 = map.iterator(); iterator1.hasNext(); serializeNode(value, ((Node) (mnode))))
                {
                    NodeTuple row = (NodeTuple)iterator1.next();
                    Node key = row.getKeyNode();
                    value = row.getValueNode();
                    serializeNode(key, ((Node) (mnode)));
                }

                emitter.emit(new MappingEndEvent(null, null));
                serializeComments(node.getInLineComments());
                serializeComments(node.getEndComments());
                break;
            }
        }
    }

    private void serializeComments(List comments)
        throws IOException
    {
        if(comments == null)
            return;
        CommentEvent commentEvent;
        for(Iterator iterator = comments.iterator(); iterator.hasNext(); emitter.emit(commentEvent))
        {
            CommentLine line = (CommentLine)iterator.next();
            commentEvent = new CommentEvent(line.getCommentType(), line.getValue(), line.getStartMark(), line.getEndMark());
        }

    }

    private final Emitable emitter;
    private final Resolver resolver;
    private final boolean explicitStart;
    private final boolean explicitEnd;
    private org.yaml.snakeyaml.DumperOptions.Version useVersion;
    private final Map useTags;
    private final Set serializedNodes = new HashSet();
    private final Map anchors = new HashMap();
    private final AnchorGenerator anchorGenerator;
    private Boolean closed;
    private final Tag explicitRoot;
}
