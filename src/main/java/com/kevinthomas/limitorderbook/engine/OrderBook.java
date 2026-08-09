package com.kevinthomas.limitorderbook.engine;

import com.kevinthomas.limitorderbook.model.Fill;
import com.kevinthomas.limitorderbook.model.Order;
import com.kevinthomas.limitorderbook.model.OrderSide;
import com.kevinthomas.limitorderbook.model.OrderType;
import com.sun.source.tree.Tree;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
@Component
public class OrderBook {
    private TreeMap<BigDecimal, Queue<Order>> buyOrders;
    private TreeMap<BigDecimal, Queue<Order>> sellOrders;

    public OrderBook() {
        this.buyOrders = new TreeMap<>(Comparator.reverseOrder());
        this.sellOrders = new TreeMap<>(Comparator.naturalOrder());
    }

    public void addOrder(Order o){
        if (o.getOrderSide() == OrderSide.BUY){
            this.buyOrders.computeIfAbsent(o.getPrice(), price -> new ArrayDeque<>()).add(o);
        } else {
            this.sellOrders.computeIfAbsent(o.getPrice(), price -> new ArrayDeque<>()).add(o);
        }
    }

    public Order bestBid(){
        var best = buyOrders.firstEntry();
        return (best == null ? null : best.getValue().peek());
    }
    public Order bestAsk(){
        var best = sellOrders.firstEntry();
        return (best == null ? null : best.getValue().peek());
    }

    public void removeOrder(Order o){
        if (o.getOrderSide() == OrderSide.BUY) {
            var best = buyOrders.firstEntry();
            if (best == null) { return; }
            var queue = best.getValue();
            queue.poll();

            if(queue.isEmpty()){
                buyOrders.pollFirstEntry();
            }
        } else {
            var best = sellOrders.firstEntry();
            if (best == null) { return; }
            var queue = best.getValue();
            queue.poll();

            if(queue.isEmpty()){
                sellOrders.pollFirstEntry();
            }
        }
    }

    public List<Fill> processOrder(Order o) {
        var oppositeBook = (o.getOrderSide() == OrderSide.BUY) ? sellOrders : buyOrders;
        List<Fill> filledOrders = new ArrayList<>();
        while (o.getRemainingQuantity() > 0) {
            var entry = oppositeBook.firstEntry();
            if (entry == null) break;

            boolean possible = (o.getOrderSide() == OrderSide.BUY)
                    ? entry.getKey().compareTo(o.getPrice()) <= 0
                    : entry.getKey().compareTo(o.getPrice()) >= 0;
            if (!possible) break;

            Order resting = entry.getValue().peek();
            long tradeQty = Math.min(o.getRemainingQuantity(),
                    resting.getRemainingQuantity());

            o.fillOrder(tradeQty);
            resting.fillOrder(tradeQty);
            filledOrders.add(new Fill(o.getId(), resting.getId(), resting.getPrice(), tradeQty, System.nanoTime()));

            if (resting.getRemainingQuantity() == 0) {
                removeOrder(resting);
            }
        }

        if (o.getRemainingQuantity() > 0) {
            addOrder(o);
        }

        return filledOrders;
    }
}
