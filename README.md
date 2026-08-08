# Limit Order Book & Matching Engine

A limit order book with a price-time priority matching engine, built in Java with Spring Boot. Orders rest in an in-memory book and are matched on arrival, producing fills — the same core mechanic an exchange uses to pair buyers with sellers.

## Overview

The project is built inside-out: a plain-Java matching core with no framework dependencies, wrapped by a thin service layer. The engine maintains two sides of a book (bids and asks), matches incoming orders against the opposite side by price-time priority, and rests any unfilled remainder.

## How it works

**The order book** holds two sorted maps of price levels:

- **Bids** (buyers) — sorted highest price first.
- **Asks** (sellers) — sorted lowest price first.

Each price level is a FIFO queue, so among orders at the same price, the earliest-arrived matches first (time priority).

**Matching** — when an order arrives, the engine looks at the best price on the opposite side and checks whether it *crosses*:

- A buy crosses when the best ask is at or below its price.
- A sell crosses when the best bid is at or above its price.

If it crosses, the two orders trade the smaller of their remaining quantities at the resting order's price. The engine keeps matching through successive price levels until the incoming order is filled or nothing crosses. Any leftover quantity rests in the book as a new resting order.

## Design notes

- **Separation of concerns** — the matching engine and order book are plain Java with no Spring annotations. The framework calls into the core; it doesn't live inside it. This keeps the engine testable and portable.
- **Immutability where possible** — order fields are final except for the remaining quantity, which changes only through a purpose-named method rather than a raw setter. Fills are fully immutable — a completed trade is a historical fact that never changes.
- **BigDecimal for prices** — compared with `compareTo`, never `==` or `equals`, to avoid scale-sensitivity bugs.

## Order types

- **Limit orders** — rest in the book if they don't immediately cross. These build the book.
- **Market orders** — planned; fill immediately against the best available prices without resting.

## Tech stack

- Java 21
- Spring Boot 3.x (Spring Web, WebSocket)
- Gradle

## Getting started

```bash
./gradlew build
./gradlew bootRun
```

## License

MIT
