package org.nrg.xnat.util;

import java.util.ArrayList;
import java.util.List;

public class ListUtils {

    public static <X> void copyInto(List<X> from, List<X> into) {
        into.clear();
        if (from != null && !from.isEmpty()) into.addAll(from);
    }

    public static <X> List<X> copy(List<X> input) {
        final List<X> list = new ArrayList<>();
        copyInto(input, list);
        return list;
    }

}
