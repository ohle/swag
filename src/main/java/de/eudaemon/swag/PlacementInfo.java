package de.eudaemon.swag;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import java.util.StringJoiner;

import java.io.Serializable;

public class PlacementInfo implements Serializable {

    static final long serialVersionUID = 1L;
    public final Object constraints;
    public final Object index;
    public final StackTraceElement[] stackTrace;

    public PlacementInfo(Object constraints_, int index_, StackTraceElement[] stackTrace_) {
        Object clonedConstraints = tryClone(constraints_);
        constraints = clonedConstraints == null ? constraints_ : clonedConstraints;
        index = index_;
        stackTrace = stackTrace_;
    }

    private static Object tryClone(Object o) {
        if (o instanceof Cloneable) {
            try {
                Method clone = o.getClass().getMethod("clone");
                return clone.invoke(o);
            } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException e_) {
                return null;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder trace = new StringBuilder();
        trace.append(stackTrace[0]);
        for (int i = 1; i < stackTrace.length; i++) {
            trace.append("    " + stackTrace[i]);
        }
        return new StringJoiner(", ", PlacementInfo.class.getSimpleName() + "[", "]")
                .add("constraints=" + constraints)
                .add("index=" + index)
                .add("stackTrace:" + trace)
                .toString();
    }
}
