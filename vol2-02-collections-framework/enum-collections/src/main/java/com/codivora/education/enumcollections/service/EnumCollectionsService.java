package com.codivora.education.enumcollections.service;

import com.codivora.education.enumcollections.dto.EnumCollectionsView;
import com.codivora.education.enumcollections.entity.OrderState;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EnumCollectionsService {
  public EnumCollectionsView demonstrate() {
    EnumMap<OrderState, EnumSet<OrderState>> transitions = new EnumMap<>(OrderState.class);
    transitions.put(OrderState.CREATED, EnumSet.of(OrderState.PAID, OrderState.CANCELLED));
    transitions.put(OrderState.PAID, EnumSet.of(OrderState.SHIPPED, OrderState.CANCELLED));
    transitions.put(OrderState.SHIPPED, EnumSet.of(OrderState.DELIVERED));
    transitions.put(OrderState.DELIVERED, EnumSet.noneOf(OrderState.class));
    transitions.put(OrderState.CANCELLED, EnumSet.noneOf(OrderState.class));

    Map<String, List<String>> view = new LinkedHashMap<>();
    transitions.forEach(
        (state, allowed) -> view.put(state.name(), allowed.stream().map(Enum::name).toList()));

    EnumSet<OrderState> terminal = EnumSet.of(OrderState.DELIVERED, OrderState.CANCELLED);
    return new EnumCollectionsView(
        view,
        terminal.stream().map(Enum::name).toList(),
        transitions.get(OrderState.CREATED).contains(OrderState.PAID),
        transitions.get(OrderState.DELIVERED).contains(OrderState.PAID),
        List.of(
            "EnumMap stores values by enum ordinal without general-purpose hashing",
            "EnumSet represents enum membership compactly",
            "specialized enum collections reject null keys and preserve enum declaration order"));
  }
}
