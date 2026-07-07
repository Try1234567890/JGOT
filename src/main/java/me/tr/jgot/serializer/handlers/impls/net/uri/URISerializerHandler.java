package me.tr.jgot.serializer.handlers.impls.net.uri;

import me.tr.jgot.annotations.translators.handlers.include.URIComponents;
import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.net.URI;

public class URISerializerHandler extends SerializerHandler<URI, String> {

    private URISerializerHandler(SerializerTask<URI, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        URI uri = getObject();
        StringBuilder sb = new StringBuilder();
        URIComponents.URIComponent[] components = getComponents();
        schema(uri, sb, components);
        host(uri, sb, components);
        port(uri, sb, components);
        path(uri, sb, components);
        query(uri, sb, components);
        anchor(uri, sb, components);
        complete(sb.toString());
    }

    private URIComponents.URIComponent[] getComponents() {
        return getSource().getAssignableAnnotation(URIComponents.class)
                .map(URIComponents::components)
                .orElse(new URIComponents.URIComponent[]{URIComponents.URIComponent.ALL});
    }

    private void schema(URI uri, StringBuilder sb, URIComponents.URIComponent[] components) {
        boolean include = (URIComponents.URIComponent.SCHEMA.isInside(components)
                || URIComponents.URIComponent.ALL.isInside(components)) && uri.getScheme() != null;
        if (include) sb.append(uri.getScheme()).append("://");
    }

    private void host(URI uri, StringBuilder sb, URIComponents.URIComponent[] components) {
        boolean include = (URIComponents.URIComponent.HOST.isInside(components)
                || URIComponents.URIComponent.ALL.isInside(components)) && uri.getHost() != null;
        if (include) sb.append(uri.getHost());
    }

    private void port(URI uri, StringBuilder sb, URIComponents.URIComponent[] components) {
        boolean include = (URIComponents.URIComponent.PORT.isInside(components)
                || URIComponents.URIComponent.ALL.isInside(components)) && uri.getPort() != -1;
        if (include) sb.append(':').append(uri.getPort());
    }

    private void path(URI uri, StringBuilder sb, URIComponents.URIComponent[] components) {
        boolean include = (URIComponents.URIComponent.PATH.isInside(components)
                || URIComponents.URIComponent.ALL.isInside(components)) && uri.getPath() != null;
        if (include) sb.append(uri.getPath());
    }

    private void query(URI uri, StringBuilder sb, URIComponents.URIComponent[] components) {
        boolean include = (URIComponents.URIComponent.QUERY.isInside(components)
                || URIComponents.URIComponent.ALL.isInside(components)) && uri.getQuery() != null;
        if (include) sb.append('?').append(uri.getQuery());
    }

    private void anchor(URI uri, StringBuilder sb, URIComponents.URIComponent[] components) {
        boolean include = (URIComponents.URIComponent.FRAGMENT.isInside(components)
                || URIComponents.URIComponent.ALL.isInside(components)) && uri.getFragment() != null;
        if (include) sb.append('#').append(uri.getFragment());
    }

    @Override
    public URISerializerHandlerFacade getFacade() {
        return URISerializerHandlerFacade.getInstance();
    }


    public static class URISerializerHandlerFacade implements SerializerHandlerFacade<URI, String> {
        private URISerializerHandlerFacade() {
        }

        private record Holder() {
            private static final URISerializerHandlerFacade INSTANCE = new URISerializerHandlerFacade();
        }

        public static URISerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<URI, String> newHandler(SerializerTask<URI, String> task) {
            return new URISerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<URI, String> task) {
            return true;
        }

        @Override
        public Scope getScope() {
            return Scope.TRANSFORMATION;
        }

        @Override
        public int priority() {
            return SerializerHandlerFacade.super.priority();
        }
    }
}