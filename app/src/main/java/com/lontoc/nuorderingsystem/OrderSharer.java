package com.lontoc.nuorderingsystem;

import android.content.Context;
import android.content.Intent;

/** Shares an order as plain text using an implicit Intent. */
final class OrderSharer {

    private OrderSharer() {
    }

    static void share(Context context, String customer, String food, double price) {
        String text = context.getString(R.string.share_text, food, price, customer);

        // Implicit Intent: requests ACTION_SEND without naming a specific app.
        Intent share = new Intent(Intent.ACTION_SEND);
        share.setType("text/plain");
        share.putExtra(Intent.EXTRA_TEXT, text);

        // The chooser lets the user pick any compatible app (Messages, Email, ...).
        context.startActivity(Intent.createChooser(share, context.getString(R.string.share_title)));
    }
}
