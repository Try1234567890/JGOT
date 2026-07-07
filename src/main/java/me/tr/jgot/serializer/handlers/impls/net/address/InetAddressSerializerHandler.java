package me.tr.jgot.serializer.handlers.impls.net.address;

import me.tr.jgot.serializer.SerializerTask;
import me.tr.jgot.serializer.handlers.SerializerHandler;
import me.tr.jgot.serializer.handlers.SerializerHandlerFacade;
import me.tr.jgot.translator.handlers.scopes.Scope;

import java.net.InetAddress;

public class InetAddressSerializerHandler extends SerializerHandler<InetAddress, String> {

    private InetAddressSerializerHandler(SerializerTask<InetAddress, String> task) {
        super(task);
    }


    @Override
    public void handle() {
        String address = getObject().getHostAddress();
        complete(address);
    }

    @Override
    public InetAddressSerializerHandlerFacade getFacade() {
        return InetAddressSerializerHandlerFacade.getInstance();
    }


    public static class InetAddressSerializerHandlerFacade implements SerializerHandlerFacade<InetAddress, String> {
        private InetAddressSerializerHandlerFacade() {
        }

        private record Holder() {
            private static final InetAddressSerializerHandlerFacade INSTANCE = new InetAddressSerializerHandlerFacade();
        }

        public static InetAddressSerializerHandlerFacade getInstance() {
            return Holder.INSTANCE;
        }

        @Override
        public SerializerHandler<InetAddress, String> newHandler(SerializerTask<InetAddress, String> task) {
            return new InetAddressSerializerHandler(task);
        }

        @Override
        public boolean canHandle(SerializerTask<InetAddress, String> task) {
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