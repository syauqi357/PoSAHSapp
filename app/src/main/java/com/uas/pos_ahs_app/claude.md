## 🎯 Problem to Solve

The app is **for personal use** (single user).
The main problems are:

* Incorrect total calculation ❌
* Incorrect change calculation ❌
* Inconsistent daily records ❌

**Goal:**

> The user only inputs what happens.
> The system calculates everything.

---

## ✅ Required Models (Minimal & Practical)

### 1️⃣ **Product**

Represents fixed items being sold.

**Purpose:**

* Keep prices consistent
* Prevent manual price input
* Reduce calculation errors

**Core fields:**

```
Product
- id
- name          (e.g. Gallon, LPG Gas)
- price         (e.g. 10000, 20000)
- isActive
```

---

### 2️⃣ **Transaction**

Represents a single completed sale (receipt header).

**Purpose:**

* Store total amount
* Store paid amount
* Store change amount
* Used for daily recap

**Core fields:**

```
Transaction
- id
- timestamp
- totalAmount
- paidAmount
- changeAmount
```

📌 One transaction = one customer

---

### 3️⃣ **TransactionItem**

Represents items inside a transaction (cart details).

**Why this model is required:**

* One transaction can contain multiple products
* Each product has its own quantity
* Price must be locked at transaction time

**Core fields:**

```
TransactionItem
- id
- transactionId
- productId
- quantity
- priceAtThatTime
- subtotal
```

✅ This model allows multiple different products to be combined into one total.

---

## 🧠 Runtime / State Models (Not Stored in Database)

### 4️⃣ **CartItem** (ViewModel State Only)

Used while the transaction is still in progress.

**Not a Room entity.**

```
CartItem
- product
- quantity
- subtotal
```

📌 Lives in ViewModel
📌 Cleared after saving the transaction

---

### 5️⃣ **TransactionState**

UI state holder for Jetpack Compose.

```
TransactionState
- cartItems : List<CartItem>
- total
- paidAmount
- change
```

📌 Compose observes this state
📌 UI never calculates values manually

---

## ❌ Models That Are NOT Needed

For this use case, the following models are unnecessary:

* User
* Customer
* PaymentMethod
* Discount
* Tax
* Supplier

These would increase complexity without solving the main problem.

---

## 🔗 Model Relationships (Conceptual)

```
Product
   ↑
TransactionItem ────→ Transaction
```

Runtime flow:

```
Product → CartItem → TransactionItem → Transaction
```

---

## 🧠 Summary

To correctly handle **multiple products, automatic totals, and change calculation**, the minimum required models are:

| Model            | Required         |
| ---------------- | ---------------- |
| Product          | ✅                |
| Transaction      | ✅                |
| TransactionItem  | ✅                |
| CartItem         | ✅ (runtime only) |
| TransactionState | ✅ (UI logic)     |
