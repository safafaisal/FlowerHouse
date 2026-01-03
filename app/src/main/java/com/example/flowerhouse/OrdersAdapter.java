package com.example.flowerhouse;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.OrderViewHolder> {

    private List<Order> orders;

    public OrdersAdapter(List<Order> orders) {
        this.orders = orders;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.tv1.setText("Order ID: " + order.getOrderId());

        // Build a string listing all items
        StringBuilder itemsStr = new StringBuilder();
        for (CartItem item : order.getItems()) {
            itemsStr.append(item.getName())
                    .append(" x")
                    .append(item.getQuantity())
                    .append(" = PKR ")
                    .append(item.getPrice() * item.getQuantity())
                    .append("\n");
        }

        holder.tv2.setText("Total: PKR " + order.getTotal() +
                " | Date: " + order.getDate() +
                "\nItems:\n" + itemsStr.toString());
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tv1, tv2;

        public OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tv1 = itemView.findViewById(android.R.id.text1);
            tv2 = itemView.findViewById(android.R.id.text2);
        }
    }
}