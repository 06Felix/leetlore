# 1357. Apply Discount Every n Orders

## Idea

- Store each product's price at its product ID in an array. IDs are limited to 200, so this gives direct lookup.
- For each bill, add up the price times the quantity of each product.
- Count customers until the `n`th one, apply the discount, and reset the count for the next cycle.

## Why It Works

- The price array preserves the product-to-price mapping supplied to the constructor.
- Resetting the count after a discount makes it reach `n` exactly on customers `n`, `2n`, `3n`, and so on.
- Multiplying by `(100 - discount) / 100.0` keeps the fractional part of the discounted bill.

## Edge Cases

- When `n` is 1, every customer receives the discount.
- A discount of 0 leaves the bill unchanged; a discount of 100 makes it zero.

## Complexity

- Initialization: $O(p)$ time, where $p$ is the number of products.
- Each bill: $O(m)$ time, where $m$ is the number of different products in that order.
- Space: $O(1)$ for the fixed-size array of 201 prices.

## Tags

- Design
- Array
- Simulation
