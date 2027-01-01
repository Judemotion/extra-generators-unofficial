package net.fabricmc.fabric.api.event; public abstract class Event<T> { public abstract void register(T t); public final T invoker(){return null;} }
