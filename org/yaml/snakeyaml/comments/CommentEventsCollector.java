// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommentEventsCollector.java

package org.yaml.snakeyaml.comments;

import java.util.*;
import org.yaml.snakeyaml.events.CommentEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.Parser;

// Referenced classes of package org.yaml.snakeyaml.comments:
//            CommentLine, CommentType

public class CommentEventsCollector
{

    public transient CommentEventsCollector(final Parser parser, CommentType expectedCommentTypes[])
    {
        eventSource = new AbstractQueue() {

            public boolean offer(Event e)
            {
                throw new UnsupportedOperationException();
            }

            public Event poll()
            {
                return parser.getEvent();
            }

            public Event peek()
            {
                return parser.peekEvent();
            }

            public Iterator iterator()
            {
                throw new UnsupportedOperationException();
            }

            public int size()
            {
                throw new UnsupportedOperationException();
            }

            public volatile Object peek()
            {
                return peek();
            }

            public volatile Object poll()
            {
                return poll();
            }

            public volatile boolean offer(Object obj)
            {
                return offer((Event)obj);
            }

            final Parser val$parser;
            final CommentEventsCollector this$0;

            
            {
                this.this$0 = CommentEventsCollector.this;
                parser = parser1;
                super();
            }
        }
;
        this.expectedCommentTypes = expectedCommentTypes;
        commentLineList = new ArrayList();
    }

    public transient CommentEventsCollector(Queue eventSource, CommentType expectedCommentTypes[])
    {
        this.eventSource = eventSource;
        this.expectedCommentTypes = expectedCommentTypes;
        commentLineList = new ArrayList();
    }

    private boolean isEventExpected(Event event)
    {
        if(event == null || !event.is(org.yaml.snakeyaml.events.Event.ID.Comment))
            return false;
        CommentEvent commentEvent = (CommentEvent)event;
        CommentType acommenttype[] = expectedCommentTypes;
        int i = acommenttype.length;
        for(int j = 0; j < i; j++)
        {
            CommentType type = acommenttype[j];
            if(commentEvent.getCommentType() == type)
                return true;
        }

        return false;
    }

    public CommentEventsCollector collectEvents()
    {
        collectEvents(null);
        return this;
    }

    public Event collectEvents(Event event)
    {
        if(event != null)
            if(isEventExpected(event))
                commentLineList.add(new CommentLine((CommentEvent)event));
            else
                return event;
        for(; isEventExpected((Event)eventSource.peek()); commentLineList.add(new CommentLine((CommentEvent)eventSource.poll())));
        return null;
    }

    public Event collectEventsAndPoll(Event event)
    {
        Event nextEvent = collectEvents(event);
        return nextEvent == null ? (Event)eventSource.poll() : nextEvent;
    }

    public List consume()
    {
        List list = commentLineList;
        commentLineList = new ArrayList();
        return list;
        Exception exception;
        exception;
        commentLineList = new ArrayList();
        throw exception;
    }

    public boolean isEmpty()
    {
        return commentLineList.isEmpty();
    }

    private List commentLineList;
    private final Queue eventSource;
    private final CommentType expectedCommentTypes[];
}
